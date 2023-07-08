<template>
  <div class="q-pa-md">
    <div class="button-group">
      <div class="right-buttons">
        <q-btn
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            glossy label="Activate" @click="activateUser" />
        <q-btn
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            glossy label="Delete" @click="deleteUser" />
      </div>
      <div class="left-buttons">
        <q-select
            v-model="selectedTable"
            :options="tableOptions"
            emit-value
            map-options
            dense
            outlined
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
        />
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
        :style="{ color: fontColor }"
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
      <template v-slot:body-cell-edit="{ row }">
        <q-btn
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            @click="editUser(row)"
            class="q-mr-md"
            glossy flat dense icon="edit"
        />
      </template>
    </q-table>
    <div class="q-mt-md">
      Selected: {{ JSON.stringify(selected) }}
    </div>
  </div>
  <q-dialog v-model="editDialogVisible" persistent>
    <q-card>
      <q-card-section>
        <q-form @submit="updateUser">
          <div class="q-gutter-md">
            <q-input v-model="editedUser.firstname" label="First Name" />
            <q-input v-model="editedUser.lastname" label="Last Name" />
            <q-input v-model="editedUser.birthday" label="Birthday" />
            <q-input v-model="editedUser.email" label="Email" />
            <q-input v-model="editedUser.phoneNumber" label="Phone Number" />
          </div>
          <div class="q-gutter-md">
            <q-checkbox v-model="editedUser.roleAdmin" :true-value="'Ja'" :false-value="'Nein'" label="Admin" />
            <q-checkbox v-model="editedUser.roleIssuer" :true-value="'Ja'" :false-value="'Nein'" label="Issuer" />
            <q-checkbox v-model="editedUser.roleEditor" :true-value="'Ja'" :false-value="'Nein'" label="Editor" />
          </div>
          <div class="q-gutter-md">
            <q-btn
                type="submit"
                :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                label="Save" />
            <q-btn
                type="reset"
                :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                label="Cancel" @click="closeEditDialog" />
          </div>
        </q-form>
      </q-card-section>
    </q-card>
  </q-dialog>
</template>
<script>
import {useUserStore} from "../stores/users"
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";

export default {
  data() {
    return {
      selectedTable: 'all',
      tableOptions: [
        { value: 'all', label: 'All Users' },
        { value: 'admins', label: 'Admins' },
        { value: 'issuers', label: 'Issuers' },
        { value: 'editors', label: 'Editors' },
      ],
      columns: [
        { name: 'username', align: 'center', label: 'USERNAME', field: 'username', sortable: true },
        { name: 'firstname', align: 'center', label: 'FIRSTNAME', field: 'firstname', sortable: true },
        { name: 'lastname', align: 'center', label: 'LASTNAME', field: 'lastname', sortable: true },
        { name: 'birthday', align: 'center', label: 'BIRTHDAY', field: 'birthday', sortable: true },
        { name: 'email', align: 'center', label: 'EMAIL', field: 'email', sortable: true },
        { name: 'phoneNumber', align: 'center', label: 'PHONENUMBER', field: 'phoneNumber', sortable: true },
        { name: 'roleAdmin', align: 'center', label: 'ADMIN', field: 'roleAdmin', sortable: true },
        { name: 'roleIssuer', align: 'center', label: 'ISSUER', field: 'roleIssuer', sortable: true },
        { name: 'roleEditor', align: 'center', label: 'EDITOR', field: 'roleEditor', sortable: true },
        { name: 'edit', align: 'center', label: 'EDIT', field: 'username', sortable: false },
      ],
      data: [useUserStore().requestUsers()]
    };
  },
  // Änderungen von 'selectedTable' überwachen
  watch: {
    selectedTable(newValue) {
      if (newValue === 'admins') {
        this.adminTable();
      } else if (newValue === 'issuers') {
        this.issuerTable();
      } else if (newValue === 'editors') {
        this.editorTable();
      } else {
        this.allUsers();
      }
    },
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
    },
    editUser(user) {
      this.editedUser = { ...user };
      this.editDialogVisible = true;
    },
  },
  setup() {
    const usersStore = useUserStore()
    usersStore.requestUsers()
    const selected = ref([])
    const editDialogVisible = ref(false);
    const editedUser = ref({
      firstname: "",
      lastname: "",
      birthday: "",
      email: "",
      phoneNumber: "",
      roleAdmin: true,
      roleIssuer: true,
      roleEditor: true,
    });

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    function updateUser() {
      console.log("updateUser called");
      const user = {
        ...editedUser.value,
        roleAdmin: editedUser.value.roleAdmin,
        roleIssuer: editedUser.value.roleIssuer,
        roleEditor: editedUser.value.roleEditor
      };
      usersStore
          .updateUser(user)
          .then(() => {
            console.log("User updated successfully");
            //console.log("isAdmin:", user.roleAdmin);
            //console.log("isIssuer:", user. roleIssuer);
            //console.log("isEditor:", user.roleEditor);
            closeEditDialog();
            // Aktualisiere die Tabelle automatisch
            usersStore.requestUsers();
          })
          .catch((error) => {
            console.error("Error updating user:", error);
          });
    }
    function closeEditDialog() {
      editDialogVisible.value = false;
    }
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
            // Benutzerdaten aktualisieren
            useUserStore().requestUsers();
            this.selected = [];
          });
      selected.value = [];
    }
    function activateUser() {
      const selectedUsers = selected.value;
      if (selectedUsers.length === 0) {
        return;
      }
      // Promise, dass alle Users erfolgreich freigescahltet werden, bevor man die Seite neu lädt
      const activationPromises = selectedUsers.map((user) => {
        return usersStore.activateUser(user.username)
            .then(() => {
              console.log(`User ${user.username} activated successfully.`);
            })
            .catch((error) => {
              console.error(`Error activing user ${user.username}:`, error);
            });
      });
      Promise.all(activationPromises)
          .then(() => {
            // Benutzerdaten aktualisieren
            useUserStore().requestUsers();
            this.selected = [];
          });
      selected.value = [];
    }
    return {
      usersStore,
      selected,
      getSelectedString () {
        return selected.value.length === 0 ? '' : `${selected.value.length} user${selected.value.length > 1 ? 's' : ''}
        selected of ${usersStore.users.length}`
      },
      deleteUser,
      activateUser,
      editDialogVisible,
      editedUser,
      closeEditDialog,
      updateUser,
      filter: ref(''),
      designStore,
      fontColor,
      foregroundColor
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
  margin-right: auto;
}
</style>