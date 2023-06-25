<template>
  <div @click="goToIssuerPage">

    <!-- text look -->
    <q-btn v-if="look == 'text'" flat color="black">Ausstellen</q-btn>

    <!-- icon  -->
    <q-btn v-else-if="look == 'icon'" round color="primary" style="margin-left: 5px" icon="person_add_alt">
      <q-tooltip>
      Dieses Credential ausstellen
      </q-tooltip>
    </q-btn>
  </div>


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



  },
  methods: {
    goToIssuerPage() {
      this.$router.push({ path: "/publisher", query: { selectedCredentialID: this.credentialID } });
    }
  }
}
</script>

<style scoped>

</style>