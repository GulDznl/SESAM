<template>
  <div class="publisher-container">
    <h2>Herausgeber-Seite</h2>
    <div class="publisher-content">
      <select v-model="selectedCredentialScheme" class="credential-select">
        <option value="">Wähle eine Credential Definition ID</option>
        <option v-for="credentialScheme in credentialSchemeStore.credentialSchemes" :value="credentialScheme">{{credentialScheme.name}}</option>
      </select>
      <div v-if="selectedCredentialScheme">
        <div v-for="(attribute, index) in selectedCredentialScheme.credentialSchemeAttributes">
          <div v-if="'LocalDate' == attribute.dataType">
            <label :for="attribute">{{attribute.clientRepresentation}}</label>
            <input :id="attribute.id" v-model="inputData[index]" type="date"/>
          </div>
          <div v-else>
            <label :for="attribute">{{attribute.clientRepresentation}}</label>
            <input :id="attribute.id" v-model="inputData[index]" type="text" />
          </div>
        </div>
        <button @click="createCredential">Credential ausstellen</button>
      </div>
    </div>
  </div>
</template>

<script>
import { useCredentialSchemeStore } from "../stores/credentialSchemes";
import {createApp, onMounted, ref} from "vue";
import QRCodeWindow from "@/main/vue/views/schemeAdministration/QRCodeWindow.vue";
import credentialScheme from "../api/credentialScheme";
export default {
  name: "CredentialSchemes",

  data() {

    return {
      inputData: [],
      selectedCredentialScheme: null
    };
  },

  mounted() {
    this.credentialSchemeStore.requestCredentialSchemes().then(
        () => {this.selectedCredentialScheme = ref(
            this.credentialSchemeStore.getCredentialSchemeByID(this.selectedCredentialSchemeID)
        )}
    )
  },

  setup() {

    const credentialSchemeStore = useCredentialSchemeStore();
    credentialSchemeStore.requestCredentialSchemes();

    return { credentialSchemeStore };

  },

  props: ['selectedCredentialSchemeID'],



  methods: {

    async createCredential() {
      const attributes = [];
      let i = 0;
      for (const attribute of this.selectedCredentialScheme.credentialSchemeAttributes) {
        attributes.push({
          attribute: attribute,
          value: this.inputData[i]
        });
        i = i + 1;
      }

      const credentialRequest = {
        credentialScheme: this.selectedCredentialScheme,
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

        const app = createApp(QRCodeWindow, { credentialString });
        app.mount(document.createElement('div'));
        window.open('', '', 'width=500,height=500').document.body.appendChild(app._container);

      } else {
        alert('Das Erstellen des Credentials ist fehlgeschlagen!');
      }
    }
  },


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
