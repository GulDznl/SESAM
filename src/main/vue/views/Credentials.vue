<template>

  <div>
    <div class="row">
      <div style="display: inline">
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item  v-for="credentialM in credentialMappingStore.credentialMappings">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ credentialM.name }}


                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
      </div>

      <div style="display: inline">
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item v-for="credential in credentialStore.credentials">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ credential.name }}
                      {{ credential.id }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <!-- TODO hide this button for users without permission -->
                      <q-btn round color="primary" style="margin-left: 5px" icon="person_add_alt">
                        <q-tooltip>
                          Dieses Credential ausstellen
                        </q-tooltip>
                      </q-btn>

                      <q-btn round color="primary" style="margin-left: 5px" icon="info"/>

                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
      </div>

      <div class="col">

        <div style="background-color: #4b4ba8">detailansicht</div>
        <div style="background-color: #2b9a19">ausstellen</div>

      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../stores/credentials";
import {useCredentialMappingStore} from "../stores/credentialMappings";

export default {
  name: "Credentials",
  setup() {
    const credentialStore = useCredentialStore()
    const credentialMappingStore = useCredentialMappingStore()
    credentialStore.requestCredentials()
    credentialMappingStore.requestCredentialMappings()

    return {credentialStore,credentialMappingStore}
  }
}
</script>

<style scoped>
</style>

