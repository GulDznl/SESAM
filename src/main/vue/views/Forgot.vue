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
            >
                <q-input
                        v-model="email"
                        label="Email"
                        outlined
                        bg-color="white"
                        lazy-rules
                        :rules="[val => !!val || 'Email is missing', isValidEmail]"
                        hint="Enter valid email"


                />
                <div>
                    <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 20px;" label="Bestätigen" type="submit" color="primary"/>
                    <q-btn label="Reset" type="reset" color="primary" flat class="q-ml-sm" />
                </div>
            </q-form>
        </div>

    </div>

</template>

<script>
import {useQuasar} from "quasar";
import {ref} from "vue";

export default {
    name: "Forgot",
    methods: {
        isValidEmail (val) {
          const emailPattern = /^(?=[a-zA-Z0-9@._%+-]{6,254}$)[a-zA-Z0-9._%+-]{1,64}@(?:[a-zA-Z0-9-]{1,63}\.){1,8}[a-zA-Z]{2,63}$/;
          return emailPattern.test(val) || 'Invalid email';
        }
    },

    setup () {
        function isValidEmail (val) {
            const emailPattern = /^(?=[a-zA-Z0-9@._%+-]{6,254}$)[a-zA-Z0-9._%+-]{1,64}@(?:[a-zA-Z0-9-]{1,63}\.){1,8}[a-zA-Z]{2,63}$/;
            return emailPattern.test(val) || 'Invalid email';
        }


        const $q = useQuasar()

        const email = ref(null)


        return {
            email,
            onSubmit () {
                if (isValidEmail(email.value) === true) {
                    $q.notify({
                        color: 'green-4',
                        textColor: 'white',
                        icon: 'mail',
                        message: 'Die Email zum Zurücksetzen ihres Kontos wurde abgeschickt.'
                    })
                }
            },

            onReset () {
                email.value = null

            }
        }
    }
};



</script>


<style src="./Forgot.scss" scoped>
</style>