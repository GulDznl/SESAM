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
    function useToken(token) { //<2>
        return new Promise((resolve, reject) => {
            api.forgotPassword.useToken(token).then(res => {
                valid.value = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }
    return {valid, isValidToken}
})