<template>
    <div>
        <div  v-show="!(validToken && confirmed)" class="fixed-center" style="border-radius: 10px; width: 300px; height: 150px; background-color: #f0f0f0;">
            <div  style="height:40px; width: 300px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 8px">
                <p class="text-weight-bold text-center" style="font-size: 18px">Zurücksetzung des Passwortes</p>
            </div>
            <div style="flex-direction: column; display:flex; align-items: center; height: 100%; width: 100%;">
                <p class="text-center"  style="margin-top: 10px; margin-bottom: 20px; font-size: 18px;">Dieser Link ist ungültig.</p>
                <q-btn
                    label="Zurück"
                    @click="$router.push('/')"
                    :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
            </div>
        </div>

        <div v-show="validToken" class="fixed-center" style="border-radius: 10px; width: 300px; height: 330px; background-color: #f0f0f0; padding: 10px;">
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
                        style="margin-top: 4px"
                        :rules="[ val => this.password === val || 'Die Passwörter sind nicht identisch']"
                    />
                    <div style="flex-direction: column; display:flex; align-items: center; height: 100%; width: 100%;">
                        <q-btn
                            class="fixed-bottom-right"
                            style="margin-bottom: 20px; margin-right: 30px;"
                            label="Abbrechen"
                            @click="$router.push('/')"
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
                        <q-btn
                            class="fixed-bottom-left"
                            style="margin-bottom: 20px;margin-left: 30px"
                            label="Bestätigen"
                            type="submit"
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
                    </div>
                </q-form>
            </div>
        </div>

        <div  v-show="confirmed" class="fixed-center" style="border-radius: 10px; width: 390px; height: 150px; background-color: #f0f0f0;">
            <div  style="height:40px; width: 390px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 8px">
                <p class="text-weight-bold text-center" style="font-size: 22px">Zurücksetzung des Passwortes</p>
            </div>
            <div style="flex-direction: column; display:flex; align-items: center; height: 100%; width: 100%;">
                <p class="text-center"  style="margin-top: 10px; margin-bottom: 20px; font-size: 20px;">Ihr Passwort wurde erfolgreich geändert.</p>
                <q-btn
                    label="Zurück"
                    @click="$router.push('/')"
                    :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
            </div>
        </div>
    </div>
</template>

<script>
import {useQuasar} from "quasar";
import {useResetPasswordStore} from "@/main/vue/stores/resetPassword";
import {ref} from "vue";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";


export default {
    name: "Passwort_Zuruecksetzen",

    setup () {
        const $q = useQuasar()
        const resetPasswordStore = useResetPasswordStore()
        const password = ref(null)
        const passwordConfirm = ref(null)
        // speichert den token im Link
        const token = window.location.search
        const validToken = ref(null)
        const confirmed = ref(null)
        resetPasswordStore.isValidToken(token).then(() => { //<2>
            validToken.value = resetPasswordStore.valid //<3>
        })
        function onSubmit () {
            if (password.value != null) {
                if (password.value === passwordConfirm.value && password.value.length >= 8) {
                    confirmed.value = true
                    validToken.value = false
                    resetPasswordStore.updatePassword(token.substring(token.indexOf("=") + 1), password.value)

                    $q.notify({
                        color: 'green-4',
                        textColor: 'white',
                        icon: 'mail',
                        message: 'Die Email zum Zurücksetzen ihres Kontos wurde abgeschickt.'
                    })
                }
            }
        }

      const designStore = useDesignStore()

      const fontColor = ref(null)
      const foregroundColor  = ref(null)

      designStore.requestDesigns().then(() => { //<2>
        fontColor.value = designStore.design[0].fontColor //<3>
        foregroundColor.value = designStore.design[0].foregroundColor
      })

        return {
            validToken,
            confirmed,
            password,
            passwordConfirm,
            onSubmit,
            designStore, fontColor, foregroundColor
        }
    }
};



</script>


<style src="./Forgot.scss" scoped>
</style>