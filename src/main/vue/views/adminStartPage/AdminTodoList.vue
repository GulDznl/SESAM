<template>
  <div>
    <q-toolbar class="toolbar" align="left"
    >
      <q-toolbar-title>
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
        :rows="this.todos"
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
              v-html="getTableContent(props.row,col.name)"
              @click="actionButtonClickHandler($event)"/>

        </q-tr>
      </template>
    </q-table>
  </div>
</template>

<script>
import {useAdminStartPageStore} from "../../stores/adminStartPage";
import {ref} from "vue";
import credentials from "../credentialPage/Credentials.vue";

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


  setup() {

    let todoList = []
    // implementation for "accept" action: unlock user account with username
    function unlock(username) {
      const adminStartPageStore = useAdminStartPageStore()
      adminStartPageStore.requestUnlockUser(username)


    }

    // delete to do
    async function deleteTodo(id) {
      const adminStartPageStore = useAdminStartPageStore()
      await adminStartPageStore.deleteTodo(id)
      this.$emit('refresh');
    }

    // implementation for "reject" action: reject role requests
    function rejectUser(username) {
      const adminStartPageStore = useAdminStartPageStore()
      adminStartPageStore.rejectUser(username)
    }

    // impl for "acceptIssuerRequest" action: accept requested credential
    function acceptIssuerRequest(username,credentialId) {
      const adminStartPageStore = useAdminStartPageStore()
      adminStartPageStore.acceptIssuerRequest(username,credentialId)
    }

    // impl for "rejectIssuerRequest" action: reject requested credential
    function rejectIssuerRequest(username,credentialId) {
      const adminStartPageStore = useAdminStartPageStore()
      adminStartPageStore.rejectIssuerRequest(username,credentialId)


    }

    return {
      unlock,
      deleteTodo,
      todoList,
      rejectUser,
      acceptIssuerRequest,
      rejectIssuerRequest
    }
  },


  methods: {

    // get username from to-do id
    getUsernameFromTodoId(todoList, todoId) {
      return todoList.find(todo => todo.id == todoId).username
    },

    // get credential id from to-do id
    getCredentialIdFromTodoId(todoList, todoId) {
      return todoList.find(todo => todo.id == todoId).credentialId
    },

    // translation of internal attribute values to user-friendly text or html code
    getTableContent(row, col) {
      if (col === "type") {
        return this.getTypeName(row[col])
      } else if (col === "actions") {
        return this.getActionButtons(row[col], row.id)
      } else {
        return row[col]
      }
    },

    // get names for to-do types
    getTypeName(type) {
      switch (type) {
        case 'UnlockUser':
          return "Nutzer-Freischaltung"
        case 'IssuerRequest':
          return "Credential-Herausgabeanfrage"
        default:
          return type
      }
    },

    // generate html for action buttons
    getActionButtons(actions, todoId) {
      let html = ""
      for (let i = 0; i < actions.length; i++) {
        let action = actions[i]
        switch (action) {
          case 'accept':
            html = html + this.getButton("done", "green", action, todoId);
            break;
          case 'reject':
            html = html + this.getButton("close", "red", action, todoId);
            break;
          case 'info': //unused
            html = html + this.getButton("info", "grey", action, todoId);
            break;
          case 'acceptIssuerRequest':
            html = html + this.getButton("done", "green", action, todoId);
            break;
          case 'rejectIssuerRequest':
            html = html + this.getButton("close", "red", action, todoId);
            break;
          default:
            console.error("Unknown action: " + action + ". Assign an action in AdminTodoList.vue:getActionButtons")
        }
      }
      return html

    },


    // generate button html dynamically
    getButton(iconName, color, actionName, actionParam) {
      return '<i actionName="' + actionName + '" actionParam="' + actionParam + '" class="material-icons" style="color: ' + color + ';    font-size: 30px;">' + iconName + '</i>'

    },

    // handler for to-do item action button clicks
    // define actions for all used action button names here
    actionButtonClickHandler(event) {
      if (event.target.tagName === 'I') {
        const action = event.target.getAttribute('actionName');

        // param is to-do id
        const param = event.target.getAttribute('actionParam');

        switch (action) {
          case "accept":
            console.log("accept clicked")
            this.unlock(this.getUsernameFromTodoId(this.todos, param))
            this.deleteTodo(param)
            break
          case "reject":
            console.log("reject clicked")
            this.rejectUser(this.getUsernameFromTodoId(this.todos, param))
              this.deleteTodo(param)
            break
          case "info":
            // todo
              break
          case "acceptIssuerRequest":
            this.acceptIssuerRequest(this.getUsernameFromTodoId(this.todos,param),this.getCredentialIdFromTodoId(this.todos,param))
            this.deleteTodo(param)
              break
          case "rejectIssuerRequest":
            this.rejectIssuerRequest(this.getUsernameFromTodoId(this.todos,param),this.getCredentialIdFromTodoId(this.todos,param))
            this.deleteTodo(param)
              break

            console.error("Unknown action: " + action + ". Assign an action in AdminTodoList.vue:actionButtonClickedHandler")
            return
        }
      }
    },

  }
}

</script>

<style scoped>
.toolbar {
  background-color: lightgray;
}
</style>