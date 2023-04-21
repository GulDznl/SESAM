import {defineStore} from 'pinia'
import {ref} from 'vue'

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

    return {credentials, addCredential}
})
