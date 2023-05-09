<template>

  <!-- if the credential list is empty -->
  <div v-if="store.credentials.length == 0" style = "text-align: center; background-color: #f36363">
    Keine Credentials gefunden
  </div>

  <!-- else -->
  <div v-else>
    <div class="row">
      <div style="display: inline">


        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item v-for="credential in store.credentials">
              <q-card v-if="store.selectedCredential != null && store.selectedCredential.id == credential.id" class="full-width" style="background-color: #e5e5e5; height: 70px" @click = "store.credentialClickedHandler(credential.id)">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ credential.name }}
                      {{ credential.id }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn v-if="store.isIssuable(credential.id)" round color="primary" style="margin-left: 5px" icon="person_add_alt">
                        <q-tooltip>
                          Dieses Credential ausstellen
                        </q-tooltip>
                      </q-btn>


                    </div>
                  </div>
                </q-card-section>
              </q-card>
              <q-card v-else class="full-width" style="height: 70px" @click = "store.credentialClickedHandler(credential.id)">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ credential.name }}
                      {{ credential.id }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn v-if="store.isIssuable(credential.id)" round color="primary" style="margin-left: 5px" icon="person_add_alt">
                        <q-tooltip>
                          Dieses Credential ausstellen
                        </q-tooltip>
                      </q-btn>


                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area >
      </div>

      <div class="col">

        <div v-if="store.selectedCredential != null">
          <q-card class="full-width">
            <q-card-section>
              <div class="text-h6">{{store.selectedCredential.name}}</div>
            </q-card-section>

            <q-card-section>
              {{store.selectedCredential.description}}
            </q-card-section>
            <q-card-section>
              Herausgeber: (...) <!-- TODO -->
            </q-card-section>

            <q-separator dark />

            <q-card-actions>
              <q-btn v-if="store.isIssuable(store.selectedCredential.id) " flat>Ausstellen</q-btn>
              <div v-else-if="store.isIssuer()" style="text-align: center; color: darkred">
                Sie haben keine Ausstellberechtigung für dieses Credential
              </div>

            </q-card-actions>
          </q-card>

        </div>
        <div v-else>Klicken Sie auf ein Credential, um weitere Informationen anzuzeigen</div>

        <!-- TODO -->
        <div style="background-color: #2b9a19">ausstellen</div>

      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../stores/credentials";

export default {
  name: "Credentials",
  setup() {
    const store = useCredentialStore()
    store.requestCredentials()
    return {store: store}
  },


}
</script>

<style scoped>
</style>

