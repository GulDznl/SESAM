<template>

  <div class="publisher-container">

    <h4>Herausgeber-Seite</h4>

    <div class="publisher-content">

      <select v-model="selectedCredential" class="credential-select">

        <option value="">Wähle eine Credential Definition ID</option>

        <option v-for="credential in credentialStore.issuableCredentials" :value="credential">{{ credential.name }}
        </option>

      </select>

      <div v-if="selectedCredential">

        <div v-for="(attribute, index) in selectedCredential.credentialAttributes">

          <div v-if="attribute.credentialAttributeValue">

            <div v-if="attribute.dataType === 'LocalDate'">

              <label :for="attribute">{{ attribute.clientRepresentation }}</label>

              <input :id="attribute.id" v-model="attribute.credentialAttributeValue" type="date" disabled/>

            </div>

            <div v-else>

              <label :for="attribute">{{ attribute.clientRepresentation }}</label>

              <input :id="attribute.id" v-model="attribute.credentialAttributeValue" type="text" disabled/>

            </div>

          </div>

          <div v-else>

            <div v-if="attribute.dataType === 'LocalDate'">

              <label :for="attribute">{{ attribute.clientRepresentation }}</label>

              <input :id="attribute.id" v-model="inputData[index]" type="date"/>

            </div>

            <div v-else>

              <label :for="attribute">{{ attribute.clientRepresentation }}</label>

              <input :id="attribute.id" v-model="inputData[index]" type="text"/>

            </div>

          </div>

        </div>
        <div style="margin-top: 20px;">
        <q-scroll-area style="height: 80px;">
          <div v-for="(requirement, index) in credentialRequirements" :key="index">
            <q-checkbox v-model="checkedRequirements[index]" :label="requirement" color="green"/>
          </div>
        </q-scroll-area>
        </div>
        <button @click="createCredential">Credential ausstellen</button>

      </div>

    </div>

  </div>

</template>

<script>

import {useCredentialStore} from "../stores/credentials";

import {createApp, ref} from "vue";

import QRCodeWindow from "@/main/vue/views/schemeAdministration/QRCodeWindow.vue";
import {useQuasar} from "quasar";
import axios from "axios";
import {useRoute, useRouter} from "vue-router";
import {useUserStore} from "@/main/vue/stores/users";

export default {

  name: "CredentialSchemes",

  data() {

    return {

      selectedCredential: null,

      inputData: [],

      checkedRequirements: []

    };

  },

  mounted() {
    const selectedCredentialID = this.route.query.selectedCredentialID
    this.credentialStore.requestCredentials().then(
        () => {
          this.selectedCredential = ref(
              this.credentialStore.getCredentialById(selectedCredentialID)
          )
        }
    )
    this.$watch('selectedCredential', () => {
      if (this.selectedCredential) {
        this.checkedRequirements = Array(this.selectedCredential.requirements.length).fill(false);
      }
    });

  },

  computed: {
    credentialRequirements() {
      if (!this.selectedCredential) {
        return [];
      }
      return Array.from(new Set(this.selectedCredential.requirements));
    }
  },



  methods: {

    async createCredential() {

      if(this.checkedRequirements.includes(false)){
        alert('Bitte überprüfen Sie alle Anforderungen an das Credential.');
        return;
      }

      const attributes = [];

      let i = 0;

      for (const attribute of this.selectedCredential.credentialAttributes) {

        attributes.push({

          attribute: attribute,

          value: this.inputData[i]

        });

        i = i + 1;

      }

      const credentialRequest = {

        credential: this.selectedCredential,

        attributes: attributes

      };

      const response = await fetch('/api/createCredential', {

        method: 'POST',

        headers: {

          'Content-Type': 'application/json'

        },

        body: JSON.stringify(credentialRequest)

      });

      if (response.ok) {

        const credentialString = await response.text();

        this.inputData = [];

        const app = createApp(QRCodeWindow, {credentialString});

        app.mount(document.createElement('div'));

        window.open('', '', 'width=500,height=500').document.body.appendChild(app._container);

      } else {

        alert('Das Erstellen des Credentials ist fehlgeschlagen!');

      }

    }

  },

  setup() {
    const router = useRouter()
    const route = useRoute()
    const userStore = useUserStore()

    const credentialStore = useCredentialStore();

    credentialStore.requestCredentials()
    credentialStore.setIssuableCreds()


    return {credentialStore, userStore, router, route};

  },

  created() {
    if (!this.userStore.issuer) {
      this.router.push("/no_access");
    }
  }

};

</script>

<style>

.publisher-container {

  display: flex;

  justify-content: start;

  align-items: start;

  flex-direction: column;

  max-width: 400px;

  padding: 20px;

  background-color: #f0f0f0;

  border: 1px solid #ccc;

  border-radius: 5px;

  height: 80vh;

  margin: auto;

  flex-direction: column;

}

.publisher-container h2 {

  text-align: start;

  margin-bottom: 30px;

}

.credential-select {

  border-radius: 8px;

  padding: 10px;

  font-size: 16px;

  width: 300px;

}

label {

  font-weight: bold;

}

input {

  margin-bottom: 10px;

  width: 100%;

  padding: 8px;

  border-radius: 4px;

  border: 1px solid #ccc;

}

</style>
