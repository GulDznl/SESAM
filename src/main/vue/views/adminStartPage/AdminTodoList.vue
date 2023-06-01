<template>
  <div>
    <q-toolbar class="toolbar"            align="left"
    >
      <q-toolbar-title >
        <q-icon
            name="close"
            size="25px"
            color="red"
            @click="onClose">
          <q-tooltip>Schließen</q-tooltip>
          </q-icon>
      </q-toolbar-title>
    </q-toolbar>

    <q-list>
      <q-item v-for="todo in todos" :key="todo.id">
        <q-item-section >{{ todo.username }}</q-item-section>
      </q-item>
    </q-list>
  </div>
</template>

<script>
export default {
  name: "AdminTodoList",
  props: {
    todos: {
      type: Object,
      required: true
    },
    onClose: {
      type: Function,
      required: true
    }
  }
}
</script>

<style scoped>
.toolbar {
  background-color: lightgray;
}
</style>