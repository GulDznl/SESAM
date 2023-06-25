<template>


  <div>
    <h6>Admin-Dashboard</h6>

    <div style="display: flex; justify-content: center; align-items: flex-start; height: 100vh;">
      <div style="text-align: center;">
        <q-card
            style="width: 97vw"
            v-if="! adminStartPageStore.todoListActive()">
          <q-card-section
              style="text-align: left"
              v-if="adminStartPageStore.getNumberOfTodos() > 0">
            <q-icon name="notification_important" size="25px"/>
            {{ "Sie haben "+adminStartPageStore.todos.length + " ToDos"}}
            <q-card-actions>
              <q-btn
                  flat
                  label="Anzeigen"
                  @click="adminStartPageStore.showTodoList" >
              </q-btn>
            </q-card-actions>
          </q-card-section>
          <q-card-section
              style="text-align: left"
              v-else>
            <q-icon name="check_circle_outline" size="25px" color="green"/> Sie sind auf dem neuesten Stand
          </q-card-section>
        </q-card>

        <q-card style="width: 97vw;" v-else>
            <AdminTodoList :todos="adminStartPageStore.todos" :on-close="adminStartPageStore.closeTodoList" @refresh="this.refreshTodoList"/>
        </q-card>

      </div>
    </div>

  </div>
</template>

<script>
import { useQuasar } from 'quasar'

import {ref} from "vue";
import {useAdminStartPageStore} from "../../stores/adminStartPage";
import AdminTodoList from "./AdminTodoList.vue";

export default {
  name: "AdminStartPage",
  components: {
    AdminTodoList
  },
  setup() {
    const adminStartPageStore = useAdminStartPageStore()
    adminStartPageStore.requestTodos()
    return {adminStartPageStore}
  },

  methods: {
    async refreshTodoList() {
      await this.adminStartPageStore.requestTodos()
      // close list if empty
      console.log(this.adminStartPageStore.getNumberOfTodos())
      if (this.adminStartPageStore.getNumberOfTodos() == 0) {
        this.adminStartPageStore.closeTodoList()
      }

    }
  }

}
</script>

<style scoped>

</style>