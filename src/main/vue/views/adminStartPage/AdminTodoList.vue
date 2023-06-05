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
              :props="col.props"
              v-html="getDisplayHtml(props.row,col.name)"/>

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

    // translation of internal attribute values to user-friendly text (or buttons)
    getDisplayHtml(row, col) {
      if(col === "type") {

        switch(row[col]) {
          case 'UnlockUser':

            return "Nutzer-Freischaltung"

          default:
            return row[col]
        }
      }
      else if(col === "actions") {
        let html = ""
        for(let i = 0; i< row[col].length; i++)
        {
          let action = row[col][i]
          switch (action)
          {
            case 'accept': html = html+ this.getButton("done",'green'); break;
            case 'reject': html = html + this.getButton("close","red"); break;
            case 'info': html = html + this.getButton("info","grey"); break;




          }

        }
        return html
      }
      else {
        return row[col]

      }
    },

    getButton(iconName,color) {
      return '<i class="material-icons" style="color: '+color+';    font-size: 30px;">'+iconName+'</i>'
    }
  }
}

</script>

<style scoped>
.toolbar {
  background-color: lightgray;
}
</style>