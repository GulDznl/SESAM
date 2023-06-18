<script>

import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
import router from "@/main/vue/router";
import credentials from "@/main/vue/views/credentialPage/Credentials.vue";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {useCredentialMappingStore} from "@/main/vue/stores/credentialMappings";

export default {
  name: "Profil",
  computed: {
    credentials() {
      return credentials
    }
  },
  methods: {
    router() {
      return router
    },
    onDiscardProfileData() {
      // setzt die Änderungen zurück
      for (const attr in this.oldProfilData) {
        this.currentProfilData[attr] = this.oldProfilData[attr]
      }
      this.$q.notify({
        position: "center",
        color: 'red',
        textColor: 'white',
        icon: "close",
        message: "Änderungen wurden verworfen."
      })
    },
    onSubmitProfileData(userData) {
      for (const attr in this.oldProfilData) {
        this.oldProfilData[attr] = this.currentProfilData[attr]
      }
      this.userStore.updateUser(userData)
    }
  },

  data() {
    return {leavingPopup: false}
  },

  beforeRouteLeave (to, from, next) {
    let isNotEqual = false
    for (const attr in this.oldProfilData) {
      if (this.currentProfilData[attr] !== this.oldProfilData[attr] && attr !== "issuerCredentials"  && attr !== "authorities") {
        isNotEqual = true
        console.log(attr)
      }
    }
    if (isNotEqual) {
      this.leavingPopup = true
    }

    if (!isNotEqual) {
      next()
    }
  },


  setup() {
    const $q = useQuasar()
    const router = useRouter()

    const userStore = useUserStore()
    const credentialStore = useCredentialStore();
    credentialStore.requestCredentials();

    const oldProfilData = JSON.parse(JSON.stringify(userStore.profildata));
    const currentProfilData = userStore.profildata




    const statusAdmin = ref(null)
    const statusIssuer = ref(null)
    const statusEditor = ref(null)

    const test = ref(null)


    if(userStore.profildata.admin === true) {
      statusAdmin.value = "freigeschaltet"
    }


    if(userStore.profildata.issuer === true) {
      statusIssuer.value = "freigeschaltet"
    }

    if(userStore.profildata.editor === true) {
      statusEditor.value = "freigeschaltet"
    }

    return  {currentProfilData, oldProfilData, userStore, statusAdmin, statusIssuer, statusEditor, credentialStore}


  }
};

</script>

<template>


  <div class="q-pa-md example-row-equal-width fixed-center" style="border-radius: 5px; width: 100vh; height: 82vh; background-color: #f0f0f0; padding: 20px;">

    <!-- Verlassen Popup -->
    <q-dialog persistent square v-model="leavingPopup" >
      <q-card>
        <q-toolbar class="bg-primary text-white">
          <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
            Raum löschen
          </q-toolbar-title>
        </q-toolbar>
        <q-card-section style="font-weight: bold; font-size: 22px">
          Wollen Sie die Änderungen verwerfen?
        </q-card-section>
        <div style="margin-bottom:  20px; margin-left: 20px">
          <q-btn label="Verwerfen" v-close-popup @click="onDiscardProfileData" color="primary"/>
          <q-btn style="margin-left: 10px" label="Abbrechen" v-close-popup color="primary"/>
        </div>
      </q-card>
    </q-dialog>


    <q-card style="width: 100%; height: 79vh">
      <div class="row" style="padding: 10px">
        <!-- Profildaten -->
        <div class="col" style="padding-left: 2px;">
          <q-card-section>
            <div class="text-h4" style="font-weight: bolder">Profildaten</div>
            <q-card-section>
              <q-card style="width: auto;">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Benutzername:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.username}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Vorname:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.firstname}}</span>
                  <q-popup-edit  title="Vorname" v-model="currentProfilData.firstname" auto-save v-slot="scope">
                    <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Nachname:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.lastname}}</span>
                  <q-popup-edit  title="Nachname" v-model="currentProfilData.lastname" auto-save v-slot="scope">
                    <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Geburtstag:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.birthday}}</span>
                  <q-popup-edit  title="Geburtstag" v-model="currentProfilData.birthday" auto-save v-slot="scope">
                    <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Email-Adresse:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.email}}</span>
                  <q-popup-edit  title="Email-Adresse" v-model="currentProfilData.email" auto-save v-slot="scope">
                    <q-input type="email" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Telefonnummer:</span><span style="padding-left: 10px; font-weight: normal">{{currentProfilData.phoneNumber}}</span>
                  <q-popup-edit  title="Telefonnummer" v-model="currentProfilData.phoneNumber" auto-save v-slot="scope">
                    <q-input type="tel" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto;">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Büro:</span>
                  <q-card-section >
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Gebäude:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{currentProfilData.issuerBuilding}}</span>
                        <q-popup-edit title="Gebäude" v-model="currentProfilData.issuerBuilding" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                        </q-popup-edit>
                    </span>
                    <br>
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Etage:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{currentProfilData.issuerFloor}}</span>
                      <q-popup-edit title="Etage" v-model="currentProfilData.issuerFloor" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                      </q-popup-edit>
                    </span>
                    <br>
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Raumname:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{currentProfilData.issuerRoomNumber}}</span>
                      <q-popup-edit title="Raumname" v-model="currentProfilData.issuerRoomNumber" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                      </q-popup-edit>
                    </span>
                  </q-card-section>
                </q-card-section>
              </q-card>
              <q-card-section style="">
                <q-btn label="Speichern" @click="onSubmitProfileData(currentProfilData)" color="primary"/>
                <q-btn style="margin-left: 40px;" label="Verwerfen" @click="onDiscardProfileData"  color="negative"/>
              </q-card-section>
            </q-card-section>
          </q-card-section>
          <!-- Rollen  -->
          <q-card-section>
            <div class="text-h5" style="font-weight: bolder">Rollen</div>
            <q-card-section>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Admin:</span><span style="padding-left: 10px; font-weight: normal">{{statusAdmin}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Herausgeber:</span><span style="padding-left: 10px; font-weight: normal">{{statusIssuer}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Bearbeiter:</span><span style="padding-left: 10px; font-weight: normal">{{statusEditor}}</span>
                </q-card-section>
              </q-card>
            </q-card-section>
          </q-card-section>
        </div>



        <div class="col" style="padding-left: 2px">
          <q-card-section>
            <div class="text-h4" style="font-weight: bolder">Credentials</div>

              <!-- Liste von credentials -->
                <q-scroll-area style="height: 67vh; width: auto; padding-top: 8px">
                  <q-list>
                    <q-item :key="credential.name" @click=""  clickable v-for="credential in credentialStore.credentials">
                      <q-card class="full-width">
                        <q-card-section>
                          <div style="display: flex; justify-content: space-between;">
                            <div style="display: flex; align-items: center; font-weight: bold; font-size: 25px">

                              {{ credential.name }}
                            </div>
                            <div style="text-align: right; display: flex" v-on:click.stop>
                              <q-btn
                                  @click=""
                                  round color="primary"
                                  style="margin-left: 5px"
                                  icon="edit">
                                <q-tooltip>
                                  Diesen Raum bearbeiten
                                </q-tooltip>
                              </q-btn>
                              <q-btn
                                  @click=""
                                  round color="primary"
                                  style="margin-left: 5px"
                                  icon="delete">
                                <q-tooltip>
                                  Diesen Raum löschen
                                </q-tooltip>
                              </q-btn>
                            </div>
                          </div>
                        </q-card-section>
                      </q-card>
                    </q-item>
                  </q-list>
                </q-scroll-area>


          </q-card-section>
        </div>
      </div>
    </q-card>

  </div>

</template>

<style scoped>


</style>