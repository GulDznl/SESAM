<template>
    <div  class="fixed-center" style="border-radius: 10px; width: 300px; height: 300px; background-color: #f0f0f0; padding: 10px;">
        <div  style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
            <p class="text-weight-bold text-left" style="font-size: 18px">Zurücksetzung des Passwortes</p>
        </div>
        <div  style="height:40px; width: 280px; padding: 1px">
            <p  style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte geben Sie Ihre E-Mail-Adresse ein, um das Passwort Ihres Kontos per Email zurückzusetzen.</p>
            <q-form
                    @submit="onSubmit"
                    class="q-gutter-md"
                    style="margin-left: -18px"

            >
                <q-input
                        v-model="email"
                        type="email"
                        label="Email"
                        name="email"
                        outlined
                        bg-color="white"
                        lazy-rules
                        :rules="[val => !!val || 'Email-Adresse fehlt', isValidEmail]"
                        hint="Geben Sie eine gültige Email-Adresse ein."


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
import {ref} from "vue";
import api from "../api";
import {useForgotPasswordStore} from "@/main/vue/stores/forgotPassword"; //<1>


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
    name: "Passwort_Vergessen",
    methods: {
        isValidEmail
    },

    setup () {
        const $q = useQuasar()
        const email = ref(null)
        const forgotPasswordStore = useForgotPasswordStore()

        function onSubmit () {
            if (isValidEmail(email.value) === true) {
                forgotPasswordStore.send(email.value)
                $q.notify({
                    color: 'green-4',
                    textColor: 'white',
                    icon: 'mail',
                    message: 'Die Email zum Zurücksetzen ihres Kontos wurde abgeschickt.'
                })
            }
        }
        function onReset () {
    //        email.value = null

        }

        return {
            email,
            onSubmit,
            onReset

        }
    }
};



</script>


<style src="./Forgot.scss" scoped>
</style>