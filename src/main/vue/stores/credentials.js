import {defineStore} from 'pinia'

import {ref} from 'vue'

import api from '../api'

export const useCredentialStore = defineStore('credentials', () => {

    let credentials = ref([])

    let selectedCredential = ref(null)

    // loads credential list from api //

    function requestCredentials() {

        return new Promise((resolve, reject) => {

            api.credentialScheme.list().then(res => {

                credentials.value = res.data

                credentials.value.sort((a,b) => {
                    if(isIssuable(a.id) && !isIssuable(b.id))
                    {
                        return -1;
                    }
                    else if(!isIssuable(a.id) && isIssuable(b.id))
                    {
                        return 1;
                    }
                    else
                    {
                        return 0;
                    }
                })

                resolve()

            }).catch(() => {

                credentials.value = []

                reject()

            })

        })

    }






    // returns whether this user can issue the credential with id

    function isIssuable(id) {

        return getIssuerPermissions().includes(id)

    }

    // returns whether the user is an issuer

    function isIssuer()

    {

        return getIssuerPermissions().length >= 1

    }

    // get IDs of credentials that the user can issue

    function getIssuerPermissions()

    {

        // TODO dummy function, replace with backend request

        return [1,34]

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

    return {requestCredentials, credentialClickedHandler, isIssuable, isIssuer, credentials, selectedCredential}

})
