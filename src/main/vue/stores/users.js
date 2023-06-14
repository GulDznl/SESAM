import {defineStore} from 'pinia'
import {computed, ref} from 'vue'
import axios from "axios";
import api from "../api";

export const useUserStore = defineStore('users', () => {
    const authenticated = ref(null)
    const users = ref([])


    function authenticate(token) { //<1>
        if (token !== null) {
            authenticated.value = true
            localStorage.setItem('token', token);
            axios.defaults.headers['Authorization'] = token
        } else {
            authenticated.value = false
        }
    }

    function requestToken(credentials) { //<2>
        return new Promise((resolve, reject) => {
            api.auth.login(credentials.username, credentials.password).then(res => {
                authenticate(res.headers.authorization)
                resolve()
            }).catch(() => {
                authenticate(null)
                reject()
            })
        })
    }

    function logout() {
        authenticated.value = false;
    }

    /**
     * Method zum Auflisten der Users.
     * @returns {Promise<unknown>}: Liste aller Users.
     */
    function requestUsers() {
        return new Promise((resolve, reject) => {
            api.auth.list().then(res => {
                users.value = res.data
                resolve()
            }).catch(() => {
                users.value = []
                reject()
            })
        })
    }

    /**
     * Method zum Auflisten der Admins.
     * @returns {Promise<unknown>}: Liste aller Admins.
     */
    function requestAdmins() {
        return new Promise((resolve, reject) => {
            api.auth.adminList().then(res => {
                users.value = res.data
                resolve()
            }).catch(() => {
                users.value = []
                reject()
            })
        })
    }

    /**
     * Method zum Auflisten der Issuers.
     * @returns {Promise<unknown>}: Liste aller Issuers.
     */
    function requestIssuers() {
        return new Promise((resolve, reject) => {
            api.auth.issuerList().then(res => {
                users.value = res.data
                resolve()
            }).catch(() => {
                users.value = []
                reject()
            })
        })
    }

    /**
     * Method zum Auflisten der Editors.
     * @returns {Promise<unknown>}: Liste aller Editors.
     */
    function requestEditors() {
        return new Promise((resolve, reject) => {
            api.auth.editorList().then(res => {
                users.value = res.data
                resolve()
            }).catch(() => {
                users.value = []
                reject()
            })
        })
    }

    /**
     * Method zum Löschen des gewünschten Users.
     * @param username : Username des Users, der gelöscht werden will.
     * @returns {Promise<unknown>} : resolve oder reject des Promises.
     */
    function deleteUser(username) {
        return new Promise((resolve, reject) => {
            api.auth.deleteUser(username)
                .then(() => {
                    // Promise wird resolved, wenn das Löschen erfolgreich ist
                    resolve();
                })
                .catch((error) => {
                    // Fehler bei dem Löschen des Users
                    reject(error);
                });
        });
    }

    /**
     * Method zum Editieren des Users.
     * @param user : der ausgewählte User
     * @returns {Promise<unknown>} : resolve oder reject des Promises.
     */
    function updateUser(user) {
        return new Promise((resolve, reject) => {
            api.auth.updateUser(user)
                .then(res => {
                    // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
                    resolve(res.data);
                })
                .catch(error => {
                    // Fehler bei der Benutzeraktualisierung
                    reject(error);
                });
        });
    }

    /**
     * Funktion zum Freischalten des Users.
     * @param user : der ausgewählte User
     * @returns {Promise<unknown>} : resolve oder reject des Promises.
     */
    function activateUser(username) {
        return new Promise((resolve, reject) => {
            api.auth.activateUser(username)
                .then(() => {
                    // Promise wird resolved, wenn das Freischalten erfolgreich ist
                    resolve();
                })
                .catch((error) => {
                    // Fehler bei dem Freischalten des Users
                    reject(error);
                });
        });
    }

    /**
     * Spalten des Users in der User-Tabelle.
     * @type {ComputedRef<{birthday: *, editor: *, firstname: *,
     * phoneNumber: *, admin: *, email: *, issuer: *, username: *, lastname: *}[]>}
     */
    const adminsOverview = ref(computed(() => users.value.map(({username,
                                                                       firstname,
                                                                       lastname,
                                                                       birthday,
                                                                       email,
                                                                       phoneNumber,
                                                                       roleAdmin,
                                                                       roleIssuer,
                                                                       roleEditor}) => {
        return {
            username,
            firstname,
            lastname,
            birthday,
            email,
            phoneNumber,
            roleAdmin,
            roleIssuer,
            roleEditor
        }
    })))

    return {authenticated, authenticate, requestToken, logout,
        users, requestUsers, requestAdmins, requestIssuers, requestEditors, adminsOverview,
        deleteUser, updateUser, activateUser}
})

axios.defaults.headers['Authorization'] = localStorage.getItem('token') //<3>