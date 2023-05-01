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
export default {
  name: "CredentialSchemes",
  data() {
    return {
      selectedCredentialScheme: null,
      inputData: []
    };
  },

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
        alert('Credential created successfully!');
      } else {
        alert('Failed to create credential!');
      }
    }
  },

    /**
    async createCredential() {
      try {
        const credentialRequest = {
          credentialScheme: this.selectedCredentialScheme,
          attributes: this.selectedCredentialScheme.credentialSchemeAttributes.map((attribute, index) => ({
            attribute: attribute,
            value: this.inputData[index]
          }))
        };

        const response = await fetch('/api/createCredential', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(credentialRequest)
        });

        if (response.ok) {
          alert('Credential created successfully!');
        } else {
          alert('Failed to create credential!');
        }
      } catch (error) {
        console.error(error);
      }
    }
  }, **/

  setup() {
    const credentialSchemeStore = useCredentialSchemeStore();
    credentialSchemeStore.requestCredentialSchemes();
    /**const createCredential = async () => {

      alert(this.inputData[0]);

      const attributes = [];
      for (const attribute of this.selectedCredentialScheme.credentialSchemeAttributes) {
        attributes.push({
          first: attribute,
          second: attribute.value
        });
      }

      const credentialRequest = {
        credentialScheme: selectedCredentialScheme,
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
        alert('Credential created successfully!');
      } else {
        alert('Failed to create credential!');
      }
    };**/

    //return { credentialSchemeStore, createCredential };
    return { credentialSchemeStore };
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
