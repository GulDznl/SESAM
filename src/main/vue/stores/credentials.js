import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])

    function addCredential() {
        const newId = credentials.value.length + 1
        credentials.value.push(
            {

                id: newId,
                name: "credential"

            }
        )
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




    return {credentials, addCredential,requestCredentials}
})
