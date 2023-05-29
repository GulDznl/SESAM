<template>

  <div class="publisher-container">

    <h2>Herausgeber-Seite</h2>

    <div class="publisher-content">

      <select v-model="selectedCredential" class="credential-select">

        <option value="">Wähle eine Credential Definition ID</option>

        <option v-for="credential in credentialStore.credentials" :value="credential">{{credential.name}}</option>

      </select>

      <div v-if="selectedCredential">

        <div v-for="(attribute, index) in selectedCredential.credentialAttributes">

          <div v-if="attribute.credentialAttributeValue">

            <div v-if="attribute.dataType === 'LocalDate'">

              <label :for="attribute">{{attribute.clientRepresentation}}</label>

              <input :id="attribute.id" v-model="attribute.credentialAttributeValue" type="date" disabled />

            </div>

            <div v-else>

              <label :for="attribute">{{attribute.clientRepresentation}}</label>

              <input :id="attribute.id" v-model="attribute.credentialAttributeValue" type="text" disabled />

            </div>

          </div>

          <div v-else>

            <div v-if="attribute.dataType === 'LocalDate'">

              <label :for="attribute">{{attribute.clientRepresentation}}</label>

              <input :id="attribute.id" v-model="inputData[index]" type="date"/>

            </div>

            <div v-else>

              <label :for="attribute">{{attribute.clientRepresentation}}</label>

              <input :id="attribute.id" v-model="inputData[index]" type="text" />

            </div>

          </div>

        </div>

        <button @click="createCredential">Credential ausstellen</button>

      </div>

    </div>

  </div>

</template>

<script>

import { useCredentialStore } from "../stores/credentials";

import {createApp, ref} from "vue";

import QRCodeWindow from "@/main/vue/views/schemeAdministration/QRCodeWindow.vue";
import {useQuasar} from "quasar";
import axios from "axios";
import router from "@/main/vue/router";
import {useRouter} from "vue-router";

export default {

  name: "CredentialSchemes",

  data() {

    return {

      selectedCredential: null,

      inputData: []

    };

  },

  mounted() {

    this.credentialStore.requestCredentials().then(

        () => {this.selectedCredential = ref(
            this.credentialStore.getCredentialById(this.selectedCredentialID)
        )
        }

    )

  },


  props: ['selectedCredentialID'],

  methods: {

    async createCredential() {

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

        const app = createApp(QRCodeWindow, { credentialString });

        app.mount(document.createElement('div'));

        window.open('', '', 'width=500,height=500').document.body.appendChild(app._container);

      } else {

        alert('Das Erstellen des Credentials ist fehlgeschlagen!');

      }

    },
    loadUsername() {
      const $q = useQuasar()
      axios.get('/api/getUsername').then(res => {
        this.loadUserRoles(res.data);
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Benutzername konnten nicht geladen werden'
        })
      })
    },
    loadUserRoles(username) {
      const $q = useQuasar()
      axios.get('api/users/' + username).then(res => {
        if(!res.data.issuer){
          router.push("/no_access");
        }
      }).catch(() => {
        $q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Name des Benutzers konnte nicht geladen werden'
        })
      })
    }

  },

  setup() {
    const router = useRouter()

    const credentialStore = useCredentialStore();

    credentialStore.requestCredentials();

    return { credentialStore };

  },

  created() {
    this.loadUsername();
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
