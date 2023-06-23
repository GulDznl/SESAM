import {defineStore} from 'pinia'
import {ref} from 'vue'
import axios from "axios";
import api from "../api";

export const useUserStore = defineStore('users', () => {
    const authenticated = ref(null)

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
        axios.get('/api/getUsername').then(res => {
            loadUserRoles(res.data);
            loadUser(res.data);
        }).catch(() => {
            admin.value = false;
            issuer.value = false;
            editor.value = false;
            fullName.value = null;
            profildata.value = null;
        })
    }

    function loadUser(username){
        axios.get('api/users/' + username).then(res => {
            profildata.value = res.data
            fullName.value = res.data.firstname + " " + res.data.lastname
        }).catch(() => {
            profildata.value = null;
            fullName.value = null;
        })
    }

    function loadUserRoles(username) {
        axios.get('api/users/' + username).then(res => {
            for(let i = 0; i < res.data.authorities.length; i++){
                if(res.data.authorities[i].authority === "ADMIN"){
                    admin.value = true;
                }
                if(res.data.authorities[i].authority === "ISSUER"){
                    issuer.value = true;
                }
                if(res.data.authorities[i].authority === "EDITOR"){
                    editor.value = true;
                }
            }
        }).catch(() => {
            admin.value = false;
            issuer.value = false;
            editor.value = false;
        })
    }

    function updateUser(user) {
        axios.post('api/updateProfile', user).then(res => {
            profildata.value = user
        }).catch(() => {
            profildata.value = null;
        })
    }



    return {authenticated, updateUser, authenticate, requestToken, logout, admin, issuer, editor, profildata, fullName}
})

axios.defaults.headers['Authorization'] = localStorage.getItem('token') //<3>