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



  <div class="login-container" v-if="userStore.authenticated">
    <h4>
      <q-icon name="task_alt" color="green" size="40px"></q-icon>
      ToDo's
    </h4>

    <div class="q-pa-md">
      <q-input
          outlined
          v-model="newToDo"
          @keyup.enter="addToDo"
          label="ToDo hinzufügen"
      ></q-input>
      <q-scroll-area style="height: 300px; max-width: 400px;">
        <q-list bordered>
          <q-item
              v-for="(toDo, index) in todos"
              :key="index"
          >
            <q-item-section>
              <q-item-label>
                {{ toDo }}
              </q-item-label>
            </q-item-section>
            <q-item-section side>
              <q-btn
                  dense
                  flat
                  color="positive"
                  icon="check"
                  @click.stop="removeToDo(index)"
              ></q-btn>
            </q-item-section>
          </q-item>
        </q-list>
      </q-scroll-area>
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
    },
    addToDo() {
      if (this.newToDo.trim() !== "") {
        this.todos.push(this.newToDo);
        this.newToDo = "";
      }
    },
    removeToDo(index) {
      this.todos.splice(index, 1);
    },

  },

  data() {
    return {
      newToDo: "",
      todos: []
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

    const toDo = ref('')


    return {username, password, login, userStore, toDo}


  }
};
</script>

<style src="./Start.css" scoped>

</style>