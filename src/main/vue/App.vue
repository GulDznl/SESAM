<template>
  <q-layout view="hHh lpR fFf">

    <q-header elevated class="bg-primary text-white" height-hint="98">
      <q-toolbar>
        <q-toolbar-title>
          SESAM
        </q-toolbar-title>

        <q-btn-dropdown
            v-if="userStore.authenticated"
            color="white"
            text-color="primary"
            style="width: auto; font-size: 15px"
            :label=userStore.fullName
        >
          <div class="column" style="text-align: center">
            <div class="text-h7 q-mb-md"><q-item class="items-center" @click="this.$router.push('/profile')" clickable><q-icon class="absolute-center" name="account_circle"   color=primary size="3em"></q-icon></q-item></div>
            <div v-if="userStore.admin" class="text-h7 q-mb-md" style="font-weight: bold; color: #ea0a8e">Admin</div>
            <div v-if="userStore.issuer" class="text-h7 q-mb-md" style="font-weight: bold; color: #ea0a8e">Herausgeber</div>
            <div v-if="userStore.editor" class="text-h7 q-mb-md" style="font-weight: bold; color: #ea0a8e">Bearbeiter</div>
            <q-btn color="red" text-color="white" @click="logout()" label="Abmelden"></q-btn>
          </div>
        </q-btn-dropdown>

      </q-toolbar>

      <q-tabs align="left">
        <q-route-tab v-if="userAdmin" to="/" label="START"/>
        <q-route-tab to="/floorplan" label="RAUMPLAN"/>
        <q-route-tab to="/credentials" label="CREDENTIALS"/>
        <q-route-tab v-if="userStore.authenticated && userStore.admin" to="/credentialSchemes" label="SCHEMAS"/>
        <q-route-tab v-if="userStore.authenticated && userStore.issuer" to="/publisher" label="Herausgeber-Seite"/>
        <q-route-tab to="/credentialSchemes" label="SCHEMAS"/>
        <q-route-tab to="/admin" label="Admin-Seite"/>
        <q-route-tab to="/publisher" label="Herausgeber-Seite"/>
        <q-route-tab to="/imprint" label="Impressum"/>
      </q-tabs>
    </q-header>

    <q-page-container>
      <router-view/>
    </q-page-container>

    <q-footer elevated class="bg-grey-8 text-white">
      <q-toolbar>
        <q-toolbar-title>
          <div></div>
        </q-toolbar-title>
      </q-toolbar>
    </q-footer>

  </q-layout>


</template>

<script>
import {RouterView} from 'vue-router'
import { nextTick} from 'vue';

import {useQuasar} from "quasar";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
import axios from "axios";
export default {
  data() {
    return {
      fullName: this.loadUsername(),
      userAdmin: false,
      userIssuer: false,
      userEditor: false
    }
  },
  methods: {
    loadUsername() {
      //const $q = useQuasar()
        axios.get('/api/getUsername').then(res => {
          console.log("Zwei: " + res.data);
          this.loadUserAttributes(res.data);
        }).catch(() => {
          /*$q.notify({
            type: 'negative',
            message: 'Laden fehlgeschlagen',
            caption: 'Benutzername konnten nicht geladen werden'
          })*/
        })
    },
    loadUserAttributes(username) {
      //const $q = useQuasar()
      axios.get('api/users/' + username).then(res => {
        this.fullName = res.data.firstname + " " + res.data.lastname;
        for(let i = 0; i < res.data.authorities.length; i++){
          if(res.data.authorities[i].authority === "ADMIN"){
            this.userAdmin = true;
          }
          if(res.data.authorities[i].authority === "ISSUER"){
            this.userIssuer = true;
          }
          if(res.data.authorities[i].authority === "EDITOR"){
            this.userEditor = true;
          }
        }
      }).catch(() => {
        /*$q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Attribute des Benutzers konnte nicht geladen werden'
        })*/
      })
    }
  },
  setup() {
    const router = useRouter()
    const userStore = useUserStore()

    function logout(){
      userStore.logout()
      router.push('/')
    }

    return {userStore, logout}
  },

  mounted() {
    if(this.userStore.authenticated){
      this.loadUsername();
    }
  }
}


</script>

<style scoped>
</style>
