<template>
  <q-layout view="hHh lpR fFf" :style="{ color: fontColor, backgroundColor: selectedColor }">

    <q-header elevated class="bg-primary text-white" height-hint="98">
      <q-toolbar>
        <!-- Wenn man Admin ist, kann man das Bild ändern -->
        <img
            v-if="userStore.authenticated && userStore.admin"
            :src="imageSrc"
            alt="Hochgeladenes Bild"
            class="image-container"
            @click="openImageUploader" />
        <!-- Wenn nicht, dann das Bild nicht clickable -->
        <img
            v-else
            :src="imageSrc"
            class="image-container" />

        <!-- Input für Bildupload (ausgeblendet) -->
        <input type="file" accept="image/*" @change="handleImageUpload" style="display: none" ref="imageInput" />

        <q-toolbar-title>
          <span v-if="!editTitle">{{ title }}</span>
          <q-input
              v-else-if="userStore.authenticated && userStore.admin" v-model="newTitle"
              dense
              filled
              type="text"
              size="20px"
              @keydown.enter="saveTitle()"
              @keydown.esc="cancelEdit()"
              ref="input"
              style="width: 120px"
          />

          <!-- Edit-Button für SESAM-Text -->
          <q-icon v-if="!editTitle && userStore.authenticated && userStore.admin"
                  name="edit"
                  size="20px"
                  class="cursor-pointer ml-2"
                  @click="editTitle = true"></q-icon>

        </q-toolbar-title>

        <q-btn-dropdown
            v-if="userStore.authenticated"
            color="white"
            :text-color="fontColor"
            style="width: auto; font-size: 15px"
            :label="userStore.fullName"
        >
          <div class="column" :style="{ textAlign: 'center', color: fontColor }" >
            <div class="text-h7 q-mb-md">
              <q-item class="items-center" @click="this.$router.push('/profile')" clickable>
                <q-icon class="absolute-center" name="account_circle" :color="fontColor" size="3em"></q-icon>
              </q-item>
            </div>
            <div
                v-if="userStore.admin"
                class="text-h7 q-mb-md"
                :style="{ fontWeight: 'bold', color: fontColor }"
            >Admin
            </div>
            <div
                v-if="userStore.issuer"
                class="text-h7 q-mb-md"
                :style="{ fontWeight: 'bold', color: fontColor }"
            >Herausgeber
            </div>
            <div
                v-if="userStore.editor"
                class="text-h7 q-mb-md"
                :style="{ fontWeight: 'bold', color: fontColor }"
            >Bearbeiter
            </div>
            <q-btn
                text-color="white"
                @click="logout()"
                label="Abmelden"
                :style="{ backgroundColor: fontColor }"
            ></q-btn>
          </div>
        </q-btn-dropdown>

      </q-toolbar>

      <q-tabs align="left">
        <q-route-tab to="/" label="START"/>
        <q-route-tab v-if="userStore.authenticated" to="/todos" label="ToDos"/>
        <q-route-tab to="/floorplan" label="RAUMPLAN"/>
        <q-route-tab to="/credentials" label="CREDENTIALS"/>
        <q-route-tab v-if="userStore.authenticated && userStore.editor" to="/canvas" label="BEARBEITER"/>
        <q-route-tab v-if="userStore.authenticated && userStore.admin" to="/credentialSchemes" label="SCHEMAS"/>
        <q-route-tab v-if="userStore.authenticated && userStore.issuer" to="/publisher" label="Herausgeber-Seite"/>
        <q-route-tab v-if="userStore.authenticated && userStore.admin" to="/admin" label="Admin-Seite"/>
        <q-route-tab to="/imprint" label="Impressum"/>
      </q-tabs>
    </q-header>

    <q-page-container>
      <div class="row">
        <div class="col">
          <router-view/>
        </div>
        <div class="col-auto">
          <q-footer elevated class="bg-grey-8 text-white">
            <q-toolbar>
              <q-toolbar-title>
              </q-toolbar-title>
              <q-btn-dropdown
                  v-if="userStore.authenticated && userStore.admin"
                  v-model="isDropdownOpen1"
                  class="q-ma-md"
                  round
                  :style="{ backgroundColor: fontColor }"
                  label="Schriftfarbe"
              >
                <div class="column" style="text-align: center;">
                  <div v-show="showColorOptions1">
                    <div class="q-pa-md">
                      <q-color v-model="fontColor" />
                    </div>
                  </div>
                </div>
              </q-btn-dropdown>
              <q-btn-dropdown
                  v-if="userStore.authenticated && userStore.admin"
                  v-model="isDropdownOpen2"
                  class="q-ma-md"
                  round
                  :style="{ backgroundColor: selectedColor === '#ffffff' ? '#000000' : selectedColor }"
                  label="Hintergrundfarbe"
              >
                <div class="column" style="text-align: center;">
                  <div v-show="showColorOptions2">
                    <div class="q-pa-md">
                      <q-color v-model="selectedColor" />
                    </div>
                  </div>
                </div>
              </q-btn-dropdown>
            </q-toolbar>
          </q-footer>
        </div>
      </div>
    </q-page-container>

  </q-layout>
</template>

<script>
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";

import axios from "axios";


export default {
  data() {
    return {



      imageSrc: 'src/main/resources/logo/telekomLogo.png',
      editTitle: false,
      title: "SESAM",
      newTitle: "",
      fullName: this.loadUsername(),
      userAdmin: false,
      userIssuer: false,
      userEditor: false,
      isDropdownOpen1: false,
      isDropdownOpen2: false,
      fontColor: "#000000", // Voreingestellte Farbe
      selectedColor: "#ffffff", // Voreingestellte Farbe
      showColorOptions1: true,
      showColorOptions2: true,
    };

  },

  methods: {
    handleImageUpload(event) {
      // Das ausgewählte Bild aus der Dateiauswahl erhalten
      const file = event.target.files[0];
      if (file) {
        const reader = new FileReader();
        reader.onload = () => {
          const imageUrl = reader.result;
          // Das Bild aktualisieren
          this.imageSrc = imageUrl;
        };
        // Das Bild in eine Daten-URL umwandeln
        reader.readAsDataURL(file);
      }
    },
    openImageUploader() {
      this.$refs.imageInput.click(); // Öffne den Dateiauswahldialog, wenn auf das Bild geklickt wird
    },

    saveTitle() {
      this.title = this.newTitle;
      this.editTitle = false;
      // Fügen Sie hier den Code ein, um den neuen Titel zu speichern
    },
    cancelEdit() {
      this.editTitle = false;
    },
    loadUsername() {
      //const $q = useQuasar()
        axios.get('/api/getUsername').then(res => {
          console.log("Zwei: " + res.data);
          this.loadUserAttributes(res.data);
        }).catch(() => {
          /*$q.notify({
            type: 'negative',
            message: 'Laden fehlgeschlagen',
            caption: 'Benutzername konnten nicht geladen werden'
          })*/
        })
    },
    loadUserAttributes(username) {
      //const $q = useQuasar()
      axios.get('api/users/' + username).then(res => {
        this.fullName = res.data.firstname + " " + res.data.lastname;
        for(let i = 0; i < res.data.authorities.length; i++){
          if(res.data.authorities[i].authority === "ADMIN"){
            this.userAdmin = true;
          }
          if(res.data.authorities[i].authority === "ISSUER"){
            this.userIssuer = true;
          }
          if(res.data.authorities[i].authority === "EDITOR"){
            this.userEditor = true;
          }
        }
      }).catch(() => {
        /*$q.notify({
          type: 'negative',
          message: 'Laden fehlgeschlagen',
          caption: 'Attribute des Benutzers konnte nicht geladen werden'
        })*/
      })
    }

  },
  setup() {
    const router = useRouter()
    const userStore = useUserStore()
    console.log("TEST")
    console.log(userStore.fullName)
    function logout(){
      userStore.logout()
      router.push('/')
    }

    return {userStore, logout}
  },

  mounted() {
    if(this.userStore.authenticated){
      this.loadUsername();
    }
    // CSS-Variablen festlegen
    document.documentElement.style.setProperty('--primary', this.selectedColor);

  }
}


</script>

<style >
.image-container {
  width: 2cm;
  height: 2cm;
  object-fit: contain;
  cursor: pointer;
}







</style>
