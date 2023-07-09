<template>
  <div class="imprint-container">
    <h1>Impressum</h1>
    <div class="imprint-content">
      <p>{{ companyName }}</p>
      <p style="font-weight: bold;">Adresse:</p>
      <p>{{ street }} {{ streetNumber }}</p>
      <p>{{ postCode }}</p>
      <p>{{ city }}</p>
      <p><strong>Phone:</strong> {{phoneNumber }}</p>
      <p><strong>Email:</strong> {{email }}</p>
    </div>

    <q-dialog v-model="editDialogVisible" persistent>
      <q-card>
        <q-card-section>
          <q-form @submit="updateImpressum">
            <q-card-title>Edit Impressum</q-card-title>
            <div class="q-gutter-md">
              <q-input v-model="editedImpressum.street" label="Street" :value="street" />
              <q-input v-model="editedImpressum.streetNumber" label="Street Number" :value="streetNumber" />
              <q-input v-model="editedImpressum.postCode" label="Postal Code" :value="postCode" />
              <q-input v-model="editedImpressum.city" label="City" :value="city" />
              <q-input v-model="editedImpressum.phoneNumber" label="Phone" :value="phoneNumber" />
              <q-input v-model="editedImpressum.email" label="Email" :value="email" />
              <q-btn
                  type="submit"
                  :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                  label="Save" />
              <q-btn
                  type="reset"
                  :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                  label="Cancel" @click="closeEditDialog" />
            </div>
          </q-form>
        </q-card-section>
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

    };
  },

  // Änderungen von Farben überwachen
  watch: {
    fontColor(newValue) {
      this.fontColor = newValue;
    },
    foregroundColor(newValue) {
      this.foregroundColor = newValue;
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
    const postCode = ref(null)
    const city = ref(null)
    const phoneNumber = ref(null)
    const email = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
      companyName.value = designStore.design[0].companyName
      street.value = designStore.design[0].street
      streetNumber.value = designStore.design[0].streetNumber
      postCode.value = designStore.design[0].postCode
      city.value = designStore.design[0].city
      phoneNumber.value = designStore.design[0].phoneNumber
      email.value = designStore.design[0].email

      // Erste Werte in die editedImpressum kopieren
      editedImpressum.value.companyName = companyName.value
      editedImpressum.value.street = street.value
      editedImpressum.value.streetNumber = streetNumber.value
      editedImpressum.value.postCode = postCode.value
      editedImpressum.value.city = city.value
      editedImpressum.value.phoneNumber = phoneNumber.value
      editedImpressum.value.email = email.value
    })

    const editDialogVisible = ref(false);
    const editedImpressum = ref({
      companyName: companyName,
      street: "",
      city: "",
      streetNumber: "",
      postCode: "",
      phoneNumber: "",
      email: "",
    });

    function updateImpressum() {
      console.log("updateImpressum called");

      const impressum = {
        ...editedImpressum.value,
      };

      designStore.updateImpressum(impressum)
      console.log("Impressum updated successfully");

      // Daten aktualiseren
      street.value = impressum.street
      city.value = impressum.city
      streetNumber.value = impressum.streetNumber
      postCode.value = impressum.postCode
      phoneNumber.value = impressum.phoneNumber
      email.value = impressum.email

      closeEditDialog();

    }

    function startEditing() {
      editDialogVisible.value = true;
    }

    function closeEditDialog() {
      console.log("closeEditDialog");
      editDialogVisible.value = false;
    }

    return {userStore,
      designStore,
      fontColor,
      foregroundColor,
      companyName,
      street,
      streetNumber,
      postCode,
      city,
      phoneNumber,
      email,
      editedImpressum,
      updateImpressum,
      editDialogVisible,
      startEditing,
      closeEditDialog}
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
