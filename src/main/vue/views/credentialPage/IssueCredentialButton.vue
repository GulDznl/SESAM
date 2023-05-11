<template>

  <!-- text look -->
  <q-btn v-if="look == 'text'" flat >Ausstellen</q-btn>

  <!-- icon  -->
  <q-btn v-else-if="look == 'icon'" round color="primary" style="margin-left: 5px" icon="person_add_alt">
    <q-tooltip>
      Dieses Credential ausstellen
    </q-tooltip>
  </q-btn>


</template>

<script>
export default {
  name: "IssueCredentialButton",
  props: {
    look: {
      type: String,
      required: true
    }
  }
}
</script>

<style scoped>

</style>