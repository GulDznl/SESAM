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

    function requestUpdateCredentials(mappingID,credIDs){
        return new Promise((resolve, reject) => {
            api.credentialMapping.update(mappingID,credIDs).then(res => {
                updateMappingInStore(mappingID, res.data())
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    function updateMappingInStore(id, refreshedMapping) {
        let index = credentialMappings.value.indexOf(credentialMappings.value.find(mapping => mapping.id === parseInt(id)))
        console.log("update at"+index)
        credentialMappings.value[index] = refreshedMapping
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




    return {credentialMappings, requestUpdateCredentials, addCredentialMapping,requestCredentialMappings,requestCredentialMapping}
})
