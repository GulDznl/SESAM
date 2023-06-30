<template>
  <div class="imprint-container">
    <h1>Impressum</h1>
    <div class="imprint-content" v-if="!editing">
      <p>{{ editedTexts.companyName }}</p>
      <p>Addresse:</p>
      <p>{{ editedTexts.street }}</p>
      <p>{{ editedTexts.postalCode }}</p>
      <p>{{ editedTexts.country }}</p>
      <p>{{ editedTexts.phone }}</p>
      <p>{{ editedTexts.email }}</p>
    </div>
    <q-dialog v-model="editing" persistent>
      <q-card>
        <q-card-section>
          <q-card-title>Edit Impressum</q-card-title>
          <q-card-main>
            <q-input v-model="editedTexts.companyName" label="Company Name"></q-input>
            <q-input v-model="editedTexts.street" label="Street"></q-input>
            <q-input v-model="editedTexts.postalCode" label="Postal Code"></q-input>
            <q-input v-model="editedTexts.country" label="Country"></q-input>
            <q-input v-model="editedTexts.phone" label="Phone"></q-input>
            <q-input v-model="editedTexts.email" label="Email"></q-input>
          </q-card-main>
        </q-card-section>
        <q-card-actions align="right">
          <q-btn label="Cancel" color="primary" @click="cancelEditing" flat></q-btn>
          <q-btn label="Save" color="primary" @click="saveChanges" flat></q-btn>
        </q-card-actions>
      </q-card>
    </q-dialog>
    <q-btn
        v-if="userStore.authenticated"
        class="edit-button"
        @click="startEditing"
        color="primary"
        icon="edit"
        round
      >
    </q-btn>
  </div>
</template>


<script>
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
export default {
  name: "Impressum",
  data() {
    return {
      editing: false,
      editedTexts: {
        companyName: "GP-SE Gruppe 4.1 GmbH",
        street: "Universitätsstraße 25",
        postalCode: "33615 Bielefeld",
        country: "Deutschland",
        phone: "Phone: +1 123-456-7890",
        email: "Email: info@companyname.com"
      }
    };
  },
  methods: {
    startEditing() {
      this.editing = true;
    },
    saveChanges() {
      localStorage.setItem("imprintTexts", JSON.stringify(this.editedTexts));

      // Aktualisiere die Seite, um die Änderungen anzuzeigen
      this.editing = false;
    },
    cancelEditing() {
      this.editing = false;
    }
  },
  mounted() {
    const savedTexts = localStorage.getItem("imprintTexts");
    if (savedTexts) {
      this.editedTexts = JSON.parse(savedTexts);
    }
  },
  setup() {
    const userStore = useUserStore()

    return {userStore}
  }
};
</script>


<style scoped>
.imprint-container {
  max-width: 800px;
  margin: auto;
  padding: 20px;
  background-color: #f0f0f0;
  border: 1px solid #ccc;
  border-radius: 5px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  height: 80vh;
}

.imprint-container h1 {
  text-align: center;
  margin-bottom: 30px;
}
</style>
