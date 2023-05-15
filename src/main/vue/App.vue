<script setup>
import {RouterView} from 'vue-router'



</script>
<template>
  <q-layout view="hHh lpR fFf">

    <q-header elevated class="bg-primary text-white" height-hint="98">
      <q-toolbar>
        <q-toolbar-title>
          SESAM
        </q-toolbar-title>
      </q-toolbar>

      <q-tabs align="left">
        <q-route-tab to="/" label="START"/>
        <q-route-tab to="/floorplan" label="RAUMPLAN"/>
        <q-route-tab to="/credentials" label="CREDENTIALS"/>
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

<style scoped>
</style>
