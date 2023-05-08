import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useForgotPasswordStore = defineStore('forgot_password', () => {
    function send (email) { //<2>
        return new Promise((resolve, reject) => {
            api.forgotPassword.send(email).then(res => {
                email = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }
    return {send}
})