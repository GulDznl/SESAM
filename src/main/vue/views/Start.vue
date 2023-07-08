<template>
  <div class="login-container" v-if="!userStore.authenticated">
    <h2>Willkommen bei SESAM!</h2>
    <div class="row-auto q-ma-sm">
      <q-input v-model="username" label="Benutzername"/>
      <q-input v-model="password" type="password" label="Passwort"/>
      <div class="row-auto">
        <div class="col q-mt-sm">
          <q-btn  label="Anmelden"
                  @click="login()"
                  text-color="white"
                  :style="{ backgroundColor: foregroundColor }"
                 class="row-auto q-ma-xs"></q-btn>
        </div>
      </div>
    </div>
    <div class="links">
      <div class="forgot-password-link">
        <q-btn style="width: 140px; padding-inline: 0" no-caps flat
               label="Passwort vergessen?"
               @click="router.push('forgot_password')">
        </q-btn>
      </div>
      <div>
        <q-btn style="width: 130px; padding-inline: 0" no-caps flat
               label="Registrieren"
               @click="router.push('register')"
        >
        </q-btn>
      </div>

    </div>
  </div>


<!-- Admin to-do list -->
  <div v-if="userStore.authenticated">
    <admin-start-page v-if="userStore.admin"/>
    <StartPage v-else/>
    </div>

</template>

<script>
import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";

import adminStartPage from "./adminStartPage/AdminStartPage.vue";
import StartPage from "./StartPage.vue";
import axios from "axios";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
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
    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })


    function login() {
      userStore.requestToken({
        username: username.value,
        password: password.value
      }).then(() => {
        userStore.loadUsername();
        router.push('/')
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Login Fehlgeschlagen',
          caption: 'Falsches Passwort oder Benutzername'
        })
      })

    }


    return {username, password, login, userStore, router, designStore, fontColor, foregroundColor}


  }
};
</script>

<style>
.login-container {
  max-width: 400px;
  margin: auto;
  padding: 20px;
  background-color: #f0f0f0;
  border: 1px solid #ccc;
  border-radius: 5px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  height: 80vh;
}

form label {
  display: block;
  margin-bottom: 10px;
}

form input {
  display: block;
  width: 100%;
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 5px;
  margin-bottom: 20px;
}

form button {
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: magenta;
  color: white;
  padding: 10px;
  border: none;
  border-radius: 50%;
  cursor: pointer;
  transition: all 0.3s ease;
  width: 50px;
  height: 50px;
}

form button:hover {
  transform: scale(1.1);
}

.login-container h2 {
  text-align: center;
  margin-bottom: 30px;
}

.links {
  margin-top: 20px;
  text-align: center;
}

.password-container input {
  width: calc(100% - 3rem);
}

.password-container input {
  width: calc(100% - 3rem);
  margin-right: 1rem;
}

</style>