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

    function getCredentialSchemeByID(id) {


        let schemeWithId = credentialSchemes.value.find((scheme) => scheme.id == id)
        if(schemeWithId == undefined) {

            return null
        }
        else {

            return schemeWithId

        }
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





    return {credentialSchemes, addCredentialScheme, getCredentialSchemeByID, requestCredentialSchemes, requestCredentialScheme}
})
