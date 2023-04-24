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

                      <q-btn @click="schemeId=credentialScheme.id; component='SchemeInfo'" round color="primary" style="margin-left: 5px"
                             icon="info"/>
<!--                      component='SchemeInfo'-->
                    </div>
                  </div>
                </q-card-section>
              </q-card>

            </q-item>
          </q-list>
        </q-scroll-area>
      </div>
      <div>
        <component :is="component" :scheme="schemeId"/>
      </div>
    </div>

  </div>
</template>


<script>
import {useCredentialSchemeStore} from "../../stores/credentialSchemes";
import SchemeInfo from "./SchemeInfo.vue"
import SchemeStartPage from "./SchemeStartPage.vue"

export default {
  name: "CredentialSchemes",
  components: {SchemeInfo, SchemeStartPage},
  data() {
    return {component: "SchemeStartPage", schemeId: 0};
  },
  methods: {

  },
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore}
  }
}
</script>

<style scoped>
</style>