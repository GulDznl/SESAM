<template>
  <div style="display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 100vh;">
    <div style="margin-bottom: 20px">
      <q-icon name="waving_hand" size="100px" color="primary"></q-icon>
    </div>
    <div style="margin-bottom: 10px;">
      <h5>{{ "Willkommen, " + fullName }}</h5>
    </div>

    <h5 style="margin-top: 0; margin-bottom: 5px;">
      <q-icon name="task_alt" color="green" size="40px"></q-icon>
      ToDo's
    </h5>
    <div class="q-pa-md" style="margin-bottom: 10px;">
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
import axios from "axios";
import router from "../router";

export default {
  name: "StartPage",

  data() {
    return {
      fullName: this.loadUsername(),
      userAdmin: false,
      userIssuer: false,
      userEditor: false,

      newToDo: "",
      todos: []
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
        console.log("Julian: " + this.fullName);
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
    },
    addToDo() {
      if (this.newToDo.trim() !== "") {
        this.todos.push(this.newToDo);
        this.newToDo = "";
      }
    },
    removeToDo(index) {
      this.todos.splice(index, 1);
    }
  }
}

</script>

<style scoped>

</style>