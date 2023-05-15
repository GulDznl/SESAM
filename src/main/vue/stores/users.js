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

    const adminsOverview = ref(computed(() => users.value.map(({username,
                                                                       firstname,
                                                                       lastname,
                                                                       birthday,
                                                                       email,
                                                                       phoneNumber,
                                                                       admin,
                                                                       issuer,
                                                                       editor}) => {
        return {
            username,
            firstname,
            lastname,
            birthday,
            email,
            phoneNumber,
            admin,
            issuer,
            editor
        }
    })))

    return {authenticated, authenticate, requestToken, logout,
        users, requestUsers, requestAdmins, requestIssuers, requestEditors, adminsOverview}
})

axios.defaults.headers['Authorization'] = localStorage.getItem('token') //<3>