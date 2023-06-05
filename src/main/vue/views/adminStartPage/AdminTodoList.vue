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

    <q-table
        class="table"
        :rows="todos"
        row-key="id"
        :columns="[
        { name: 'type', required: true, label: 'Typ', align: 'left', field: 'type', sortable: true },
        { name: 'description', required: true, label: 'Beschreibung', align: 'left', field: 'description', sortable: false },
        { name: 'date', required: true, label: 'Datum', align: 'left', field: 'date', sortable: false },
        { name: 'actions', required: true, label: 'Aktionen', align: 'left', field: 'actions', sortable: false },

      ]"
    >
      <template v-slot:body="props">
        <q-tr :props="props">
          <q-td
              style="text-align: left"
              v-for="col in props.cols"
              :key="col.name"
              :props="col.props">
            {{ getDisplayText(props.row,col.name) }}
          </q-td>
        </q-tr>
      </template>
    </q-table>
  </div>
</template>

<script>
export default {
  name: "AdminTodoList",
  props: {
    todos: {
      type: Array,
      required: true
    },
    onClose: {
      type: Function,
      required: true
    }
  },
  methods: {

    // translation of internal attribute values to user-friendly text
    getDisplayText(row,col) {
      if(col === "type") {

        switch(row[col]) {
          case 'UnlockUser':

            return "Nutzer-Freischaltung"

          default:
            return row[col]
        }
      }
      else {
        return row[col]

      }
    }
  }
}

</script>

<style scoped>
.toolbar {
  background-color: lightgray;
}
</style>