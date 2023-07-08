<template>
  <div style="display: flex;
        flex-direction: column;
        align-items: center;
        height: 100vh;
        margin-top: 100px">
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
          style="width: 30vw;"
      ></q-input>
      <q-scroll-area style="height: 300px; width: 30vw;">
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
import axios from "axios";
import {useUserStore} from "@/main/vue/stores/users";
import {useQuasar} from "quasar";


export default {
  name: "ToDos",
  data(){
    return {
      newToDo: "",
      todos: []
    }
  },
  methods: {
    addToDo() {
      if (this.newToDo.trim() !== "") {
        const username = this.userStore.profildata.username;
        const newTask = this.newToDo;
        axios.put(`/api/users/${username}/addToDo?toDo=${newTask}`).then(() => {
          this.userStore.loadUsername().then(() => {
            this.todos = Array.from(this.userStore.profildata.toDos);
            this.newToDo = "";
          })
        }).catch(() => {
          this.$q.notify({
            type: 'negative',
            message: 'Hinzufügen fehlgeschlagen',
            caption: 'Neues ToDo konnte dem Benutzer nicht hinzugefügt werden.'
          })
        })
      }
    },
    removeToDo(index) {
      const username = this.userStore.profildata.username;
      axios.delete(`/api/users/${username}/removeToDo?index=${index}`).then(() => {
        this.userStore.loadUsername().then(() => {
          this.todos = Array.from(this.userStore.profildata.toDos);
        })
      }).catch(() => {
        this.$q.notify({
          type: 'negative',
          message: 'Entfernen fehlgeschlagen',
          caption: 'ToDo konnte nicht entfernt werden.'
        })
      })
    }
  },
  setup() {
    const userStore = useUserStore();
    const $q = useQuasar()

    return {userStore, $q}
  },
  created() {
    this.userStore.loadUsername().then(() => {
      this.todos = Array.from(this.userStore.profildata.toDos);
    })
  }
}
</script>