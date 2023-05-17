import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useResetPasswordStore = defineStore('reset_password', () => {
    const valid = ref([])

    function isValidToken(token) { //<2>
        return new Promise((resolve, reject) => {
            api.forgotPassword.isValidToken(token).then(res => {
                valid.value = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    function updatePassword(token, password) { //<2>
        return new Promise((resolve, reject) => {
            api.forgotPassword.updatePassword(token, password).then(res => {
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    return {valid, isValidToken, updatePassword}
})