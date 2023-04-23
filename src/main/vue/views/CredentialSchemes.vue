<template>

  <div>
    <div class="row">
      <div style="display: inline">
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
           <q-item v-for="credentialScheme in credentialSchemeStore.credentialSchemes">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ credentialScheme.name }}
                      {{ credentialScheme.id }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn round color="primary" style="margin-left: 5px" icon="add_alt">
                        <q-tooltip>
                          Neues Credential erstellen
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

<!--      <div class="col">-->

<!--        <div style="background-color: #4b4ba8">detailansicht</div>-->
<!--        <div style="background-color: #2b9a19">ausstellen</div>-->

<!--      </div>-->
    </div>
  </div>
</template>


<script>
import {useCredentialSchemeStore} from "../stores/credentialSchemes";

export default {
  name: "CredentialSchemes",
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
   credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore}
  }
}
</script>

<style scoped>
</style>