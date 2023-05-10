import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {
    const credentials = ref([])
    let selectedCredentials = ref([])


    function selectCredentials(sel){
      //  let listLength = credentials.length;
        let cred1;
        let cred2;
        let selected = ref([]);
        for(cred1 in credentials){
            for(cred2 in sel){
if(cred1 == cred2){
    selected.value.push(cred1)
}
            }
        }
        selectedCredentials = selected;
    }
    function requestSaveCredential(credential,attribute){
        return new Promise((resolve, reject) => {
            api.credential.save(credential,attribute).then(res => {
                credential = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }
    function addCredential(credential) {
        const newId = credentials.value.length + 1
        credentials.value.push(
       credential
        )
    }

    function requestCredential(id){
        return new Promise((resolve, reject) => {
            api.credential.get(id).then(res => {
                credentials.value = res.data
                resolve()
            }).catch(() => {
                credentials.value = []
                reject()
            })
        })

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




    return {credentials, addCredential,requestCredentials,requestCredential,requestSaveCredential, selectedCredentials, selectCredentials}
})
