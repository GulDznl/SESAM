import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialMappingStore = defineStore('credentialMappings', () => {
    const credentialMappings = ref([])

    function addCredentialMapping() {
        const newId = credentialMappings.value.length + 1
        credentialMappings.value.push(
            {

                id: newId,
                name: "credential"

            }
        )
    }

    function requestCredentialMapping(id){
        return new Promise((resolve, reject) => {
            api.credentialMapping.get(id).then(res => {
                credentialMappings.value = res.data
                resolve()
            }).catch(() => {
                credentialMappings.value = []
                reject()
            })
        })

    }


    function requestCredentialMappings() {
        return new Promise((resolve, reject) => {
            api.credentialMapping.list().then(res => {
                credentialMappings.value = res.data
                resolve()
            }).catch(() => {
                credentialMappings.value = []
                reject()
            })
        })
    }




    return {credentialMappings, addCredentialMapping,requestCredentialMappings,requestCredentialMapping}
})
