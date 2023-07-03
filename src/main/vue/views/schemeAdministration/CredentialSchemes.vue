<template>

  <div>
    <div class="row">
      <div style="display: inline">
        <h3 >        </h3>
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item v-for="credentialScheme in credentialSchemeStore.credentialSchemes">
<!--              <q-card class="full-width">-->
<!--                <q-card-section>-->
<!--                &lt;!&ndash;          <div v-for="credentialScheme in credentialSchemeStore.credentialSchemes">&ndash;&gt;-->

               <div>
                  <q-btn outlined rounded size="xl"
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
<h4>Schema {{selectedCredentialScheme.name}}</h4>
          <h5>Hier gibt es die Möglichkeit eine neue Credentialdefinition zu erstellen:</h5>
          <q-input outlined rounded v-model="inputData[0]" type="text" >
            <label>Name des Credentials</label>
          </q-input>
          <div>Es können Angaben zu Attributen des neuen Credentials festgelegt werden:</div>
          <div v-for="(attribute, index) in selectedCredentialScheme.credentialSchemeAttributes">
            <div v-if="'LocalDate' == attribute.dataType">
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index+1]" type="date">
                <label>{{ attribute.clientRepresentation }} </label></q-input>
            </div>
            <div v-else>
              <q-input outlined rounded :id="attribute.id" v-model="inputData[index+1]" type="text">
                <div style="text-align:center;"><label>{{ attribute.clientRepresentation }}</label></div>
              </q-input>
            </div>
          </div>
          <q-btn unelevated rounded :for="attribute" @click="createCredential" color="primary">Neue Credential-Definition erstellen
          </q-btn>
        </div>
      </div>
    </div>

  </div>
</template>


<script>
import {useCredentialSchemeStore} from "../../stores/credentialSchemes";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import router from "@/main/vue/router";

export default {
  name: "CredentialSchemes",
  data() {
    return {
      selectedCredentialScheme: null,
      inputData: [],
      requirements: [],
      description: ""
    };
  },
  methods: {
     async createCredential() {
       this.requirements.push("requ1")
       this.requirements.push("requ2")
       this.description = "Hier eine Beschreibung"
       const name = this.inputData[0]
       const att=[];
      let i = 1;
      for (const attribute of this.selectedCredentialScheme.credentialSchemeAttributes) {
        const newAtt = {name: attribute.name, clientRepresentation: attribute.clientRepresentation,dataType: attribute.dataType,credentialAttributeValue: this.inputData[i]}
       att.push(newAtt);
        i = i + 1;
      }
      this.credentialStore.requestSaveCredential(name, att,this.selectedCredentialScheme,this.description,this.requirements).then(r =>{} )
    }
  },
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    const credentialStore = useCredentialStore()
    const userStore = useUserStore()
    credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore, credentialStore, userStore}
  },
  created() {
    if(!this.userStore.admin){
      router.push("/no_access");
    }
  }
}
</script>

<style scoped>
</style>