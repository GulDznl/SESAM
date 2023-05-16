<template>

  <router-link :to=" { name: 'issue-credential-id', params: { selectedCredentialSchemeID: credentialID} }">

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

    credentialID: {
      type: Number,
      required: true
    }


  }
}
</script>

<style scoped>

</style>