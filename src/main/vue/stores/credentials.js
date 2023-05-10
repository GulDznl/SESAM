import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])


    function requestSaveCredential(credential,attribute){
        return new Promise((resolve, reject) => {
            api.credential.save(credential,attribute).then(res => {
                credential = res.data
                //credentials aktuelisieren?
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

    function requestCredential(id){
        return new Promise((resolve, reject) => {
            api.credential.get(id).then(res => {
                credentials.value = res.data
                resolve()
            }).catch(() => {
                credentials.value = []
                reject()
            })
        })

    }


    function requestCredentials() {
        return new Promise((resolve, reject) => {
            api.credential.list().then(res => {
                credentials.value = res.data
                resolve()
            }).catch(() => {
                credentials.value = []
                reject()
            })
        })
    }




    return {credentials, addCredential,requestCredentials,requestCredential,requestSaveCredential}
})
