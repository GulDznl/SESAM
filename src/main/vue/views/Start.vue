<template>
  <div class="login-container" v-if="!userStore.authenticated">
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
      <div class="forgot-password-link">
        <q-btn style="width: 140px; padding-inline: 0" no-caps flat
               label="Passwort vergessen?" color="primary"
               @click="$router.push('forgot_password')">
        </q-btn>
      </div>
      <div>
        <q-btn style="width: 130px; padding-inline: 0" no-caps flat
               label="Registrieren" color="primary"
               @click="$router.push('register')">
        </q-btn>
      </div>

    </div>
  </div>


<!-- Admin to-do list -->
  <div v-if="userStore.authenticated">
    <admin-start-page v-if="userAdmin"/>
    <StartPage v-else/>
    </div>

</template>

<script>
import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
import router from "@/main/vue/router";
import adminStartPage from "./adminStartPage/AdminStartPage.vue";

import StartPage from "./StartPage.vue";
import axios from "axios";
export default {
  name: "Start",
  components: {
    adminStartPage,
    StartPage,

  },

    data() {
      return {
        fullName: this.loadUsername(),
        userAdmin: false,
        userIssuer: false,
        userEditor: false,
      }
    },
    methods: {
      router() {
        return router
      },
      loadUsername() {
        const $q = useQuasar()
        axios.get('/api/getUsername').then(res => {
          this.loadUserAttributes(res.data);
        }).catch(() => {
          $q.notify({
            type: 'negative',
            message: 'Laden fehlgeschlagen',
            caption: 'Benutzername konnten nicht geladen werden'
          })
        })
      },
      loadUserAttributes(username) {
        const $q = useQuasar()
        axios.get('api/users/' + username).then(res => {
          this.fullName = res.data.firstname + " " + res.data.lastname;
          this.userAdmin = res.data.admin;
          this.userIssuer = res.data.issuer;
          this.userEditor = res.data.editor;
        }).catch(() => {
          $q.notify({
            type: 'negative',
            message: 'Laden fehlgeschlagen',
            caption: 'Attribute des Benutzers konnte nicht geladen werden'
          })
        })
      }
    },

  setup() {
    const $q = useQuasar()
    const router = useRouter()
    const username = ref('')
    const password = ref('')

    const userStore = useUserStore()


    function login() {
      userStore.requestToken({
        username: username.value,
        password: password.value
      }).then(() => {
        router.push('/')
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Login Fehlgeschlagen',
          caption: 'Falsches Passwort oder Benutzername'
        })
      })

    }


    return {username, password, login, userStore}


  }
};
</script>

<style src="./Start.css" scoped>

</style>