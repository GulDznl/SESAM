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
              <div style="display: flex; align-items: center;">
              <q-btn
                  dense
                  flat
                  color="blue"
                  icon="edit"
                  @click.stop="editToDo(index)"
              ></q-btn>
              <q-btn
                  dense
                  flat
                  color="positive"
                  icon="check"
                  @click.stop="removeToDo(index)"
              ></q-btn>
              </div>
            </q-item-section>
          </q-item>
        </q-list>
      </q-scroll-area>
    </div>

    <q-dialog v-model="editDialogVisible">
      <q-card>
        <q-card-section>
          <q-input
              outlined
              style="width: 20vw;"
              v-model="editedToDo"
              label="ToDo bearbeiten"
              @keyup.enter="saveEditedToDo"
          ></q-input>
        </q-card-section>
        <q-card-actions align="right">
          <q-btn
              label="Abbrechen"
              color="negative"
              @click="cancelEditToDo"
          />
        </q-card-actions>
      </q-card>
    </q-dialog>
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
      todos: [],
      editDialogVisible: false,
      editedToDo: '',
      editedIndex: null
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
    },
    editToDo(index){
      this.editedToDo = this.todos[index];
      this.editedIndex = index;
      this.editDialogVisible = true;
    },
    saveEditedToDo(){
      const username = this.userStore.profildata.username;
      const index = this.editedIndex;
      const editedToDo = this.editedToDo
      axios.put(`/api/users/${username}/editToDo?index=${index}&editedToDo=${editedToDo}`).then(() => {
        this.userStore.loadUsername().then(() => {
          this.todos = Array.from(this.userStore.profildata.toDos);
          this.editDialogVisible = false;
        })
      }).catch(() => {
        this.$q.notify({
          type: 'negative',
          message: 'Entfernen fehlgeschlagen',
          caption: 'ToDo konnte nicht entfernt werden.'
        })
      })
    },
    cancelEditToDo(){
      this.editDialogVisible = false;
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