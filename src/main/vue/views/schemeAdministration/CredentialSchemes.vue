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
          <div>Hier gibt es die Möglichkeit eine neue Credentialdefinition zu erstellen:</div>
          <q-input outlined rounded v-model="inputData[0]" type="text" label="Name des neuen Credentials"/>
          <div v-for="(attribute, index) in selectedCredentialScheme.credentialSchemeAttributes">
            <div v-if="'LocalDate' == attribute.dataType">
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index+1]" type="date">
                <label>{{ attribute.clientRepresentation }}</label></q-input>
            </div>
            <div v-else>
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index+1]" type="text">
                <div style="text-align:center;"><label>{{ attribute.clientRepresentation }}</label></div>
              </q-input>
            </div>
          </div>
          <q-btn unelevated rounded :for="attribute" @click="createCredential" color="primary">Neue Credential-Definition erstellen
          </q-btn>
          <div>loooooool</div>
        </div>
      </div>
    </div>

  </div>
</template>


<script>
import {useCredentialSchemeStore} from "../../stores/credentialSchemes";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {ref} from "vue";

export default {
  name: "CredentialSchemes",
  data() {
    return {
      selectedCredentialScheme: null,
      inputData: [],
    };
  },
  methods: {
     async createCredential() {
       const credential = ref({
         id:"1",
         name: this.inputData[0],
         attributes:[]
       })
       const att=[];
      // attributes.push({
      //   attribute: attribute,
      //   value: this.inputData[0]
      // });
      let i = 1;
      for (const attribute of this.selectedCredentialScheme.credentialSchemeAttributes) {
        const newAtt = {id: 234,name: attribute.name, dataType: attribute.dataType,credentialAttributeValue: "testhier"}
       att.push(newAtt);
        i = i + 1;
      }
      credential.attributes = att;
       alert("angekommen3")
      this.credentialStore.requestSaveCredential(credential)
       alert("angekommen4")
    }
  },
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    const credentialStore = useCredentialStore()
    credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore, credentialStore}
  }
}
</script>

<style scoped>
</style>