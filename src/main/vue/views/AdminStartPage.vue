<template>
  <div>
    <h6>Admin-Dashboard</h6>

    <div style="display: flex; justify-content: center; align-items: flex-start; height: 100vh;">
      <div style="text-align: center;">
        <q-card style="width: 97vw">
          <q-card-section>
            {{ adminStartPageStore.todos.length }}
          </q-card-section>
        </q-card>
      </div>
    </div>

  </div>
</template>

<script>
import { useQuasar } from 'quasar'

import {ref} from "vue";
import {useAdminStartPageStore} from "../stores/adminStartPage";

export default {
  name: "AdminStartPage",

  setup() {
    const adminStartPageStore = useAdminStartPageStore()
    adminStartPageStore.requestTodos()
    return {adminStartPageStore}
  }
}
</script>

<style scoped>

</style>