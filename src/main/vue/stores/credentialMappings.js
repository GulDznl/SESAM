import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialMappingStore = defineStore('credentialMappings', () => {
    const credentialMappings = ref([])

    function addCredentialMapping(mapping) {
        return new Promise((resolve, reject) => {
            api.credentialMapping.save(mapping).then(res => {
                //mapping.value = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })

    }

    function updateCredentials(mapping,credIDs){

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




    return {credentialMappings, updateCredentials, addCredentialMapping,requestCredentialMappings,requestCredentialMapping}
})
