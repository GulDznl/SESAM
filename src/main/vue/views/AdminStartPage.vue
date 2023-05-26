<template>
  <div>
    <h6>Admin-Dashboard</h6>
    <h7>{{ adminStartPageStore.testTodoItem}}</h7>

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
    return {adminStartPageStore}
  }
}
</script>

<style scoped>

</style>