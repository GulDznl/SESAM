import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialSchemeStore = defineStore('credentialSchemes', () => {
    const credentialSchemes = ref([])

    function addCredentialScheme() {
        const newId = credentialSchemes.value.length + 1
        credentialSchemes.value.push(
            {
                id: newId,
                name: "credentialScheme "+newId
            }
        )
    }


    function requestCredentialSchemes() {
        return new Promise((resolve, reject) => {
            api.credentialScheme.list().then(res => {
                credentialSchemes.value = res.data
                resolve()
            }).catch(() => {
                credentialSchemes.value = []
                reject()
            })
        })
    }

    function requestCredentialScheme(id){
        return new Promise((resolve, reject) => {
            api.credentialScheme.get(id).then(res => {
                credentialSchemes.value = res.data
                resolve()
            }).catch(() => {
                credentialSchemes.value = []
                reject()
            })
        })

    }




    return {credentialSchemes, addCredentialScheme,requestCredentialSchemes, requestCredentialScheme}
})
