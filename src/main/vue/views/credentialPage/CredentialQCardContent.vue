<template>
  <q-card-section>
    <div style="display: flex; justify-content: space-between;">
      <div
          style="display: flex; align-items: center;">

        {{ credential.name }}
        {{ credential.id }}


      </div>
      <div style="text-align: right; display: flex">

        <IssueCredentialButton
            look="icon"
            link="/publisher"
            credential-i-d={{credential.id}}
            v-if="showIssuerButton" />




      </div>
    </div>
  </q-card-section>
</template>

<script>

import {useCredentialStore} from "../../stores/credentials";
import IssueCredentialButton from "./IssueCredentialButton.vue";

export default {
  name: "CredentialQCardContent",
  components: {IssueCredentialButton},
  props: {
    store: {
      type: Object,
      required: true
    },
    // The credential that this list item is showing
    credential: {
      type: Object,
      required: true
    },
    showIssuerButton: {
      type: Boolean,
      required: true
    }

  }
}
</script>

<style scoped>

</style>