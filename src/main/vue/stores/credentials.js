import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])
    let selectedCredential = ref(null)

    function addCredential() {
        const newId = credentials.value.length + 1
        credentials.value.push(
            {

                id: newId,
                name: "credential"

            }
        )
    }

    // loads credential list from api //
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
    function credentialClickedHandler(id)
    { selectedCredential.value = getCredentialById(id)
    console.log("set selected credential to "+selectedCredential.value.name)}

    // returns the credential with given id, returns null if not found
    function getCredentialById(id)
    {
        for(let c of credentials.value)
        {
            if(c.id == id) return c
        }
        return null
    }

    return {credentials, addCredential,requestCredentials, credentialClickedHandler, selectedCredential}
})
