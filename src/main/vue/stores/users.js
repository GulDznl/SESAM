import {defineStore} from 'pinia'
import {computed, ref} from 'vue'
import axios from "axios";
import api from "../api";

export const useUserStore = defineStore('users', () => {
    const authenticated = ref(null)
    const users = ref([])


    const profildata = ref(null)
    const admin = ref(false)
    const issuer = ref(false)
    const editor = ref(false)
    const fullName = ref(null)

    function authenticate(token) { //<1>
        if (token !== null) {
            authenticated.value = true
            loadUsername();
            localStorage.setItem('token', token);
            axios.defaults.headers['Authorization'] = token
        } else {
            authenticated.value = false
            admin.value = false;
            issuer.value = false;
            editor.value = false;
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
        admin.value = false;
        issuer.value = false;
        editor.value = false;
        profildata.value = null;
    }

    function loadUsername() {
        return new Promise((resolve, reject) => {
            axios
                .get('/api/getUsername')
                .then((res) => {
                    Promise.all([loadUserRoles(res.data), loadUser(res.data)])
                        .then(() => {
                            resolve();
                        })
                        .catch(() => {
                            reject();
                        });
                })
                .catch(() => {
                    admin.value = false;
                    issuer.value = false;
                    editor.value = false;
                    fullName.value = null;
                    profildata.value = null;
                    reject();
                });
        });
    }

    function loadUser(username) {
        return new Promise((resolve, reject) => {
            axios
                .get('api/users/' + username)
                .then((res) => {
                    profildata.value = res.data;
                    fullName.value = res.data.firstname + ' ' + res.data.lastname;
                    resolve();
                })
                .catch(() => {
                    console.log("ERROR")
                    profildata.value = null;
                    fullName.value = null;
                    reject();
                });
        });
    }

    function loadUserRoles(username) {
        return new Promise((resolve, reject) => {
            axios
                .get('api/users/' + username)
                .then((res) => {
                    admin.value = false;
                    issuer.value = false;
                    editor.value = false;
                    for (let i = 0; i < res.data.authorities.length; i++) {
                        const authority = res.data.authorities[i].authority;

                        if (authority === 'ADMIN') {
                            admin.value = true;
                        }
                        if (authority === 'ISSUER') {
                            issuer.value = true;
                        }
                        if (authority === 'EDITOR') {
                            editor.value = true;
                        }
                    }
                    resolve();
                })
                .catch(() => {
                    admin.value = false;
                    issuer.value = false;
                    editor.value = false;
                    reject();
                });
        });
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

    function updateProfile(user) {
        //const $q = useQuasar()
        axios.post( 'api/updateProfile', user).then(res => {
            profildata.value = user
        }).catch(() => {
            /*$q.notify({
                type: 'negative',
                message: 'Aktualisierung fehlgeschlagen',
                caption: 'Benutzers konnte nicht aktualisiert werden.'
            })*/
        })
    }

    return {authenticated, updateProfile, authenticate, requestToken, logout,
        users, requestUsers, requestAdmins, requestIssuers, requestEditors, admin, issuer,
        editor, profildata, adminsOverview, deleteUser, activateUser, updateUser, loadUsername, fullName}
})

axios.defaults.headers['Authorization'] = localStorage.getItem('token') //<3>