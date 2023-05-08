<template>

  <div>
    <div class="row">
      <div style="display: inline">
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item v-for="credentialScheme in credentialSchemeStore.credentialSchemes">
<!--              <q-card class="full-width">-->
<!--                <q-card-section>-->
<!--                &lt;!&ndash;          <div v-for="credentialScheme in credentialSchemeStore.credentialSchemes">&ndash;&gt;-->

               <div>
                  <q-btn outlined rounded :stretch="true"
                         @click="selectedCredentialScheme = credentialScheme" color="primary" class="full-width">
                    {{ credentialScheme.name }}
                  </q-btn>
                </div>
<!--                </q-card-section>-->
<!--              </q-card>-->
            </q-item>
          </q-list>
        </q-scroll-area>
      </div>
      <div style="text-align:center;">
        <div v-if="selectedCredentialScheme">
<div>Schema {{selectedCredentialScheme.name}}</div>
          <div>Hier gibt es die Möglichkeit eine neue Crdentialdefinition zu erstellen:</div>
          <q-input outlined rounded v-model="inputData[index]" type="text" label="Name des neuen Credentials"/>
          <div v-for="(attribute, index) in selectedCredentialScheme.credentialSchemeAttributes">
            <div v-if="'LocalDate' == attribute.dataType">
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index]" type="date">
                <label>{{ attribute.clientRepresentation }}</label></q-input>
            </div>
            <div v-else>
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index]" type="text">
                <div style="text-align:center;"><label>{{ attribute.clientRepresentation }}</label></div>
              </q-input>
            </div>
          </div>
          <q-btn unelevated rounded :for="attribute" @click="" color="primary">Neue Credential-Definition erstellen
          </q-btn>
          <!--      <button @click="">Credential ausstellen</button>-->
        </div>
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
    return {
      selectedCredentialScheme: null,
      inputData: []
    };
  },
  methods: {},
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore}
  }
}
</script>

<style scoped>
</style>