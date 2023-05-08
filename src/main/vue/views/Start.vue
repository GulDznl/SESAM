<template>
  <div class="login-container">
    <h2>Willkommen bei SESAM!</h2>
      <div class="row-auto q-ma-sm">
          <q-input v-model="username" label="Benutzername"/>
          <q-input v-model="password" type="password" label="Passwort"/>
          <div class="row-auto">
              <div class="col q-mt-sm">
                  <q-btn style="" label="Anmelden" @click="login()" color="primary"
                         class="row-auto q-ma-xs"></q-btn>
              </div>
          </div>
      </div>
    <div class="links">
        <div>
            <q-btn style="margin-left: 5%; width: 130px; padding-inline: 0" no-caps flat
                   label="Registrieren" color="primary"
                   @click="$router.push('register')">
            </q-btn>
        </div>
        <div class="forgot-password-link">
            <a href="#">Passwort vergessen?</a>
        </div>
    </div>
  </div>
</template>

<script>
import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
import router from "@/main/vue/router";

export default {
    name: "Start",
    methods: {
        router() {
            return router
        }
    },


    setup() {
        const $q = useQuasar()
        const router = useRouter()
        const username = ref('')
        const password = ref('')

        const userStore = useUserStore()


        function login() {
            console.log(username.value);
            console.log(password.value);
            userStore.requestToken({
                username: username.value,
                password: password.value
            }).then(() => {
                router.go(-1)
            }).catch(() => {
                $q.notify({
                    type: 'negative',
                    message: 'Login Fehlgeschlagen',
                    caption: 'Falsches Passwort oder Benutzername'
                })
            })

        }


        return {username, password, login}


    }
};
</script>

<style src="./Start.css" scoped>
</style>