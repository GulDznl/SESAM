import {defineStore} from 'pinia'

import {reactive, ref} from 'vue'

import api from '../api'
import {useQuasar} from "quasar";
import axios from "axios";
import {useUserStore} from "@/main/vue/stores/users";

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])
    let selectedCredential = ref(null)
    const userStore = useUserStore()


    function requestSaveCredential(credential, attribute) {
        return new Promise((resolve, reject) => {
            api.credential.save(credential, attribute).then(res => {
                credential = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    function addCredential(credential) {
        const newId = credentials.value.length + 1
        credentials.value.push(
            credential
        )
    }

    // loads credential list from api //

    function requestCredentials() {
        return new Promise((resolve, reject) => {
            api.credential.list().then(res => {
                credentials.value = res.data

                sortCredentials()

                resolve()
            }).catch(() => {
                credentials.value = []
                reject()
            })
        })
    }

    // sort credential list (issuable)

    function sortCredentials() {

        let issuableCreds = ref([])

        for (let credential of credentials.value) {

            if (isIssuable(credential.id)) {

                issuableCreds.value.push(credential)

                credentials.value.splice(credentials.value.indexOf(credential), 1)

            }

        }

        credentials.value = [].concat(issuableCreds.value, credentials.value)

    }
    function isIssuable(id) {

        return getIssuerPermissions().includes(id)

    }

    // returns whether the user is an issuer

    function isIssuer() {

        return getIssuerPermissions().length >= 1

    }

    // get IDs of credentials that the user can issue

    function getIssuerPermissions() {


        let iDs = []
        if(userStore.authenticated) {
            // TODO dummy function, replace with backend request

            const $q = useQuasar()
            axios.get('api/users/getCredentials').then(res => {
                for(let i = 0; i < res.data.length; i++){
                    iDs.push(res.data[i]);
                }
            }).catch(() => {
                $q.notify({
                    type: 'negative',
                    message: 'Laden fehlgeschlagen',
                    caption: 'CredentialIDs konnten nicht geladen werden'
                })
            })
        }

        return [2,4];
    }







    // handle click on credential card //

    function credentialClickedHandler(id) {
        selectedCredential.value = getCredentialById(id)

        console.log("set selected credential to " + selectedCredential.value.name)
    }

// returns the credential with given id, returns null if not found

    function getCredentialById(id) {


        let credentialWithId = credentials.value.find((cred) => cred.id == id)
        if(credentialWithId == undefined) {

            return null
        }
        else {

            return credentialWithId

        }
    }



    return {
        credentials,
        addCredential,
        requestCredentials,
        requestSaveCredential,
        selectedCredential,
        getCredentialById,
        getIssuerPermissions,
        credentialClickedHandler,
        isIssuable,
        isIssuer,
        sortCredentials
    }

    // returns whether this user can issue the credential with id

})
