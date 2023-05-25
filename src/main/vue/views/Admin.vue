<template>
  <div class="q-pa-md">
    <div class="button-group">
      <div class="left-buttons">
        <q-btn color="primary" glossy label="All Users" @click="allUsers" />
        <q-btn class="button" color="primary" glossy label="Admins" @click="adminTable" />
        <q-btn class="button" color="primary" glossy label="Issuers" @click="issuerTable" />
        <q-btn class="button" color="primary" glossy label="Editors" @click="editorTable" />
      </div>
      <div class="right-buttons">
        <q-btn color="primary" glossy label="Activate" @click="activateUser" />
        <q-btn color="primary" glossy label="Delete" @click="deleteUser" />
      </div>
    </div>
  </div>

  <div class="q-pa-md">
    <q-table
        class="red-font"
        flat bordered
        title = " Users "
        data = "data"
        :columns="columns"
        :rows = "usersStore.adminsOverview"
        :rows-per-page-options="[0]"
        row-key="username"
        virtual-scroll
        :selected-rows-label="getSelectedString"
        selection="multiple"
        v-model:selected="selected"
        :filter="filter"

    >

      <template v-slot:header-selection="scope">
        <q-toggle v-model="scope.selected" />
      </template>

      <template v-slot:body-selection="scope">
        <q-toggle v-model="scope.selected" />
      </template>

      <template v-slot:top-right>
        <q-input borderless dense debounce="300" v-model="filter" placeholder="Search">
          <template v-slot:append>
            <q-icon name="search" />
          </template>
        </q-input>
      </template>

    </q-table>

    <div class="q-mt-md">
      Selected: {{ JSON.stringify(selected) }}
    </div>
  </div>
</template>

<script>
import {useUserStore} from "../stores/users"
import {computed, ref} from "vue";
import axios from "axios";

export default {
  data() {
    return {
      columns: [
      { name: 'username', align: 'center', label: 'USERNAME', field: 'username', sortable: true },
      { name: 'firstname', align: 'center', label: 'FIRSTNAME', field: 'firstname', sortable: true },
      { name: 'lastname', align: 'center', label: 'LASTNAME', field: 'lastname', sortable: true },
      { name: 'birthday', align: 'center', label: 'BIRTHDAY', field: 'birthday', sortable: true },
      { name: 'email', align: 'center', label: 'EMAIL', field: 'email', sortable: true },
      { name: 'phoneNumber', align: 'center', label: 'PHONENUMBER', field: 'phoneNumber', sortable: true },
      { name: 'admin', align: 'center', label: 'ADMIN', field: 'admin', sortable: true },
      { name: 'issuer', align: 'center', label: 'ISSUER', field: 'issuer', sortable: true },
      { name: 'editor', align: 'center', label: 'EDITOR', field: 'editor', sortable: true },
    ],
      data: [useUserStore().requestUsers()]
    };
  },

  methods: {
    allUsers() {
      this.data = [useUserStore().requestUsers()]
    },
    adminTable() {
      this.data = [useUserStore().requestAdmins()]
    },
    issuerTable() {
      this.data = [useUserStore().requestIssuers()]
    },
    editorTable() {
      this.data = [useUserStore().requestEditors()]
    }
  },

  setup() {
    const usersStore = useUserStore()
    usersStore.requestUsers()
    const selected = ref([])

    function deleteUser() {
      const selectedUsers = selected.value;

      if (selectedUsers.length === 0) {
        return;
      }

      // Promise, dass alle Users erfolgreich gelöscht werden, bevor man die Seite neu lädt
      const deletionPromises = selectedUsers.map((user) => {
        return usersStore.deleteUser(user.username)
            .then(() => {
              console.log(`User ${user.username} deleted successfully.`);
            })
            .catch((error) => {
              console.error(`Error deleting user ${user.username}:`, error);
            });
      });

      Promise.all(deletionPromises)
          .then(() => {
            // Die Seite nach dem Löschen neu laden
            location.reload();
          });

      selected.value = [];
    }

    function activateUser() {

    }


    return {
      usersStore,
      selected,

      getSelectedString () {
        return selected.value.length === 0 ? '' : `${selected.value.length} user${selected.value.length > 1 ? 's' : ''} selected of ${usersStore.users.length}`
      },

      deleteUser,
      activateUser,

      filter: ref('')
    }
  }
}

</script>

<style>
.button-group {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.left-buttons {
  display: flex;
  gap: 10px;
}

.right-buttons {
  display: flex;
  gap: 10px;
  margin-left: auto;
}


</style>