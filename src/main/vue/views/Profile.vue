<template>


  <div class="q-pa-md example-row-equal-width fixed-center"  style="overflow: scroll; border-radius: 5px; width: 100%; height: 100%; background-color: #f0f0f0; padding: 20px;">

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
          <q-btn size="16px" label="Verwerfen" v-close-popup @click="onDiscardProfileData" color="primary"/>
          <q-btn size="16px" style="margin-left: 10px" label="Abbrechen" v-close-popup color="primary"/>
        </div>
      </q-card>
    </q-dialog>


    <q-card class="fixed-center" style="margin-top: 48px; width: 96%;">
      <div class="row" style="padding: 10px">
        <!-- Profildaten -->
        <div class="col" style="padding-left: 2px;">
          <q-card-section style="font-size: 15px">
            <div class="text-h5" style="font-weight: bolder">Profildaten</div>
            <q-form>
              <q-card-section>
                <q-card style="width: auto;">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Benutzername: </span>{{currentProfilData.username}}
                  </q-card-section>
                </q-card>
                <q-card style="width: auto; cursor: pointer">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Vorname: </span> {{currentProfilData.firstname}}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round color="primary"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Vornamen bearbeiten
                          </q-tooltip>
                          <q-popup-edit  title="Vorname" v-model="currentProfilData.firstname" auto-save v-slot="scope">
                            <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set"
                                     :rules="[val => isValidAlphabetic(val) || 'Bitte nur Buchstaben eingeben.']"
                            />
                          </q-popup-edit>
                        </q-btn>
                      </div>
                    </div>
                  </q-card-section>
                </q-card>
                <q-card style="width: auto; cursor: pointer">
                  <q-card-section>

                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Nachname: </span>{{currentProfilData.lastname}}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round color="primary"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Nachnamen bearbeiten
                          </q-tooltip>
                          <q-popup-edit  title="Nachname" v-model="currentProfilData.lastname" auto-save v-slot="scope">
                            <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set"
                                     :rules="[val => isValidAlphabetic(val) || 'Bitte nur Buchstaben eingeben.']"
                            />
                          </q-popup-edit>
                        </q-btn>
                      </div>
                    </div>
                  </q-card-section>
                </q-card>
                <q-card style="width: auto; cursor: pointer">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Geburtstag: </span>{{currentProfilData.birthday}}
                  </q-card-section>
                </q-card>
                <q-card style="width: auto; cursor: pointer">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Email-Adresse: </span>{{currentProfilData.email}}
                  </q-card-section>
                </q-card>
                <q-card style="width: auto; cursor: pointer">
                  <q-card-section>


                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Telefonnummer: </span>{{currentProfilData.phoneNumber}}

                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round color="primary"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Telefonnummer bearbeiten
                          </q-tooltip>
                          <q-popup-edit  title="Telefonnummer" v-model="currentProfilData.phoneNumber" auto-save v-slot="scope">
                            <q-input type="tel" v-model="scope.value" dense autofocus @keyup.enter="scope.set" />
                          </q-popup-edit>
                        </q-btn>
                      </div>
                    </div>

                  </q-card-section>
                </q-card>
                <q-card style="width: auto;">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Büro:</span>


                      <div style="display: flex; justify-content: space-between;">
                        <div>
                          <span style="padding-left: 20px; font-weight: bold; cursor: pointer">Gebäude: </span>{{currentProfilData.issuerBuilding}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round color="primary"
                              style="margin-left: 5px"
                              icon="edit">
                            <q-tooltip>
                              Gebäude bearbeiten
                            </q-tooltip>
                            <q-popup-edit title="Gebäude" v-model="currentProfilData.issuerBuilding" auto-save v-slot="scope">
                              <q-select v-model="selectedBuilding" :options=buildings @update:model-value="selectedFloor = ''; currentProfilData.issuerFloor = ''; selectedRoom = ''; currentProfilData.issuerRoomNumber = '';
                              syncBuildings; currentProfilData.issuerBuilding = selectedBuilding.name" option-label="name" option-value="floorList"  style="width: 300px" map-options/>
                            </q-popup-edit>
                          </q-btn>
                        </div>
                      </div>


                      <div style="margin-top: 10px; display: flex; justify-content: space-between;">
                        <div>
                          <span style="padding-left: 20px; font-weight: bold; cursor: pointer">Etage: </span>{{currentProfilData.issuerFloor}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round color="primary"
                              style="margin-left: 5px"
                              icon="edit">
                            <q-tooltip>
                              Etage bearbeiten
                            </q-tooltip>
                            <q-popup-edit title="Etage" v-model="currentProfilData.issuerFloor" auto-save v-slot="scope">
                              <q-select v-model="selectedFloor" @click="printing(selectedFloor)" :options="selectedBuilding['floorList']" @update:model-value="sortRoomList; selectedRoom = ''; currentProfilData.issuerRoomNumber = '';
                              currentProfilData.issuerFloor = selectedFloor.number"  option-label="number" style="width: 80px" map-options />
                            </q-popup-edit>
                          </q-btn>
                        </div>
                      </div>


                      <div style="margin-top: 10px; display: flex; justify-content: space-between;">
                        <div>
                          <span style="padding-left: 20px; font-weight: bold; cursor: pointer">Raumname: </span>{{currentProfilData.issuerRoomNumber}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round color="primary"
                              style="margin-left: 5px"
                              icon="edit">
                            <q-tooltip>
                              Raumname bearbeiten
                            </q-tooltip>
                            <q-popup-edit title="Raumname" v-model="currentProfilData.issuerRoomNumber" auto-save v-slot="scope">
                              <q-select v-model="selectedRoom" :options="selectedFloor['roomList']" @update:model-value="currentProfilData.issuerRoomNumber = selectedRoom.name"  option-label="name" style="width: 80px" map-options />
                            </q-popup-edit>
                          </q-btn>
                        </div>
                      </div>
                  </q-card-section>
                </q-card>
                <q-card-section style="">
                  <q-btn label="Speichern" @click="onSubmitProfileData(currentProfilData)" color="primary"/>
                  <q-btn style="margin-left: 40px;" label="Verwerfen" @click="onDiscardProfileData"  color="negative"/>
                </q-card-section>
              </q-card-section>
            </q-form>
          </q-card-section>
        </div>
          <!-- Rollen  -->
          <div class="col" style="padding-left: 2px;">
          <q-card-section>
            <div class="text-h5" style="font-weight: bolder">Rollen</div>
            <q-card-section style="font-size: 18px">
              <q-card style="width: auto">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div>
                      <span style="padding-left: 5px; font-weight: bold">Admin: </span>{{statusAdmin}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="statusAdmin !== 'angefragt' && statusAdmin !== 'freigeschaltet'"
                          @click="this.currentProfilData.roleAdmin = 'true ?';statusAdmin = 'angefragt'; sendRoleRequest('Admin')"
                          size="sm"
                          round color="primary"
                          style="margin-left: 5px"
                          icon="send">
                        <q-tooltip>
                          Admin Rolle Anfragen
                        </q-tooltip>
                        <q-popup-edit  title="Vorname" v-model="currentProfilData.firstname" auto-save v-slot="scope">
                          <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set"
                                   :rules="[val => isValidAlphabetic(val) || 'Bitte nur Buchstaben eingeben.']"
                          />
                        </q-popup-edit>
                      </q-btn>
                    </div>
                  </div>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div>
                      <span style="padding-left: 5px; font-weight: bold">Herausgeber: </span>{{statusIssuer}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="statusIssuer !== 'angefragt' && statusIssuer !== 'freigeschaltet'"
                          @click="this.currentProfilData.roleIssuer = 'true ?';statusIssuer = 'angefragt';sendRoleRequest('Issuer')"
                          size="sm"
                          round color="primary"
                          style="margin-left: 5px"
                          icon="send">
                        <q-tooltip>
                          Herausgeber Rolle Anfragen
                        </q-tooltip>
                        <q-popup-edit  title="Vorname" v-model="currentProfilData.firstname" auto-save v-slot="scope">
                          <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set"
                                   :rules="[val => isValidAlphabetic(val) || 'Bitte nur Buchstaben eingeben.']"
                          />
                        </q-popup-edit>
                      </q-btn>
                    </div>
                  </div>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div>
                      <span style="padding-left: 5px; font-weight: bold">Bearbeiter: </span>{{statusEditor}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="statusEditor !== 'angefragt' && statusEditor !== 'freigeschaltet'"
                          @click="this.currentProfilData.roleIssuer = 'true ?';statusEditor = 'angefragt';sendRoleRequest('Editor')"
                          size="sm"
                          round color="primary"
                          style="margin-left: 5px"
                          icon="send">
                        <q-tooltip>
                          Bearbeiter Rolle Anfragen
                        </q-tooltip>
                        <q-popup-edit  title="Vorname" v-model="currentProfilData.firstname" auto-save v-slot="scope">
                          <q-input type="text" v-model="scope.value" dense autofocus counter @keyup.enter="scope.set"
                                   :rules="[val => isValidAlphabetic(val) || 'Bitte nur Buchstaben eingeben.']"
                          />
                        </q-popup-edit>
                      </q-btn>
                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-card-section>
          </q-card-section>
        </div>
        <div class="col" style="padding-left: 2px">
          <q-card-section>
            <div class="text-h5" style="font-weight: bolder">Credentials</div>
            <!-- Liste von credentials -->
            <q-scroll-area style="height: 66vh; width: auto; padding-top: 8px">
              <q-list>
                <q-item :key="credential.name" @click=""  clickable v-for="credential in credentialStore.credentials">
                  <q-card class="full-width">
                    <q-card-section>
                      <div style="display: flex; justify-content: space-between;">
                        <div style="display: flex; align-items: center; font-weight: bold; font-size: 18px">
                          {{ credential.name }}
                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              round color="primary"
                              style="margin-left: 5px"
                              icon="send">
                            <q-tooltip>
                              Credential anfragen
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

<script>

import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import credentials from "@/main/vue/views/credentialPage/Credentials.vue";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {syncBuildings} from "./Floorplan.vue"
import axios from "axios";

export default {
  name: "Profile",
  computed: {
    credentials() {
      return credentials
    }
  },
  async beforeMount() {
    await this.syncBuildings();
    this.selectedBuilding = this.buildings.filter(x => x.name === this.currentProfilData.issuerBuilding)[0]
    this.selectedFloor = this.selectedBuilding["floorList"].filter(x => x.number ===  parseInt(this.currentProfilData.issuerFloor))[0]
    this.selectedRoom = this.currentProfilData.issuerRoomNumber;
  },
  methods: {
    isValidAlphabetic (val) {
      const alpha = (/^[A-Za-z]+$/);
      return alpha.test(val);
    },
    sendRoleRequest(roleName) {
      const config = { headers: {'Content-Type': 'application/json'} };
      this.oldProfilData["requestedRole"] = roleName
      axios.post("api/profile/requestRole", this.oldProfilData, config)

    },
    printing(building){
      console.log(building)
    },
    syncBuildings,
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
      let empty = false
      for (const attr in this.oldProfilData) {
        let name = ""
        switch(attr)
        {
          case 'firstname':
            name = "Vorname";
            break;
          case 'lastname':
            name = "Nachname";
            break;
          case 'issuerBuilding':
            name = "Gebäude";
            break;
          case 'issuerFloor':
            name = "Etage";
            break;
          case 'issuerRoomNumber':
            name = "Raumname";
            break;
          default:
        }
        if(this.currentProfilData[attr] === "") {
          empty = true
          this.$q.notify({
            position: "center",
            color: 'red',
            textColor: 'white',
            icon: "close",
            message: "Bitte lassen Sie das Feld '" + name + "' nicht leer."
          })
        }
        if ((attr === "firstname" && !this.isValidAlphabetic(this.currentProfilData[attr]))
            || (attr === 'lastname' && !this.isValidAlphabetic(this.currentProfilData[attr]))) {
          this.$q.notify({
            position: "center",
            color: 'red',
            textColor: 'white',
            icon: "close",
            message: "Bitte geben Sie für das Feld '" + name + "' nur Buchstaben ein."
          })
        }
        if (!empty) {
          this.oldProfilData[attr] = this.currentProfilData[attr]
        }
      }
      if (!empty) {
        this.userStore.updateUser(userData)
      }
    }
  },

  data() {
    return {
      leavingPopup: false,
      buildings: [],
      selectedBuilding: "",
      selectedFloor: "",
      selectedRoom: "",
    }

  },

  beforeRouteLeave (to, from, next) {
    let isNotEqual = false
    for (const attr in this.oldProfilData) {
      if (this.currentProfilData[attr] !== this.oldProfilData[attr] && attr !== "issuerCredentials"  && attr !== "authorities"
          && attr !== "requestedRole" && attr !== "roleAdmin" && attr !== "roleIssuer" && attr !== "roleEditor") {
        isNotEqual = true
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

    const userStore = useUserStore()
    const credentialStore = useCredentialStore();
    credentialStore.requestCredentials();

    const oldProfilData = JSON.parse(JSON.stringify(userStore.profildata));
    const currentProfilData = userStore.profildata


    const statusAdmin = ref(null)
    const statusIssuer = ref(null)
    const statusEditor = ref(null)

    console.log(userStore.profildata.roleAdmin)


    if(userStore.profildata.roleAdmin === "true") {
      statusAdmin.value = "freigeschaltet"
    } else if (userStore.profildata.roleAdmin === "true ?") {
      statusAdmin.value = "angefragt"
    } else {
      statusAdmin.value = "nicht freigeschaltet"
    }

    if(userStore.profildata.roleIssuer === "true") {
      statusAdmin.value = "freigeschaltet"
    } else if (userStore.profildata.roleIssuer === "true ?") {
      statusIssuer.value = "angefragt"
    } else {
      statusIssuer.value = "nicht freigeschaltet"
    }

    if(userStore.profildata.roleEditor === "true") {
      statusAdmin.value = "freigeschaltet"
    } else if (userStore.profildata.roleEditor === "true ?") {
      statusEditor.value = "angefragt"
    } else {
      statusEditor.value = "nicht freigeschaltet"
    }

    return  {currentProfilData, oldProfilData, userStore, statusAdmin, statusIssuer, statusEditor, credentialStore}


  }
};

</script>



<style scoped>


</style>