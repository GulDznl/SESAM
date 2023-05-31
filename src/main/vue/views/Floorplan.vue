<template>
    <q-dialog persistent square v-model="detailPopup" >
      <q-card>
          <q-toolbar class="bg-primary text-white">

              <q-toolbar-title style="text-align: center">
                  Raum: {{selectedRoom.name}}
              </q-toolbar-title>
          <q-btn flat round icon="close" v-close-popup @click="selectedDoors = null" ></q-btn>
          </q-toolbar>
          <q-card-section>
                  <q-item style="font-size: 22px;">Etage: {{selectedFloor["number"]}}</q-item>
                <q-card-section>
                  <q-card-section>
                      <q-form @submit="addDoorToRoom(selectedRoom,selectedDoors)">
                          <div class="row" style="margin-left: -16px">
                              <div>
                                  <q-select
                                          v-model="selectedDoors"
                                          :options="doors"
                                          option-label="doorName"
                                          map-options
                                          label="Tür"
                                          style="width: 200px"
                                          use-chips
                                          multiple
                                          lazy-rules
                                          :rules="[ val => val !== null || 'Die Tür darf nicht leer sein']"
                                  />
                              </div>
                              <div style="margin-top: 16px; margin-left: 10px" >
                                  <q-btn
                                          round color="primary"
                                          style="margin-left: 5px"
                                          type="submit"
                                          icon="add">
                                      <q-tooltip>
                                          Tür hinzufügen
                                      </q-tooltip>
                                  </q-btn>
                              </div>
                          </div>
                      </q-form>
                </q-card-section>
              </q-card-section>
              <q-scroll-area style="height: 30vh; width: auto">
                  <q-list v-if="selectedBuilding && selectedFloor">
                      <q-item :key="door" @click="openDoorDetails(door)" clickable v-for="door in selectedRoom['doorList']">
                          <q-card class="full-width">
                              <q-card-section>
                                  <div style="display: flex; justify-content: space-between;">
                                      <div style="display: flex; align-items: center;">

                                          {{"Tür: " + door["doorName"] }}

                                      </div>
                                      <div style="text-align: right; display: flex" v-on:click.stop>
                                          <q-btn
                                                  @click=""
                                                  round color="primary"
                                                  style="margin-left: 5px"
                                                  icon="edit">
                                              <q-tooltip>
                                                  Diese Tür bearbeiten
                                              </q-tooltip>
                                          </q-btn>
                                          <q-btn
                                                  @click="deleteDoorFromRoom(selectedRoom,door)"
                                                  round color="primary"
                                                  style="margin-left: 5px"
                                                  icon="delete">
                                              <q-tooltip>
                                                  Diese Tür entfernen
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

    <q-dialog persistent square v-model="showDoorDetails" >
        <q-card style="max-width: 60vh">
            <q-toolbar class="bg-primary text-white">
                <q-toolbar-title style="text-align: center">
                    Tür: {{selectedDoor["doorName"]}}
                </q-toolbar-title>
                <q-btn flat round icon="close" v-close-popup @click="detailPopup = true" ></q-btn>
            </q-toolbar>
            <q-card-section>
                <q-scroll-area style="height: 30vh; width: 50vh">
                    <q-item style="width: 50vh; font-size: 16px">{{this.selectedDoorConfig["data"]["description"]}}</q-item>
                    <q-list v-if="selectedBuilding && selectedFloor">
                          <q-item :key="credential" @click="" clickable v-for="credential in selectedDoor['credentialList']">
                            <q-card>
                              <q-expansion-item
                                      style="width: 46vh"
                                      icon="key"
                                      :label="credential['name']"
                                      :key="credential" @click="" clickable
                              >
                                      <div class="q-pa-md">
                                          <q-item>{{credential["description"]}}</q-item>
                                          <q-table
                                                  :columns="columns"
                                                  row-key="name"
                                          />
                                      </div>
                              </q-expansion-item>
                          </q-card>
                        </q-item>
                    </q-list>
                </q-scroll-area>
            </q-card-section>
        </q-card>
    </q-dialog>
  <div id="q-app">
    <div class="q-pa-sm">
      <div class="row" v-if="view === 'standard'">
        <div class="col-9" v-if="!roomview">
          <div> Gebäudeplan hier:</div>
          <div> An</div>
          <div> dieser</div>
          <div> Stelle</div>
          <div> steht</div>
          <div> später</div>
          <div> der</div>
          <div> Gebäudeplan</div>
        </div>
        <div class="col-9" v-else>
          <q-scroll-area style="height: 60vh; width: 50vw">
            <q-list v-if="selectedBuilding && selectedFloor">
              <q-item :key="room.name" @click="openRoomDetails(room)"  clickable v-for="room in selectedFloor['roomList']">
                <q-card class="full-width" >
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center;">

                        {{"Raum: " + room.name }}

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
                        </div>
                    </div>
                  </q-card-section>
                </q-card>
              </q-item>
            </q-list>
          </q-scroll-area>
        </div>
        <div class="col-3">
          <div class="row-1">
            <q-select v-model="selectedBuilding" :options=buildings @update:model-value="selectedFloor = ''"  @click="syncBuildings" label="Gebäude"  option-label="name" option-value="floorList"  style="width: 300px" map-options/>
            <q-select v-model="selectedFloor" :options="selectedBuilding['floorList']" label="Etage"  option-label="number" style="width: 80px" map-options />
          </div>
          <div class="row-1">
            <div class="row" v-if="roomview">
              Ansicht: Raumansicht
            </div>
            <div class="row" v-else>
              Ansicht: Gebäudeansicht
            </div>
            <q-toggle
                v-model="roomview"
            />
          </div>
          <div class="row-10">
            <!-- TODO: Buttons nur für eingeloggte Bearbeiter sichtbar machen -->
            <q-btn
                v-if="roomview"
                label="Tür hinzufügen"
                @click="enableDoorView"
            />
            <q-btn v-else label="Tür hinzufügen" />
            <!-- TODO: Buttons nur für eingeloggte Bearbeiter sichtbar machen -->
            <q-btn
                v-if="roomview"
                label="Raum hinzufügen"
                @click="enableRoomView"
            />
            <q-btn v-else label="Raum hinzufügen" />
          </div>
        </div>

      </div>

      <!-- Ansicht zum hinzufügen einer Tür in der Listenansicht -->
      <div class="col" v-else-if="view === 'door'">
        <q-input v-model="doorIdentifier" style="width: 25vw" label="Türbezeichner" />

        Erforderliche Credentials wählen:
        <q-scroll-area style="height: 60vh; width: 25vw">
          <q-list>
            <q-item v-for="credential in credentialStore.credentials">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div style="display: flex; align-items: center;">

                      {{ credential.name }}
                      {{ credential.id }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn
                          @click="addCredential(credential)"
                          :disabled="credentialLast"
                          round color="primary"
                          style="margin-left: 5px"
                          icon="add_circle">
                        <q-tooltip>
                          Der Tür dieses Credential hinzufügen
                        </q-tooltip>
                      </q-btn>

                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
        <div class="col">
          <q-btn
              @click="addAnd"
              :disabled="connectionLast"
              label="UND"
          />
          <q-btn
              @click="addOr"
              :disabled="connectionLast"
              label="ODER"
          />
          <q-btn
              @click="openParenthesis"
              :disabled="parenthesisOpen || closingParenthesisLast"
              label="("
          />
          <q-btn
              @click="closeParenthesis"
              :disabled="connectionLast || !parenthesisOpen"
              label=")"
          />
        </div>

        <q-input v-model="configuration" style="width: 25vw" hint="Die Türkonfiguration wird folgendermaßen aussehen" readonly autogrow/>

        <q-btn
            @click="saveDoor"
            :disabled="connectionLast || parenthesisOpen"
            label="Tür speichern"
        />
        <q-btn
            @click="cancelAddDoor"
            label="Abbrechen"
        />
      </div>
      <div class="col" v-else-if="view === 'doorCredential'">
        <!-- <q-select v-model="selectedCredentialAttribute" :options="this.selectedCredential.credentailAttributes.clientRepresentation"  @click="credentailAttributeSelected" label="Zu prüfendes Attribut" style="width: 800px" map-options /> -->
        <label>Bitte zu prüfendes Attribut auswählen</label>
        <div v-for="(attribute, index) in this.selectedCredential.credentialAttributes">
          <div v-if="attribute.dataType === 'LocalDate'">
            Festlegen, dass
            <label :for="attribute">{{attribute.clientRepresentation}}</label>
            <q-select v-model="selectedPredicate" :options="predicates" style="width: 80px" />
            <q-select v-model="dateType" :options=dateTypes @update:model-value="updateDateType(index)"/>
            <input v-if="dateType === 'Bestimmtes Datum'" v-model="inputData[index]" type="date" :disabled="isInputDisabled(index)"/>
            <input v-if="dateType === 'Aktueller Tag'" v-model="inputData[index]" type="text" readonly/>
          </div>
          <div v-else>
            Festlegen, dass
            <label :for="attribute">{{attribute.clientRepresentation}}</label>
            =
            <input :id="attribute.id" v-model="inputData[index]" type="text" :disabled="isInputDisabled(index)"/>
          </div>
        </div>
          <label>Bei keiner Auswahl wird nur geprüft, ob das Credential vorhanden ist</label>
        <div>
          <q-btn @click="addCredentialAttribute" label="Hinzufügen" />
        </div>
      </div>

      <!-- Ansicht zum hinzufügen eines neuen Raumes -->
      <div class="col" v-else-if="view === 'room'">
        Bitte Rauminformationen eingeben:
        <q-form
            @submit="onSubmitRoom"
            class="q-gutter-md"
        >
          <q-input
              filled
              v-model="roomName"
              label="Raumname"
              lazy-rules
              :rules="[ val => val && val.length > 0 || 'Der Raumname darf nicht leer sein']"
          />
          <q-select v-model="newRoomFloor"
                    :options="selectedBuilding['floorList']"
                    label="Etage"
                    option-label="number"
                    style="width: 80px"
                    map-options
                    :rules="[ val => val['number'] && val['number'] != null || 'Die Etage darf nicht leer sein']"
          />
          <div>
            <q-btn label="Raum speichern" type="submit" color="primary"/>
            <q-btn label="Raum verwerfen" @click="onDiscardRoom"/>
          </div>
        </q-form>
      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../stores/credentials";
import { useQuasar } from 'quasar'
import api from "@/main/vue/api";
import {ref} from "vue";
import credential from "@/main/vue/api/credential";

async function syncBuildings() {
    const buildings = []
    const buildingResponse = await api.floorplan.getBuildings()
    const buildingLength = await buildingResponse.data.length;
    for (let i = 0; i < buildingLength; i++) {
        //lädt das array vom HTTP response mit den Gebäuden und ihren Feldern in ein array
        buildings.push(buildingResponse.data[i])
    }
    this.buildings = buildings
}

export default {
  name: "Floorplan",
  async beforeMount(){
      await this.syncBuildings();
  },
  async mounted() {
    //const response = await fetch('/api/doors');
    //this.doors = await response.json();
      const response = await api.floorplan.getDoorList()
      this.doors = response["data"].filter(x => x.used === false)

  },
  setup() {
    const $q = useQuasar();
    const credentialStore = useCredentialStore()
    credentialStore.requestCredentials()

    return {credentialStore}
  },
  data () {
    return {
      doors: [],
      rooms: [],
      buildings: [],
      selectedBuilding: [],
      selectedFloor: "",
      selectedRoom: "",
      selectedDoors: [],
      selectedCredential: "",
      selectedCredentialAttribute: "",
      selectedPredicate: ">=",
      inputData: [],
      dateType: "Bestimmtes Datum",
      dateTypes: ["Bestimmtes Datum", "Aktueller Tag"],
      predicates: ['>', '>=', '<', '<='],
      newRoomFloor: "",
      roomview: false,
      view: 'standard',
      configuration: '',
      connectionLast: true,
      credentialLast: false,
      parenthesisOpen: false,
      closingParenthesisLast: false,
      doorIdentifier: '',
      roomName: '',
      floorNumber: '',
      detailPopup: false,
      addDoorPopup: false,
      showDoorDetails: false,
      selectedDoor: "",
      selectedDoorConfig:  [],
      label: "change Me",
        columns: [ // array of Objects
                   // column Object definition
            { name: 'issuer',label: 'Herausgeber', field: 'issuer', sortable: true },
            { name: 'building', label: 'Gebäude', field: 'building', sortable: true },
            { name: 'floor', label: 'Etage', field: 'floor', sortable: true },
            { name: 'room', label: 'Raum', field: 'room', sortable: true },
        ]
    }
  },
  computed: {
    isInputDisabled() {
      return (index) => {
        for (let i = 0; i < this.inputData.length; i++) {
          if (i !== index && this.inputData[i]) {
            return true;
          }
        }
        return false;
      };
    }
  },
  methods: {
    enableStandardView() {
      this.view = 'standard';
    },
    enableDoorView() {
      this.view = 'door';
    },
    enableRoomView() {
        if(this.selectedBuilding.length !== 0) {
            this.view = 'room';
        }
        else {
            alert("Wählen Sie erst ein Gebäude aus")
        }
    },
    addCredential(cred) {
      this.selectedCredential = cred;
      this.view = "doorCredential";
    },
    addCredentialAttribute() {
      let withAttribute = false;
      let index;
      let added;
      for (let i = 0; i < this.inputData.length; i++) {
        if (this.inputData[i]) {
          withAttribute = true;
          index = i;
        }
      }
      if (withAttribute) {
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate') {
          added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + this.selectedPredicate + this.inputData[index];
        } else {
          added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + "=" + this.inputData[index];
        }
      } else {
        added = this.selectedCredential.name
      }
      alert("Hinzufügen von " + added);
      this.configuration = this.configuration + ' ' + added;
      this.selectedCredential = "";
      this.inputData = [];
      this.toggleLastStatus();
      this.view = "door";
    },
    updateDateType(index) {
      if (this.dateType === 'Aktueller Tag') {
        this.inputData = [];
        this.inputData[index] = 'Aktueller Tag';
      } else if (this.dateType === 'Bestimmtes Datum') {
        this.inputData = [];
      }
    },
    credentialAttributeSelected() {

    },
    addAnd() {
      this.configuration = this.configuration + ' UND';
      this.toggleLastStatus();
    },
    addOr() {
      this.configuration = this.configuration + ' ODER';
      this.toggleLastStatus();
    },
    openParenthesis() {
      this.configuration = this.configuration + ' (';
      this.parenthesisOpen = true;
    },
    closeParenthesis() {
      this.configuration = this.configuration + ' )';
      this.parenthesisOpen = false;
      this.closingParenthesisLast = true;
    },
    toggleLastStatus() {
      this.connectionLast = !this.connectionLast;
      this.credentialLast = !this.credentialLast;
      this.closingParenthesisLast = false;
    },
    resetAddDoor() {
      this.configuration='';
      this.connectionLast=true;
      this.credentialLast=false;
      this.doorIdentifier='';
    },
    cancelAddDoor() {
      this.resetAddDoor();
      this.enableStandardView();
    },
    async saveDoor() {
      //Demo config
      const demoConfig =
          {
        "description" : "please present a non-expired t-member or u-member credential for this demo room T.10x",
        "requestedPredicates" : {
          "expiration_date": {
            "name": "expiration_date",
            "predicateType": ">",
            "predicateValue": "$TODAY-YYYYMMDD",
            "restrictions": [
              { "credentialDefinitionId": "$T-MEMBER"},
              { "credentialDefinitionId": "$U-MEMBER"}
            ]
          }
        }
      };

      //Demo config2
      const demoConfig2 =
          {
            "description" : "please present a non-expired t-training credential for this demo room T.10x",
            "requestedPredicates" : {
              "expiration_date": {
                "name": "expiration_date",
                "predicateType": ">",
                "predicateValue": "$TODAY-YYYYMMDD",
                "restrictions": [
                  { "credentialDefinitionId": "$T-TRAINING"}
                ]
              }
            }
          };

      //Demo config3
      const demoConfig3 =
          {
            "description" : "please present a non-expired t-training credential and a t-member credential for this demo room T.10x",
            "requestedAttributes" : {
              "t-member": {
                "name": "t-member",
                "restrictions": [
                  {"credentialDefinitionId": "$T-MEMBER"}
                ]
              }
            },
            "requestedPredicates" : {
              "expiration_date": {
                "name": "expiration_date",
                "predicateType": ">",
                "predicateValue": "$TODAY-YYYYMMDD",
                "restrictions": [
                  { "credentialDefinitionId": "$T-TRAINING"}
                ]
              }
            }
          };


      const demoDoor = {
        "doorName": this.doorIdentifier,
        "config": JSON.stringify(demoConfig3),
          "credentialList": []
      }

      const response = await fetch('/api/addDoor', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(demoDoor)
      });
      this.resetAddDoor();
      this.enableStandardView();
      await this.syncDoors()
    },
    async syncDoors() {
      //const response = await fetch('/api/doors');
      //this.doors = await response.json();
        const response = await api.floorplan.getDoorList()
        this.doors = respone["data"]

    },
    syncBuildings,
    async onSubmitRoom() {
      this.enableStandardView();
      const room = {
        "roomName": this.roomName,
        "floor": this.newRoomFloor["number"],
        "doorList": []
      }
      try {
      await api.floorplan.addRoom(room);
      // Das feld im floorplan heißt anders als das Feld im Raum
      room["name"] = room["roomName"].toUpperCase()
      delete room["floor"]
      delete room["roomName"]
      await this.syncBuildings();
      this.selectedFloor["roomList"].push(room);
      alert("Raum gespeichert mit Raumnummer " + this.roomName + " und Etage " + this.newRoomFloor["number"]);
      this.roomName = '';
      this.floorNumber = '';
      } catch {
          alert("Raum " + this.roomName + " existiert bereits.");
      }
    },
    onDiscardRoom() {
      this.enableStandardView();
      alert("Raum verworfen!");
      this.roomName = '';
      this.floorNumber = '';
    },
    openRoomDetails(details) {
        this.detailPopup = true
        this.selectedRoom = details
    },
    async addDoorToRoom(room, doors) {
        // Das Feld für die Raumnummer muss geändert werden damit Http request geht
        const arrayLength = doors.length;
        for (let i = 0; i < arrayLength; i++) {
            const door = {
                "credentialList": doors[i]["credentialList"],
                "doorName": doors[i]["doorName"]
            }
            room["doorList"].push(door)
        }
        room["roomName"] = room["name"]
        delete room["name"]
        await api.floorplan.addDoorToRoom(room)
        room["name"] = room["roomName"]
        delete room["roomName"]
        this.selectedDoors = null
        const response = await api.floorplan.getDoorList()
        this.doors = response["data"].filter(x => x.used === false)
    },
    allAvailableDoors(building) {
        console.log(building)
    },
    async openDoorDetails(door) {
        this.selectedDoor = door
        //lädt das array vom HTTP response mit den Gebäuden und ihren Feldern in ein array
        this.selectedDoorConfig = await api.floorplan.getDoorConfig(this.selectedDoor["doorName"])
        this.detailPopup = false;
        this.showDoorDetails = true;
    },
      async deleteDoorFromRoom(room, door) {
          this.selectedRoom["doorList"] = room["doorList"].filter(x => x.doorName !== door["doorName"])
          room["roomName"] = room["name"]
          room["deletedDoor"] = door
          delete room["name"]
          await api.floorplan.deleteDoorFromRoom(room)
          room["name"] = room["roomName"]
          delete room["roomName"]
          const response = await api.floorplan.getDoorList()
          this.doors = response["data"].filter(x => x.used === false)
      },
  },
}

</script>

<style scoped>

</style>