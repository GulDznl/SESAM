<template>

  <router-link :to=" { path: link, params: { selectedCredentialSchemeID: 1} }">

    <!-- text look -->
    <q-btn v-if="look == 'text'" flat color="black">Ausstellen</q-btn>

    <!-- icon  -->
    <q-btn v-else-if="look == 'icon'" round color="primary" style="margin-left: 5px" icon="person_add_alt">
      <q-tooltip>
      Dieses Credential ausstellen
      </q-tooltip>
    </q-btn>
  </router-link>


</template>

<script>
export default {
  name: "IssueCredentialButton",
  props: {
    look: {
      type: String,
      required: true
    },

    link: {
      type: String,
      required: true
    },

    credentialID: {
      type: String,
      required: true
    }


  }
}
</script>

<style scoped>

</style>