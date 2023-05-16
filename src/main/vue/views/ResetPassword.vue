<template>
    <div v-show="validToken"  class="fixed-center" style="border-radius: 10px; width: 300px; height: 350px; background-color: #f0f0f0; padding: 10px;">
        <div  style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
            <p class="text-weight-bold text-left" style="font-size: 18px">Zurücksetzung des Passwortes</p>
        </div>
        <div  style="height:40px; width: 280px; padding: 1px">
            <p  style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte geben Sie Ihr neues Passwort ein.</p>
            <q-form
                    @submit="onSubmit"
                    class="q-gutter-md"
                    style="margin-left: -18px"

            >
                <q-input
                        v-model="password"
                        type="password"
                        label="neues Passwort"
                        name="password"
                        outlined
                        bg-color="white"
                        lazy-rules
                        :rules="[ val => val.length >= 8 || 'Bitte geben Sie mindestens 8 Zeichen ein.']"
                />
                <q-input
                    v-model="passwordConfirm"
                    type="password"
                    label="neues Passwort wiederholen"
                    name="password2"
                    outlined
                    bg-color="white"
                    lazy-rules=true
                    :rules="[ val => this.password === val || 'Die Passwörter sind nicht identisch']"
                />
                <div>
                    <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 10px;" label="Bestätigen" type="submit" color="primary"/>
                    <q-btn class="fixed-bottom-left" style="margin-bottom: 20px; margin-left: 40px;" label="Abbrechen"  @click="$router.go(-1)" color="primary"/>
                </div>
            </q-form>
        </div>

    </div>

</template>

<script>
import {useQuasar} from "quasar";
import api from '../api'
import {useForgotPasswordStore} from "@/main/vue/stores/forgotPassword";
import {useResetPasswordStore} from "@/main/vue/stores/resetPassword";
import {ref} from "vue";



/***
 * IsValidEmail
 * Prüft ob ein String eine gültige Email-Adresse ist.
 * * @param val
 * @returns {boolean|string}
 */
function isValidEmail (val) {
    const emailPattern = /^(?=[a-zA-Z0-9@._%+-]{6,254}$)[a-zA-Z0-9._%+-]{1,64}@(?:[a-zA-Z0-9-]{1,63}\.){1,8}[a-zA-Z]{2,63}$/;
    return emailPattern.test(val) || 'Ungültige Email-Adresse';
}

export default {
    name: "Passwort_Zuruecksetzem",
    methods: {
        isValidEmail
    },

    setup () {
        const $q = useQuasar()
        const resetPasswordStore = useResetPasswordStore()
        const password = ref(null)
        const passwordConfirm = ref(null)
        // speichert den token im Link
        const token = window.location.search
        const validToken = ref(null)
        const d = resetPasswordStore.valid
        resetPasswordStore.isValidToken(token).then(() => { //<2>
            validToken.value = resetPasswordStore.valid //<3>
        })
        validToken.value = true
        function onSubmit () {
                //forgotPasswordStore.send(email.value)
                $q.notify({
                    color: 'green-4',
                    textColor: 'white',
                    icon: 'mail',
                    message: 'Die Email zum Zurücksetzen ihres Kontos wurde abgeschickt.'
                })
        }
        return {
            validToken,
            password,
            passwordConfirm,
            onSubmit,
        }
    }
};



</script>


<style src="./Forgot.scss" scoped>
</style>