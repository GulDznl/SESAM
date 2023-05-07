import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialMappingStore = defineStore('credentialMappings', () => {
    const mappings = ref([])

    function addCredentialMapping() {
        const newId = mappings.value.length + 1
        mappings.value.push(
            {

                id: newId,
                name: "credential"

            }
        )
    }

    function requestCredentialMapping(id){
        return new Promise((resolve, reject) => {
            api.credential.get(id).then(res => {
                mappings.value = res.data
                resolve()
            }).catch(() => {
                mappings.value = []
                reject()
            })
        })

    }


    function requestCredentialMappings() {
        return new Promise((resolve, reject) => {
            api.credential.list().then(res => {
                mappings.value = res.data
                resolve()
            }).catch(() => {
                mappings.value = []
                reject()
            })
        })
    }




    return {mappings, addCredentialMapping,requestCredentialMappings,requestCredentialMapping}
})
