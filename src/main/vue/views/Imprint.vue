<template>
  <div class="imprint-container">
    <h1>Impressum</h1>
    <div class="imprint-content" v-if="!editing">
      <p>{{ companyName }}</p>
      <p style="font-weight: bold;">Adresse:</p>
      <p>{{ street }} {{ streetNumber }}</p>
      <p>{{ postCode }}</p>
      <p>{{ country }}</p>
      <p><strong>Phone:</strong> {{phone }}</p>
      <p><strong>Email:</strong> {{email }}</p>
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
          <q-btn
              label="Cancel"
              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
              @click="cancelEditing"
              flat></q-btn>
          <q-btn
              label="Save"
              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
              @click="saveChanges"
              flat></q-btn>
        </q-card-actions>
      </q-card>
    </q-dialog>
    <q-btn
        v-if="userStore.authenticated"
        class="edit-button"
        @click="startEditing"
        :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
        icon="edit"
        round
      >
    </q-btn>
  </div>
</template>


<script>
import {useUserStore} from "@/main/vue/stores/users";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";

export default {
  name: "Impressum",
  data() {
    return {
      editing: false,
      editedTexts: {
        companyName: "",
        street: "",
        postalCode: "",
        country: "",
        phone: "",
        email: ""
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

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    const companyName = ref(null)
    const street = ref(null)
    const streetNumber = ref(null)
    const  postCode = ref(null)
    const country = ref(null)
    const phone = ref(null)
    const  email = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
      companyName.value = designStore.design[0].companyName
      street.value = designStore.design[0].street
      streetNumber.value = designStore.design[0].streetNumber
      postCode.value = designStore.design[0].postCode
      country.value = designStore.design[0].country
      phone.value = designStore.design[0].phoneNumber
      email.value = designStore.design[0].email
    })

    return {userStore,
      designStore,
      fontColor,
      foregroundColor,
      companyName,
      street,
      streetNumber,
      postCode,
      country,
      phone,
      email}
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
