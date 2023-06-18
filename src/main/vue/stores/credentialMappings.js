import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialMappingStore = defineStore('credentialMappings', () => {
    const credentialMappings = ref([])
    const selectedMapping = ref(null)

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

    function setSelectedMapping(mapping) {
        selectedMapping.value = mapping
        //  console.log("ausgewählt: "+selectedMapping.value.name+" id: "+selectedMapping.value.id)
    }

    function requestUpdateCredentials(credIDs) {
        return new Promise((resolve, reject) => {
            api.credentialMapping.update(selectedMapping.value.id, credIDs).then(res => {
                let index = credentialMappings.value.indexOf(credentialMappings.value.find(mapping => mapping.id === selectedMapping.value.id))
                credentialMappings.value[index] = res.data;
                selectedMapping.value = res.data;
                //  updateMappingInStore(mappingID, res.data())
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    function requestCredentialMapping(id) {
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


    return {
        selectedMapping,
        setSelectedMapping,
        credentialMappings,
        requestUpdateCredentials,
        addCredentialMapping,
        requestCredentialMappings,
        requestCredentialMapping
    }
})
