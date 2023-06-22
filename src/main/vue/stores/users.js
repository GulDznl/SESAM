import {defineStore} from 'pinia'
import {ref} from 'vue'
import axios from "axios";
import api from "../api";
import {useQuasar} from "quasar";
import router from "@/main/vue/router";
import {useCredentialStore} from "@/main/vue/stores/credentials";

export const useUserStore = defineStore('users', () => {
    const authenticated = ref(null)

    const profildata = ref(null)
    const admin = ref(false)
    const issuer = ref(false)
    const editor = ref(false)
    const fullName = ref(null)

    const credentialStore = useCredentialStore()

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
        const $q = useQuasar()
        axios.get('/api/getUsername').then(res => {
            console.log(res.data);
            loadUserRoles(res.data);
            loadUser(res.data);
        }).catch(() => {
            $q.notify({
                type: 'negative',
                message: 'Laden fehlgeschlagen',
                caption: 'Benutzername konnten nicht geladen werden'
            })
        })
    }

    function loadUser(username){
        const $q = useQuasar()
        axios.get('api/users/' + username).then(res => {
            profildata.value = res.data
            fullName.value = res.data.firstname + " " + res.data.lastname
            console.log("users.js: "+this.fullName);
        }).catch(() => {
            $q.notify({
                type: 'negative',
                message: 'Laden fehlgeschlagen',
                caption: 'Daten des Benutzers konnten nicht geladen werden'
            })
        })
    }

    function loadUserRoles(username) {
        const $q = useQuasar()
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
            $q.notify({
                type: 'negative',
                message: 'Laden fehlgeschlagen',
                caption: 'Rollen des Benutzers konnte nicht geladen werden'
            })
        })
    }

    function updateUser(user) {
        const $q = useQuasar()
        console.log(user)
        axios.post('api/updateProfile', user).then(res => {
            profildata.value = user
        }).catch(() => {
            $q.notify({
                type: 'negative',
                message: 'Aktualisierung fehlgeschlagen',
                caption: 'Benutzers konnte nicht aktualisiert werden.'
            })
        })
    }



    return {authenticated, updateUser, authenticate, requestToken, logout, admin, issuer, editor, profildata, fullName}
})

axios.defaults.headers['Authorization'] = localStorage.getItem('token') //<3>