<template>
  <div class="publisher-container">
    <h2>Herausgeber-Seite</h2>
    <div class="publisher-content">
      <select v-model="selectedCredential" class="credential-select">
        <option value="">Wähle eine Credential Definition ID</option>
        <option v-for="credential in credentials" :value="credential.id">{{credential.credentialDefinitionId}}</option>
      </select>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: "Herausgeber-Seite",
  data() {
    return {
      credentials: [],
      selectedCredential: ''
    }
  },
  created() {
    this.loadCredentials();
  },
  methods: {
    loadCredentials() {
      axios.get('/credential-definitions')
          .then(response => {
            this.credentials = response.data;
          })
          .catch(error => {
            console.error(error);
          });
    }
  }
}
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
</style>