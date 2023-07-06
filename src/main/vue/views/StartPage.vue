<template>
  <div style="display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 100vh;">
    <div style="margin-bottom: 20px">
      <q-icon name="waving_hand" size="100px" color="primary"></q-icon>
    </div>
    <div style="margin-bottom: 10px;">
      <h5>{{ "Willkommen, " + fullName }}</h5>
    </div>

  </div>

</template>

<script>
import {useQuasar} from "quasar";
import axios from "axios";
import router from "../router";

export default {
  name: "StartPage",

  data() {
    return {
      fullName: this.loadUsername(),
      userAdmin: false,
      userIssuer: false,
      userEditor: false
    }
  },
  methods: {
    router() {
      return router
    },
    loadUsername() {
      const $q = useQuasar()
      axios.get('/api/getUsername').then(res => {
        this.loadUserAttributes(res.data);
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Benutzername konnten nicht geladen werden'
        })
      })
    },
    loadUserAttributes(username) {
      const $q = useQuasar()
      axios.get('api/users/' + username).then(res => {
        this.fullName = res.data.firstname + " " + res.data.lastname;
        this.userAdmin = res.data.admin;
        this.userIssuer = res.data.issuer;
        this.userEditor = res.data.editor;
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Attribute des Benutzers konnte nicht geladen werden'
        })
      })
    }
  },

  setup() {

  }
}

</script>

<style scoped>

</style>