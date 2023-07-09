<template>
  <q-layout view="hHh lpR fFf" :style="{ color: fontColor, backgroundColor: backgroundColor }">

    <q-header elevated class="bg-primary text-white" height-hint="98" >
      <q-toolbar :style="{ backgroundColor: foregroundColor }">
        <!-- Wenn man Admin ist, kann man das Bild ändern -->
        <img
            v-if="userStore.authenticated && userStore.admin"
            :src="logo"
            alt="Logo"
            class="image-container"
            @click="openImageUploader" />
        <!-- Wenn nicht, dann das Bild nicht clickable -->
        <img
            v-else
            :src="logo"
            class="image-container" />

        <!-- Input für Bildupload (ausgeblendet) -->
        <input type="file"
               accept="image/*"
               @change="updateLogo"
               style="display: none"
               ref="imageInput" />

        <q-toolbar-title>
        <span  v-if="userStore.authenticated && userStore.admin"
               @click="startEditing" >{{ websiteName }}</span>
          <span v-else >{{ websiteName }}</span>
        </q-toolbar-title>

        <q-dialog v-model="editDialogVisible" persistent>
          <q-card>
            <q-card-section>
              <q-form @submit="updateName">
                <q-card-title>Edit website name</q-card-title>
                <div class="q-gutter-md">
                  <q-input v-model="editedName.websiteName" label="Website Name" />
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



        <q-btn-dropdown
            v-if="userStore.authenticated"
            :style="{ backgroundColor: backgroundColor, color: backgroundColor === fontColor ? '#ffffff' : fontColor }"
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

      <q-tabs align="left" :style="{ backgroundColor: foregroundColor }">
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

              <!-- FONTCOLOR -->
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
                    <q-btn
                        class="edit-button"
                        @click="updateColors"
                        :style="{ backgroundColor: fontColor, color: fontColor === '#ffffff' ? 'black' : 'white' }"
                        label="Save"
                        round
                    ></q-btn>
                  </div>
                </div>
              </q-btn-dropdown>

              <!-- FOREGROUNDCOLOR -->
              <q-btn-dropdown
                  v-if="userStore.authenticated && userStore.admin"
                  v-model="isDropdownOpen2"
                  class="q-ma-md"
                  round
                  :style="{ backgroundColor: foregroundColor === '#ffffff' ? '#000000' : foregroundColor }"
                  label="Vordergrundfarbe"
              >
                <div class="column" style="text-align: center;">
                  <div v-show="showColorOptions2">
                    <div class="q-pa-md">
                      <q-color v-model="foregroundColor" />
                    </div>
                    <q-btn
                        class="edit-button"
                        @click="updateColors"
                        :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                        label="Save"
                        round
                    ></q-btn>
                  </div>
                </div>
              </q-btn-dropdown>

              <!-- BACKGROUNDCOLOR -->
              <q-btn-dropdown
                  v-if="userStore.authenticated && userStore.admin"
                  v-model="isDropdownOpen3"
                  class="q-ma-md"
                  round
                  :style="{ backgroundColor: backgroundColor === '#ffffff' ? '#000000' : backgroundColor }"
                  label="Hintergrundfarbe"
              >
                <div class="column" style="text-align: center;">
                  <div v-show="showColorOptions3">
                    <div class="q-pa-md">
                      <q-color v-model="backgroundColor"/>
                    </div>
                    <q-btn
                        class="edit-button"
                        @click="updateColors"
                        :style="{ backgroundColor: backgroundColor, color: backgroundColor === '#ffffff' ? 'black' : 'white' }"
                        label="Save"
                        round
                    ></q-btn>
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
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {useRouter} from "vue-router";
import axios from "axios";
import {reactive, ref} from "vue";

export default {
  data() {
    return {
      fullName: this.loadUsername(),
      userAdmin: false,
      userIssuer: false,
      userEditor: false,
      isDropdownOpen1: false,
      isDropdownOpen2: false,
      isDropdownOpen3: false,
      showColorOptions1: true,
      showColorOptions2: true,
      showColorOptions3: true
    };
  },

  // Änderungen von Farben überwachen
  watch: {
    fontColor(newValue) {
      this.editedColors.fontColor = newValue;
    },
    foregroundColor(newValue) {
      this.editedColors.foregroundColor = newValue;
    },
    backgroundColor(newValue) {
      this.editedColors.backgroundColor = newValue;
    }
  },

  methods: {
    updateLogo(event) {
      // Das ausgewählte Bild aus der Dateiauswahl erhalten
      const file = event.target.files[0]
      if (file) {
        const reader = new FileReader()
        reader.onload = () => {
          // Das Bild aktualisieren
          this.logo = reader.result
        }
        // Das Bild in eine Daten-URL umwandeln
        reader.readAsDataURL(file)
      }

      console.log("editedLogo.Logo:", this.editedLogo.logo)
      console.log("editedLogo.Logo:", this.logo)

      const newLogo = {
        companyName: this.editedLogo.companyName,
        logo: this.logo,
      }

      this.designStore.updateLogo(newLogo)

    },
    openImageUploader() {
      // Den Dateiauswahldialog öffnen, wenn man auf das Bild klickt
      this.$refs.imageInput.click();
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
    const designStore = useDesignStore()

    const logo = ref(null)
    const fontColor = ref(null)
    const backgroundColor  = ref(null)
    const foregroundColor  = ref(null)
    const websiteName = ref(null)
    const companyName = ref(null)
    const editDialogVisible = ref(false)

    const editedColors = reactive({
      companyName: "",
      fontColor: "",
      backgroundColor: "",
      foregroundColor: ""
    });

    const editedName = reactive({
      companyName: "",
      websiteName: ""
        }
    )

    const editedLogo = reactive({
          companyName: "",
          logo: ""
        }
    )

    designStore.requestDesigns().then(() => {
      fontColor.value = designStore.design[0].fontColor
      backgroundColor.value = designStore.design[0].backgroundColor
      foregroundColor.value = designStore.design[0].foregroundColor
      companyName.value = designStore.design[0]
      websiteName.value = designStore.design[0].websiteName
      logo.value = designStore.design[0].logo

      // Erste Werte in die editedColors kopieren
      editedColors.companyName = designStore.design[0].companyName
      editedColors.fontColor = fontColor.value
      editedColors.backgroundColor = backgroundColor.value
      editedColors.foregroundColor = foregroundColor.value

      // Erste Werte in die editedName kopieren
      editedName.companyName = designStore.design[0].companyName
      editedName.websiteName = websiteName.value

      // Erste Werte in die editedLogo kopieren
      editedLogo.companyName = designStore.design[0].companyName
      editedLogo.logo = designStore.design[0].logo

      /*console.log('first backgroundColor: ',  editedColors.backgroundColor);
      console.log('first foregroundColor: ',  editedColors.foregroundColor);
      console.log('first fontColor: ',  editedColors.fontColor);*/
    })
    function updateColors() {
     /* console.log("updateColors called");
      console.log('new backgroundColor: ',  editedColors.backgroundColor);
      console.log('new foregroundColor: ',  editedColors.foregroundColor);
      console.log('new fontColor: ',  editedColors.fontColor);*/

      const colors = {
        companyName: editedColors.companyName,
        backgroundColor: editedColors.backgroundColor,
        foregroundColor: editedColors.foregroundColor,
        fontColor: editedColors.fontColor,
      };

     /* console.log('colors.backgroundColor: ',  colors.backgroundColor);
      console.log('colors.foregroundColor: ',  colors.foregroundColor);
      console.log('colors.fontColor: ',  colors.fontColor);*/

      return new Promise((resolve, reject) => {
        designStore.updateColors(colors)
            .then(() => {
              console.log("Farben erfolgreich aktualisiert");
              // Daten aktualisieren
              fontColor.value = colors.fontColor;
              backgroundColor.value = colors.backgroundColor;
              foregroundColor.value = colors.foregroundColor;
              // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
              resolve();
            })
            .catch((error) => {
              console.error("Fehler beim Aktualisieren der Farben:", error);
              // Fehler bei der Aktualisierung der Farben
              reject(error);
            });
      })

    }

    function updateName() {
      console.log("updateName called")

      const newTitle = {
        companyName: editedName.companyName,
        websiteName: editedName.websiteName
      };

      console.log('newTitle', newTitle.websiteName)
      console.log('newTitle.companyName', newTitle.companyName)

      designStore.updateName(newTitle)
      console.log("Title erfolgreich aktualisiert")

      // Daten aktualiseren
      websiteName.value = newTitle.websiteName

      closeEditDialog()
    }

    function startEditing() {
      editDialogVisible.value = true
    }

    function closeEditDialog() {
      console.log("closeEditDialog")
      editDialogVisible.value = false
    }

    function logout(){
      userStore.logout()
      router.push('/')
    }

    return {userStore, logout, designStore,
      fontColor, backgroundColor, foregroundColor, companyName, editedColors, updateColors,
      startEditing, closeEditDialog, websiteName, editDialogVisible, editedName, updateName,
      editedLogo, logo}
  },

  mounted() {
    if(this.userStore.authenticated){
      this.loadUsername();
    }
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
