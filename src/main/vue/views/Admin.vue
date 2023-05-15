<template>
  <div class="q-pa-md">
      <q-btn color="primary" glossy label="All Users" @click = "allUsers"/>
      <q-btn class="q-ml-sm" color="primary" glossy label="Admins" @click = "adminTable"/>
      <q-btn class="q-ml-sm" color="primary" glossy label="Issuers" @click = "issuerTable" />
      <q-btn class="q-ml-sm" color="primary" glossy label="Editors" @click = "editorTable"/>
  </div>

  <div class="q-pa-md">
    <q-table
        flat bordered
        title = " Users "
        data = "data"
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
import {ref} from "vue";

export default {
  data() {
    return {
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

    return {
      usersStore,
      selected,

      getSelectedString () {
        return selected.value.length === 0 ? '' : `${selected.value.length} record${selected.value.length > 1 ? 's' : ''} selected of ${usersStore.users.length}`
      },

      filter: ref(''),
    }
  }
}

</script>