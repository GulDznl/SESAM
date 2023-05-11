<template>
  <q-card-section>
    <div style="display: flex; justify-content: space-between;">
      <div
          style="display: flex; align-items: center;">

        {{ credential.name }}
        {{ credential.id }}


      </div>
      <div style="text-align: right; display: flex">

        <q-btn v-if="showIssuerButton" round color="primary" style="margin-left: 5px" icon="person_add_alt">
          <q-tooltip>
            Dieses Credential ausstellen
          </q-tooltip>
        </q-btn>


      </div>
    </div>
  </q-card-section>
</template>

<script>

import {useCredentialStore} from "../../stores/credentials";

export default {
  name: "CredentialQCardContent",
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