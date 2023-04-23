import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])
    let id = null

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

    // handle click on credential card //
    function credentialClicked(id)
    { this.id = id }



    return {credentials, addCredential,requestCredentials, credentialClicked, id}
})
