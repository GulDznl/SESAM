<template>
  <q-toolbar>
    <q-toolbar-title>
      list
    </q-toolbar-title>
  </q-toolbar>

  <q-list>
    <q-item v-for="todo in todos" :key="todo.id">
      <q-item-section>{{ todo.username }}</q-item-section>
    </q-item>
  </q-list>
</template>

<script>
export default {
  name: "AdminTodoList",
  props: {
    todos: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>

</style>