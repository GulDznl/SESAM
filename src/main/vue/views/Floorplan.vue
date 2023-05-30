<template>
    <q-dialog persistent square v-model="detailPopup" >
      <q-card>
          <q-toolbar class="bg-primary text-white">

              <q-toolbar-title style="text-align: center">
                  Raum: {{selectedRoom.number}}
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
                                          label="Tür"
                                          style="width: 200px"
                                          use-chips
                                          multiple
                                          :rules="[ val => val !== '' || 'Die Tür darf nicht leer sein']"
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
              <q-scroll-area style="height: 30vh; width: 30vh">
                  <q-list v-if="selectedBuilding && selectedFloor">
                      <q-item :key="door" @click="openDoorDetails(door)" clickable v-for="door in selectedRoom['doorList']">
                          <q-card class="full-width">
                              <q-card-section>
                                  <div style="display: flex; justify-content: space-between;">
                                      <div style="display: flex; align-items: center;">

                                          {{"Tür: " + door }}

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
        <q-card>
            <q-toolbar class="bg-primary text-white">
                <q-toolbar-title style="text-align: center">
                    Tür: {{selectedDoor}}
                </q-toolbar-title>
                <q-btn flat round icon="close" v-close-popup @click="detailPopup = true" ></q-btn>
            </q-toolbar>
            <q-card-section>
                <q-scroll-area style="height: 30vh; width: 30vh">
                    <q-item style="font-size: 16px">{{this.selectedDoorConfig["data"]["description"]}}</q-item>
                    <q-list v-if="selectedBuilding && selectedFloor">
                          <q-item :key="door" @click="" clickable v-for="door in selectedDoorConfig['data']['requestedPredicates']['expiration_date']['restrictions']">
                            <q-card class="full-width">
                              <q-expansion-item
                                      icon="key"
                                      :label="door['credentialDefinitionId'].substring(1)"
                                      :key="door" @click="" clickable
                              >
                                      <div class="q-pa-md">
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
              <q-item :key="room.number" @click="openRoomDetails(room)"  clickable v-for="room in selectedFloor['roomList']">
                <q-card class="full-width" >
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center;">

                        {{"Raum: " + room.number }}

                      </div>
                      <div style="text-align: right; display: flex">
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
        <q-input v-if="!addPredicates" v-model="doorIdentifier" style="width: 25vw" label="Türbezeichner" />
        <div v-if="addPredicates">
          Erforderliche Credential Prädikate wählen:
        </div>
        <div v-else>
          Erforderliche Credential Attribute wählen:
        </div>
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

        <q-btn v-if="addPredicates"
            @click="saveDoor"
            :disabled="(connectionLast && !emptyPredicates) || parenthesisOpen || (emptyAttributes && emptyPredicates)"
            label="Tür speichern"
        />
        <q-btn v-else
               @click="switchToPredicates"
               :disabled="(connectionLast && !emptyAttributes) || parenthesisOpen"
               label="Weiter"
        />
        <q-btn
            @click="cancelAddDoor"
            label="Abbrechen"
        />
      </div>
      <div class="col" v-else-if="view === 'doorCredential'">
        <!-- <q-select v-model="selectedCredentialAttribute" :options="this.selectedCredential.credentailAttributes.clientRepresentation"  @click="credentailAttributeSelected" label="Zu prüfendes Attribut" style="width: 800px" map-options /> -->
        <label v-if="!addPredicates">Bitte zu prüfendes Attribut auswählen</label>
        <label v-else>Bitte zu prüfendes Prädikat auswählen</label>
        <div v-for="(attribute, index) in this.selectedCredential.credentialAttributes">
          <div v-if="attribute.dataType === 'LocalDate' && this.addPredicates">
            Festlegen, dass
            <label :for="attribute">{{attribute.clientRepresentation}}</label>
            <q-select v-model="selectedPredicate" :options="predicates" style="width: 80px" />
            <q-select v-model="dateType" :options=dateTypes @update:model-value="updateDateType(index)"/>
            <input v-if="dateType === 'Bestimmtes Datum'" v-model="inputData[index]" type="date" :disabled="isInputDisabled(index)"/>
            <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" type="text" readonly/>
          </div>
          <div v-else-if="attribute.dataType != 'LocalDate' && !this.addPredicates">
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
              v-model="roomNumber"
              type="number"
              label="Raumnummer"
              lazy-rules
              :rules="[ val => val && val.length > 0 || 'Die Raumnummer darf nicht leer sein']"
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
    const response = await fetch('/api/doors');
    this.doors = await response.json();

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
      dateTypes: ["Bestimmtes Datum", "Aktueller_Tag"],
      predicates: ['>', '>=', '<', '<='],
      newRoomFloor: "",
      roomview: false,
      view: 'standard',
      addPredicates: false,
      configuration: '',
      hiddenConfiguration: '',
      connectionLast: true,
      credentialLast: false,
      parenthesisOpen: false,
      closingParenthesisLast: false,
      emptyAttributes: true,
      emptyPredicates: true,
      doorIdentifier: '',
      roomNumber: '',
      floorNumber: '',
      detailPopup: false,
      addDoorPopup: false,
      showDoorDetails: false,
      selectedDoor: "",
      selectedDoorConfig:  [],
      label: "change Me",
        columns: [ // array of Objects
                   // column Object definition
            { name: 'issuer', label: 'Herausgeber', field: 'issuer', sortable: true },
            { name: 'floor', label: 'Etage', field: 'floor', sortable: true },
            { name: 'room', label: 'Raum', field: 'room' },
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
    switchToPredicates() {
      this.addPredicates = true;
      this.configuration = "Attribute: (" + this.configuration + ") UND Prädikate:";
      this.hiddenConfiguration = "Attribute: (" + this.hiddenConfiguration + ") UND Prädikate:";
      this.connectionLast = true;
      this.credentialLast = false;
      this.parenthesisOpen = false;
      this.closingParenthesisLast = false;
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
      if (this.addPredicates) {
        this.emptyPredicates = false;
      } else {
        this.emptyAttributes = false;
      }
      let withAttribute = false;
      let index;
      let added;
      let hiddenAdded;
      for (let i = 0; i < this.inputData.length; i++) {
        if (this.inputData[i]) {
          withAttribute = true;
          index = i;
        }
      }
      if (withAttribute) {
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate') {
          added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + this.selectedPredicate + this.inputData[index];
          hiddenAdded = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
        } else {
          added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + "=" + this.inputData[index];
          hiddenAdded = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].name + "=" + this.inputData[index];
        }
      } else {
        added = this.selectedCredential.name;
        hiddenAdded = this.selectedCredential.name;
      }
      this.configuration = this.configuration + ' ' + added;
      this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded;
      this.selectedCredential = "";
      this.inputData = [];
      this.toggleLastStatus();
      this.view = "door";
    },
    updateDateType(index) {
      if (this.dateType === 'Aktueller_Tag') {
        this.inputData = [];
        this.inputData[index] = 'Aktueller_Tag';
      } else if (this.dateType === 'Bestimmtes Datum') {
        this.inputData = [];
      }
    },
    credentialAttributeSelected() {

    },
    addAnd() {
      this.configuration = this.configuration + ' UND';
      this.hiddenConfiguration = this.hiddenConfiguration + ' UND';
      this.toggleLastStatus();
    },
    addOr() {
      this.configuration = this.configuration + ' ODER';
      this.hiddenConfiguration = this.hiddenConfiguration + ' ODER';
      this.toggleLastStatus();
    },
    openParenthesis() {
      this.configuration = this.configuration + ' (';
      this.hiddenConfiguration = this.hiddenConfiguration + ' (';
      this.parenthesisOpen = true;
    },
    closeParenthesis() {
      this.configuration = this.configuration + ' )';
      this.hiddenConfiguration = this.hiddenConfiguration + ' )';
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
      this.hiddenConfiguration='';
      this.connectionLast=true;
      this.credentialLast=false;
      this.doorIdentifier='';
      this.addPredicates=false;
      this.emptyPredicates=true;
      this.emptyAttributes=true;
    },
    cancelAddDoor() {
      this.resetAddDoor();
      this.enableStandardView();
    },
    async saveDoor() {
      //Demo config funktioniert (ist Beispiel von T.100)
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

      //Demo config3 funktioniert nicht, Attribut t-member existiert nicht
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

      //Funktioniert nicht, config wird zwar in der Tür gespeichert, aber proof request lädt ewig
      const demoConfig4 =
          {
            "description": "please provide the following credentials:  T-MEMBER.Vorname=Anna",
            "requestedAttributes": {
              "attribute": {
                "name": "first_name",
                "restrictions": [
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Anna",
                    }
                  }
                ]
              }
            }
          };

      //Funktioniert, aber fragt den Vornamen mit ab
      const demoConfig5 =
          {
            "description": "please provide the following credentials:  T-MEMBER",
            "requestedAttributes": {
              "attribute": {
                "name": "first_name",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-MEMBER"
                  }

                ]
              }
            }
          };

      //Funktioniert nicht, Attribut credentialDefinitionId existiert nicht
      const demoConfig6 =
          {
            "description": "please provide the following credentials:  T-MEMBER",
            "requestedAttributes": {
              "attribute": {
                "name": "credentialDefinitionId",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-MEMBER"
                  }

                ]
              }
            }
          };

      //Funktioniert nicht, Fehlersuche mit stückweisem Erweitern
      const demoConfig7 =
          {
            "description": "please provide the following credentials:  ( T-TRAINING ODER T-MEMBER ) UND ( T-TRAINING.Vorname=Max ODER T-MEMBER.Vorname=Anna )",
            "requestedAttributes": {
              "attribute0": {
                "name": "first_name",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-TRAINING",
                  },
                  {
                    "credentialDefinitionId": "$T-MEMBER "
                  },
                ]
              },
              "attribute1": {
                "name": "first_name",
                "restrictions": [
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Max",
                    },
                  },
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Anna ",
                    }
                  },
                ]
              }
            }
          };

      //Kann zwar hinzugefügt werden, aber laden des Proof Request endet nicht
      const demoConfig8 =
          {
            "description": "please provide the following credentials:  ( T-TRAINING ODER T-MEMBER ) UND ( T-TRAINING.Vorname=Max ODER T-MEMBER.Vorname=Anna )",
            "requestedAttributes": {
              "attribute0": {
                "name": "first_name",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-TRAINING",
                  },
                  {
                    "credentialDefinitionId": "$T-MEMBER "
                  },
                ]
              },
              "attribute1": {
                "name": "first_name",
                "restrictions": [
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Max",
                    },
                  },
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Anna ",
                    }
                  },
                ]
              }
            }
          };

      //Funktioniert (aber fragt den Vornamen mit ab)
      const demoConfig9 =
          {
            "description": "please provide the following credentials:  ( T-TRAINING ODER T-MEMBER ) UND ( T-TRAINING.Vorname=Max ODER T-MEMBER.Vorname=Anna )",
            "requestedAttributes": {
              "attribute0": {
                "name": "first_name",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-TRAINING",
                  },
                  {
                    "credentialDefinitionId": "$T-MEMBER"
                  },
                ]
              }
            }
          };

      //Funktioniert nicht (Proof Request lädt endlos)
      const demoConfig10 =
          {
            "description": "please provide the following credentials:  ( T-TRAINING ODER T-MEMBER ) UND ( T-TRAINING.Vorname=Max ODER T-MEMBER.Vorname=Anna )",
            "requestedAttributes": {
              "attribute1": {
                "name": "first_name",
                "restrictions": [
                  {
                    "credentialDefinitionId": "$T-MEMBER",
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Anna ",
                    }
                  },
                ]
              }
            }
          }

      const demoConfig11 =
          {
            "description": "please provide the following credentials:  ( T-TRAINING ODER T-MEMBER ) UND ( T-TRAINING.Vorname=Max ODER T-MEMBER.Vorname=Anna )",
            "requestedAttributes": {
              "attribute1": {
                "name": "first_name",
                "restrictions": [
                  {
                    "attributeValue": {
                      "name": "first_name",
                      "value": "Anna ",
                    }
                  }
                ]
              }
            }
          }


      const demoDoor = {
        "doorName": "T.103",
        "config": JSON.stringify(demoConfig11)
      }

      const demoDoor2 = {
        "doorName": this.doorIdentifier,
        "config": this.configuration + '|' + this.hiddenConfiguration
      }

      const response = await fetch('/api/addDoor', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(demoDoor2)
      });
      this.resetAddDoor();
      this.enableStandardView();
      await this.syncDoors()
    },
    async syncDoors() {
      const response = await fetch('/api/doors');
      this.doors = await response.json();
    },
    syncBuildings,
    async onSubmitRoom() {
      this.enableStandardView();
      const room = {
        "roomNumber": this.roomNumber,
        "floor": this.newRoomFloor["number"]
      }
      try {
      await api.floorplan.addRoom(room);
      room["number"] = parseInt(room["roomNumber"])
      delete room["floor"]
      delete room["roomNumber"]
      await this.syncBuildings();
      this.selectedFloor["roomList"].push(room);
      alert("Raum gespeichert mit Raumnummer " + this.roomNumber + " und Etage " + this.newRoomFloor["number"]);
      this.roomNumber = '';
      this.floorNumber = '';
      } catch {
          alert("Raum " + this.roomNumber + " existiert bereits.");
      }
    },
    onDiscardRoom() {
      this.enableStandardView();
      alert("Raum verworfen!");
      this.roomNumber = '';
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
            room["doorList"].push(doors[i])
        }
        room["roomNumber"] = parseInt(room["number"])
        delete room["number"]
        api.floorplan.addDoorToRoom(room)
        room["number"] = parseInt(room["roomNumber"])
        delete room["roomNumber"]
        this.selectedDoors = null
    },
    allAvailableDoors(building) {
        console.log(building)
    },
    async openDoorDetails(door) {

        this.selectedDoor = door
        const response = await api.floorplan.getDoorConfig(this.selectedDoor)
        this.selectedDoorConfig = response
        console.log(this.selectedDoorConfig)
        this.detailPopup = false;
        this.showDoorDetails = true;
    }
  },
}

</script>

<style scoped>

</style>