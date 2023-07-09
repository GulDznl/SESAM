<template>


  <div class="q-pa-md example-row-equal-width fixed-center"  style="overflow: scroll; border-radius: 5px; width: 100%; height: 100%; padding: 20px;">

    <!-- Verlassen Popup -->
    <q-dialog persistent square v-model="leavingPopup" >
      <q-card>
        <q-toolbar class="bg-primary text-white">
          <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 28px">
            Änderungen verwerfen
          </q-toolbar-title>
        </q-toolbar>
        <q-card-section style="font-weight: normal; font-size: 22px">
          Wollen Sie die Änderungen verwerfen?
        </q-card-section>
        <div style="margin-bottom:  20px; margin-left: 20px">
          <q-btn
              size="16px"
              label="Verwerfen"
              v-close-popup
              @click="onDiscardProfileData"
              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
          <q-btn
              size="16px"
              style="margin-left: 10px"
              label="Abbrechen"
              v-close-popup
              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
        </div>
      </q-card>
    </q-dialog>


    <!-- Credemtial hinzufügen Popup -->
    <q-dialog persistent square v-model="addCredentialPopup" >
      <q-card>
        <q-toolbar class="bg-primary text-white">
          <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
            Credentials anfragen
          </q-toolbar-title>
          <q-btn flat round icon="close" v-close-popup @click="searchCredentials = ''" ></q-btn>
        </q-toolbar>
        <q-card-section style="font-weight: bold; font-size: 22px">
          <q-input v-model="searchCredentials" filled dense type="search" label="Suche" @update:model-value="availableCredentialsSearchResult = search(searchCredentials, availableCredentialsSearchResult ,availableCredentialsList)['newList']">
            <template v-slot:append>
              <q-icon name="search" />
            </template>
          </q-input>
          <q-scroll-area style="height: 40vh; width: 40vh; padding-top: 8px">
            <q-list>
              <q-item :key="credential.name" @click=""  clickable v-for="credential in availableCredentialsSearchResult">
                <q-card class="full-width">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center; font-weight: bold; font-size: 18px">
                        {{ credential.name }}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click="updateRequestedCredentials(credential);"
                            :key="credential.id"
                            :disabled="credential.disabled"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
      </q-card>
    </q-dialog>


    <q-card class="fixed-center" style="margin-top: 60px; width: 96%;">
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
                <q-card style="width: auto;">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Vorname: </span> {{currentProfilData.firstname}}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                <q-card style="width: auto;">
                  <q-card-section>

                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Nachname: </span>{{currentProfilData.lastname}}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                <q-card style="width: auto;">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Geburtstag: </span>{{currentProfilData.birthday}}
                  </q-card-section>
                </q-card>
                <q-card style="width: auto;">
                  <q-card-section>
                    <span style="padding-left: 5px; font-weight: bold">Email-Adresse: </span>{{currentProfilData.email}}
                  </q-card-section>
                </q-card>
                <q-card style="width: auto;">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <span style="padding-left: 5px; font-weight: bold">Telefonnummer: </span>{{currentProfilData.phoneNumber}}
                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            @click=""
                            size="sm"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                          <span style="padding-left: 20px; font-weight: bold;">Gebäude: </span>{{currentProfilData.issuerBuilding}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round
                              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                          <span style="padding-left: 20px; font-weight: bold;">Etage: </span>{{currentProfilData.issuerFloor}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round
                              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                              style="margin-left: 5px"
                              icon="edit">
                            <q-tooltip>
                              Etage bearbeiten
                            </q-tooltip>
                            <q-popup-edit title="Etage" v-model="currentProfilData.issuerFloor" auto-save v-slot="scope">
                              <q-select v-model="selectedFloor" :options="selectedBuilding['floorList']" @update:model-value="sortRoomList; selectedRoom = ''; currentProfilData.issuerRoomNumber = '';
                              currentProfilData.issuerFloor = selectedFloor.number"  option-label="number" style="width: 80px" map-options />
                            </q-popup-edit>
                          </q-btn>
                        </div>
                      </div>


                      <div style="margin-top: 10px; display: flex; justify-content: space-between;">
                        <div>
                          <span style="padding-left: 20px; font-weight: bold;">Raumname: </span>{{currentProfilData.issuerRoomNumber}}

                        </div>
                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              @click=""
                              size="sm"
                              round
                              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                  <q-btn
                      label="Speichern"
                      @click="onSubmitProfileData(currentProfilData)"
                      :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"/>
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
                      <span style="padding-left: 5px; font-weight: bold">Admin: </span>{{userStore.profildata.roleAdmin}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="userStore.profildata.roleAdmin !== 'Angefragt' && userStore.profildata.roleAdmin !== 'Ja'"
                          @click="this.currentProfilData.roleAdmin = 'Angefragt';sendRoleRequest('Admin')"
                          size="sm"
                          round
                          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                          style="margin-left: 5px"
                          icon="send">
                        <q-tooltip>
                          Admin Rolle Anfragen
                        </q-tooltip>
                      </q-btn>
                    </div>
                  </div>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div>
                      <span style="padding-left: 5px; font-weight: bold">Herausgeber: </span>{{userStore.profildata.roleIssuer}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="userStore.profildata.roleIssuer !== 'Angefragt' && userStore.profildata.roleIssuer !== 'Ja'"
                          @click="this.currentProfilData.roleIssuer = 'Angefragt';sendRoleRequest('Issuer')"
                          size="sm"
                          round
                          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
                      <span style="padding-left: 5px; font-weight: bold">Bearbeiter: </span>{{userStore.profildata.roleEditor}}
                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="userStore.profildata.roleEditor !== 'Angefragt' && userStore.profildata.roleEditor !== 'Ja'"
                          @click="this.currentProfilData.roleEditor = 'Angefragt';sendRoleRequest('Editor')"
                          size="sm"
                          round
                          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
            <q-card-section style="margin-bottom: -25px">

            <q-input v-model="searchMyCredentials" filled dense type="search" label="Suche" @update:model-value="userCredentialsSearchResult = search(searchMyCredentials, userCredentialsSearchResult ,userCredentials)['newList']">
              <template v-slot:append>
                <q-icon name="search" />
              </template>
            </q-input>
              <div>
                <q-checkbox v-model="requestedTickBox" @click="unlockedTickBox = false; filterUserCredentials('requested')" label="Angefragt" />
                <q-checkbox v-model="unlockedTickBox" @click="requestedTickBox = false; filterUserCredentials('unlocked')" label="Freigeschaltet" />
              </div>
            </q-card-section>
            <!-- Liste von credentials -->
            <q-scroll-area style="height: 40vh; width: auto; padding-top: 8px">
              <q-list>
                <q-item :key="credential.name" @click=""  v-for="credential in sortCredentialList(userCredentialsSearchResult)">
                  <q-card class="full-width">
                    <q-card-section>
                      <div style="display: flex; justify-content: space-between;">
                        <div style="display: flex; align-items: center; font-weight: bold; font-size: 18px">
                          {{ credential.name }}
                          <div v-if="oldProfilData.issuerCredentials.filter(x => x.id === credential.id)[0]" style="display: flex; font-weight: normal; align-items: center; font-size: 18px">
                            : Freigeschaltet
                          </div>
                          <div v-else-if="oldProfilData.requestedCredentials.filter(x => x.id === credential.id)[0]" style="display: flex; font-weight: normal; align-items: center; font-size: 18px">
                            : Angefragt
                          </div>
                        </div>

                        <div style="text-align: right; display: flex" v-on:click.stop>
                          <q-btn
                              v-if="!oldProfilData.requestedCredentials.filter(x => x.id === credential.id)[0] && !oldProfilData.issuerCredentials.filter(x => x.id === credential.id)[0]"
                              @click="updateRequestedCredentials(credential)"
                              round
                              :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
          <div style="text-align: center">
            <q-btn
                @click="addCredentialPopup = true"
                label="Credentials anfragen"
                :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                style="">
              <q-tooltip>
                Credential anfragen
              </q-tooltip>
            </q-btn>
          </div>
        </div>
      </div>
    </q-card>
  </div>
</template>

<script>

import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import credentials from "@/main/vue/views/credentialPage/Credentials.vue";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {syncBuildings} from "./Floorplan.vue"
import axios from "axios";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";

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
    this.availableCredentialsList = this.availableCredentials();
    this.userCredentials = this.oldProfilData.requestedCredentials.concat(this.oldProfilData.issuerCredentials)
    this.availableCredentialsSearchResult = this.availableCredentialsList
    this.userCredentialsSearchResult = this.userCredentials
  },
  methods: {
    // Überprüft ob der String nur aus Buchstaben besteht
    isValidAlphabetic (val) {
      const alpha = (/^[A-Za-z]+$/);
      return alpha.test(val);
    },
    sortCredentialList(cList) {
      //sortiert die List der Räume
        const listLength = cList.length
        for (let i = 0; i < listLength; i++) {
          cList = cList.sort((a, b) => (a.name > b.name) ? 1 : ((b.name > a.name) ? -1 : 0))
        }
      return cList
    },
    filterUserCredentials(filter) {
    if(this.requestedTickBox === false && this.unlockedTickBox === false) {
        this.userCredentials = this.oldProfilData.requestedCredentials.concat(this.oldProfilData.issuerCredentials)
        this.userCredentialsSearchResult = this.userCredentials
      }
      else if(filter === "requested") {
        this.userCredentials = this.oldProfilData.requestedCredentials
        this.userCredentialsSearchResult = this.userCredentials
      } else if(filter === "unlocked") {
        this.userCredentials = this.oldProfilData.issuerCredentials
        this.userCredentialsSearchResult = this.userCredentials
      }
    },
    // Sendet eine Rollenanfrage an den Server
    sendRoleRequest(roleName) {
      const config = { headers: {'Content-Type': 'application/json'} };
      this.oldProfilData["requestedRole"] = roleName
      axios.post("api/profile/requestRole", this.oldProfilData, config)

    },
    printing(building){
      console.log(building)
    },
    search(letters, searchResult ,list) {
      let result;
      if (letters !== "") {
        let newList = []
        const listLength = list.length
        for (let i = 0; i < listLength; i++) {
          if (list[i].name.toLowerCase().includes(letters.toLowerCase())) {
            newList.push(list[i])
          }
        }
        newList = this.sortCredentialList(newList)
        result = {"newList": newList, "oldList": list}
        return result = {"newList": newList, "oldList": list}
      } else {
        return result = {"newList": list, "oldList": list}
      }
    },
    availableCredentials() {
      let list
      list = this.credentialStore.credentials.filter(ar => !this.oldProfilData.issuerCredentials.find(rm => (rm.id === ar.id) ))
      list = list.filter(ar => !this.oldProfilData.requestedCredentials.find(rm => (rm.id === ar.id) ))
      list = this.sortCredentialList(list)
      return list
    },
    credentialRequestButton( btn ) {
      btn.disabled = true;
    },
    syncBuildings,
    // Verwirft die Veränderungen im Profil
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
    // Speichert die Änderungen im Profil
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
        this.userStore.updateProfile(userData)
      }
    },
    async updateRequestedCredentials(credential) {
      console.log(this.userCredentials);
      console.log(this.userCredentialsSearchResult);
      this.availableCredentialsSearchResult = this.availableCredentialsSearchResult.filter(x => x.id !== credential.id);
      this.availableCredentialsList = this.availableCredentialsList.filter(x => x.id !== credential.id);
      this.userCredentials.push(credential)
      this.currentProfilData.requestedCredentials.push(credential)
      const config = {headers: {'Content-Type': 'application/json'}};
      this.oldProfilData["requestedCredentials"].push(credential)
      await axios.post("api/profile/requestCredential", this.oldProfilData, config)

    }
  },

  data() {
    return {
      leavingPopup: false,
      buildings: [],
      selectedBuilding: "",
      selectedFloor: "",
      selectedRoom: "",
      addCredentialPopup: false,
      searchMyCredentials: "",
      searchCredentials: "",
      availableCredentialsList: [],
      availableCredentialsSearchResult: [],
      userCredentials: [],
      userCredentialsSearchResult: [],
      requestedTickBox: false,
      unlockedTickBox: false,
    }

  },
  // Fängt bevor der User die Seite verlässt ab, ob der User Veränderungen speichern möchte.
  beforeRouteLeave (to, from, next) {
    let isNotEqual = false
    let attrList = ["username", "firstname", "lastname", "phoneNumber", "issuerBuilding", "issuerFloor", "issuerRoomNumber"]
    for (const attr in this.oldProfilData) {
      //if (this.currentProfilData[attr] !== this.oldProfilData[attr] && attr !== "issuerCredentials"  && attr !== "authorities"
      //    && attr !== "requestedRole" && attr !== "roleAdmin" && attr !== "roleIssuer" && attr !== "roleEditor" && attr !== "requestedCredentials"
      //    && attr !== "issuerCredentials" && attr !== "toDos") {
      //  isNotEqual = true
      //  console.log(attr)
      //}
      if (this.currentProfilData[attr] !== this.oldProfilData[attr] && attrList.includes(attr)) {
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
    const userStore = useUserStore()
    const credentialStore = useCredentialStore();
    credentialStore.requestCredentials();

    const oldProfilData = JSON.parse(JSON.stringify(userStore.profildata));
    const currentProfilData = userStore.profildata

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })


    return  {currentProfilData, oldProfilData, userStore, credentialStore, designStore, fontColor, foregroundColor}


  }
};

</script>



<style scoped>


</style>