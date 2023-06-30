<template>
  <!-- Ansicht zum hinzufügen eines Credentials zur Tür-Konfiguration -->
  <div class="add-credential-to-door-container" v-if="view === 'doorCredential'">
    <!-- <q-select v-model="selectedCredentialAttribute" :options="this.selectedCredential.credentailAttributes.clientRepresentation"  @click="credentailAttributeSelected" label="Zu prüfendes Attribut" style="width: 800px" map-options /> -->
    <label v-if="!addPredicates">Bitte zu prüfendes Attribut auswählen. Bei Veroderungen muss immer das gleiche Attribute geprüft werden.</label>
    <label v-else>Bitte zu prüfendes Prädikat auswählen. Bei Veroderungen muss immer das gleiche Attribut mit dem gleichen Prädikattyp geprüft werden.</label>
    <div class="small-space" />
    <div v-for="(attribute, index) in this.selectedCredential.credentialAttributes">
      <div v-if="attribute.dataType === 'LocalDate' && this.addPredicates">
        Festlegen, dass
        <label :for="attribute">{{attribute.clientRepresentation}}</label>
        <q-select v-model="selectedPredicate" :options="predicates" style="width: 10vw" :readonly="currentAttribute.length !== 0"/>
        <q-select v-model="dateType" :options=dateTypes style="width: 10vw" @update:model-value="updateDateType(index)" :readonly="currentAttribute.length !== 0"/>
        <!-- <input v-if="dateType === 'Bestimmtes_Datum'" v-model="inputData[index]" type="date" :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute)"/> -->
        <!-- <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" type="text" readonly/> -->
        <q-btn @click="updateDateType(index)" label="Übernehmen" :disabled="currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute"/>
        <input v-model="inputData[index]" style="width: 10vw" type="text" readonly/>
        <div class="big-space" />
      </div>
      <div v-else-if="attribute.dataType !== 'LocalDate' && !this.addPredicates">
        Festlegen, dass
        <label :for="attribute">{{attribute.clientRepresentation}}</label>
        =
        <input :id="attribute.id" v-model="inputData[index]" style="width: 23vw" type="text" :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute)"/>
        <div class="big-space" />
      </div>
    </div>
    <div>
      <q-btn @click="addCredentialAttribute" label="Hinzufügen" color="primary" :disabled="!inputMade"/>
      <q-btn @click="cancelAddCredentialAttribute" label="Abbrechen"/>
    </div>
  </div>
  <!-- Ansicht zum hinzufügen einer Tür in der Listenansicht -->
  <div class="add-door-container" v-else-if="view === 'door'">
    <q-input v-if="!addPredicates" v-model="doorIdentifier" style="width: 36vw" label="Türbezeichner (darf nicht leer sein)" :readonly="this.doorIdentifierProvided"/>
    <div class="small-space" />
    <div v-if="addPredicates">
      <label>Erforderliche Credential Prädikate wählen:</label>
    </div>
    <div v-else>
      <label>Erforderliche Credential Attribute wählen:</label>
    </div>
    <div class="small-space" />
    <q-scroll-area style="height: 60vh; width: 34vw">
      <q-list>
        <q-item v-for="credential in credentialStore.credentials">
          <q-card style="width: 32vw">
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
    <label>Durch ODER wird das Credential der aktuellen Klammer hinzugefügt, durch UND wird eine neue Klammer geöffnet</label>
    <div class="small-space" />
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
    </div>

    <q-input v-model="configuration" style="width: 25vw" hint="Die Türkonfiguration wird folgendermaßen aussehen" readonly autogrow/>

    <div class="small-space" />
    <q-btn v-if="addPredicates"
           @click="saveDoor"
           :disabled="(connectionLast && !emptyPredicates) || (emptyAttributes && emptyPredicates)"
           label="Tür speichern"
           color="primary"
    />
    <q-btn v-else
           @click="switchToPredicates"
           :disabled="connectionLast && !emptyAttributes || doorIdentifier.length === 0"
           label="Weiter"
           color="primary"
    />
    <div class="small-space" />
    <q-btn
        @click="cancelAddDoor"
        label="Abbrechen"
    />
  </div>
</template>

<script>
import api from "@/main/vue/api";
import {useCredentialStore} from "../stores/credentials";
import { useQuasar } from 'quasar'
import {useUserStore} from "@/main/vue/stores/users";
import axios from "axios";

export default {
  setup() {
    const $q = useQuasar();
    const credentialStore = useCredentialStore()
    credentialStore.requestCredentials()

    return {credentialStore}
  },
  data() {
    return {
      inCanvasComponent: true,
      name: "AddDoor.vue",
      addPredicates: false,
      doorIdentifier: '',
      credentialLast: false,
      connectionLast: true,
      emptyPredicates: true,
      emptyAttributes: true,
      view: 'door',
      selectedCredential: "",
      selectedCredentialAttribute: "",
      selectedPredicate: ">=",
      predicates: ['>', '>=', '<', '<='],
      currentAttribute: '',
      dateType: "",
      dateTypes: ["", "Aktueller_Tag"],
      inputData: [],
      configuration: '',
      hiddenConfiguration: '',
      doorIdentifierProvided: false,
      credentialList: [],
      newDoorFlag: true,
    }
  },
  methods: {
    enableStandardView() {
      this.view = 'door';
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
      this.selectedCredential="";
      this.selectedCredentialAttribute="";
      this.selectedPredicate=">=";
      this.inputData=[];
      this.dateType="";
      this.currentAttribute='';
      this.configInputMade=false;
      this.blockEnded=true;
      this.configInputIndex=-1;
    },
    cancelAddCredentialAttribute() {
      this.resetAddCredentialAttribute();
      this.view = "door";
    },
    resetAddCredentialAttribute() {
      this.selectedCredential="";
      this.inputData=[];
    },
    addCredentialAttribute() {
      if (this.emptyAttributes && !this.addPredicates) {
        this.configuration = " ( )";
        this.hiddenConfiguration = " ( )";
      } else if (this.emptyPredicates && this.addPredicates) {
        this.configuration = this.configuration + " ( )";
        this.hiddenConfiguration = this.hiddenConfiguration + " ( )";
      } else if (this.blockEnded) {
        this.configuration = this.configuration + " ( )";
        this.hiddenConfiguration = this.hiddenConfiguration + " ( )";
      }
      if (this.addPredicates) {
        this.emptyPredicates = false;
      } else {
        this.emptyAttributes = false;
      }
      this.blockEnded = false;

      //Das " )" am Ende entfernen, sodass das neue Attribut mit in die Klammer geschrieben wird
      this.configuration = this.configuration.slice(0, -2);
      this.hiddenConfiguration = this.hiddenConfiguration.slice(0, -2);
      let added;
      let hiddenAdded;
      let index = this.configInputIndex;

      if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate') {
        added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + this.selectedPredicate + this.inputData[index];
        hiddenAdded = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
      } else {
        added = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].clientRepresentation + "=" + this.inputData[index];
        hiddenAdded = this.selectedCredential.name + "." + this.selectedCredential.credentialAttributes[index].name + "=" + this.inputData[index];
      }


      this.currentAttribute = this.selectedCredential.credentialAttributes[index].clientRepresentation;

      this.configuration = this.configuration + ' ' + added + ' )';

      this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' )';

      if (!this.credentialList.some(c => c.name === this.selectedCredential.name)) {
        this.credentialList.push(this.selectedCredential)
      }

      this.selectedCredential = "";
      this.inputData = [];
      this.toggleLastStatus();
      this.view = "door";
    },
    updateDateType(index) {
      if (this.dateType === 'Aktueller_Tag') {
        this.inputData = [];
        this.inputData[index] = 'Aktueller_Tag';
      } else if (this.dateType === 'Bestimmtes_Datum') {
        this.inputData = [];
      } else if (this.dateType === '') {
        this.inputData = [];
      }
    },
    addCredential(cred) {
      this.selectedCredential = cred;
      this.view = "doorCredential";
    },
    addAnd() {
      this.configuration = this.configuration + ' UND';
      this.hiddenConfiguration = this.hiddenConfiguration + ' UND';
      this.blockEnded = true;
      this.currentAttribute = "";
      this.toggleLastStatus();
    },
    toggleLastStatus() {
      this.connectionLast = !this.connectionLast;
      this.credentialLast = !this.credentialLast;
    },
    addOr() {
      //Das " )" am Ende entfernen, sodass das ODER mit in die Klammer geschrieben wird
      this.configuration = this.configuration.slice(0, -2);
      this.hiddenConfiguration = this.hiddenConfiguration.slice(0, -2);
      this.configuration = this.configuration + ' ODER )';
      this.hiddenConfiguration = this.hiddenConfiguration + ' ODER )';
      this.toggleLastStatus();
    },
    async saveDoor() {
      //Demo config funktioniert (ist Beispiel von T.100)
      const demoConfig =
          {
            "description" : "please present a non-expired t-member or u-member credential for this demo room T.103",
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


      const demoDoor = {
        "doorName": "T.103",
        "config": JSON.stringify(demoConfig),
        "credentialList": []
      }

      const demoDoor2 = {
        "doorName": this.doorIdentifier.toUpperCase(),
        "config": this.configuration + '|' + this.hiddenConfiguration,
        "credentialList": this.credentialList
      }

      if (this.newDoorFlag) {
        const response = await fetch('/api/addDoor', {
          method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify(demoDoor2)
        });


        if (response.status !== 403) {

          //  ToDo When this view is used in the Canvas Component, go back to the canvas component.
          if(this.inCanvasComponent){

            this.$q.notify({
              position: "center",
              color: 'white',
              textColor: 'black',
              icon: 'info',
              message: "Hier 1"
            })

            //const door = await response.data;
            //const door = await response.json();

            this.$q.notify({
              position: "center",
              color: 'white',
              textColor: 'black',
              icon: 'info',
              message: "Hier 2"
            })

            const roomName = this.$route.params.roomName;
            //await this.addDoorToRoom(roomName, door)
            await this.addDoorToRoom(roomName, demoDoor2)

            this.$q.notify({
              position: "center",
              color: 'white',
              textColor: 'black',
              icon: 'info',
              message: "Hier 3"
            })

            this.$router.push('/canvas');
          }

          this.resetAddDoor();

          if (this.doorIdentifierProvided) {
            this.doorIdentifierProvided = false;
            this.goBackToDetails();
          }
          this.enableStandardView();
          // um es der liste von Optionen hinzuzufügen
          //hält das Frontend konsistent

          const newDoor = {
            "doorName": this.doorIdentifier,
            "credentialList": this.credentialList,
            "used": false
          }

          this.doors.push(newDoor)

          //WEnn eine tür bearbeitet wird !!!!!!!!!!!!

          //this.selectedDoor["credentialList"] = this.credentialList

          //api.floorplan.updateDoor(this.selectedDoor)

          // !!!!!!!!!!!!!!


          //this.selectedDoor = ""
          //this.credentialList = []
          //await this.syncDoors()
        } else {
          this.$q.notify({
            position: "center",
            color: 'red',
            textColor: 'white',
            icon: 'error',
            message: "Tür " + this.doorIdentifier.toUpperCase() + " existiert bereits."
          })
        }
      } else {
        const response = await fetch('/api/updateDoor', {
          method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify(demoDoor2)
        });
        //hält das Frontend konsistent
        const newDoor = {
          "doorName": this.doorIdentifier,
          "credentialList": this.credentialList,
          "used": false
        }
        this.doors.push(newDoor)
        this.selectedDoor["credentialList"] = this.credentialList
      }
      this.resetAddDoor();
      if (this.doorIdentifierProvided) {
        this.doorIdentifierProvided = false;
        this.goBackToDetails();
      }
      this.enableStandardView();
      this.credentialList = []

      this.selectedDoor = ""
      await this.syncDoors()
    },
    async addDoorToRoom(roomName, door) {
      // Das Feld für die Raumnummer muss geändert werden damit Http request geht

      this.$q.notify({
        position: "center",
        color: 'white',
        textColor: 'black',
        icon: 'info',
        message: "Hier 2.0"
      })


      const roomApi = {
        "roomName" : roomName,
        "doorList" : [door]
      }
      this.$q.notify({
        position: "center",
        color: 'white',
        textColor: 'black',
        icon: 'info',
        message: "Hier 2.1"
      })

      const response = await api.floorplan.addDoorToRoom(roomApi)

      this.$q.notify({
        position: "center",
        color: 'white',
        textColor: 'black',
        icon: 'info',
        message: door.doorName.toUpperCase() + " wurde erfolgreich erstellt und dem Raum " +
            roomName.toUpperCase() + " hinzugefügt."
      })
    },
    switchToPredicates() {
      this.addPredicates = true;
      this.configuration = "Attribute: (" + this.configuration + ") UND Prädikate:";
      this.hiddenConfiguration = "Attribute: (" + this.hiddenConfiguration + ") UND Prädikate:";
      this.connectionLast = true;
      this.credentialLast = false;
      this.blockEnded = true;
      this.currentAttribute = "";
    },
    cancelAddDoor() {
      this.resetAddDoor();
      if (this.doorIdentifierProvided) {
        this.doorIdentifierProvided = false;
        this.goBackToDetails();
      }
      this.enableStandardView();
      this.credentialList = [];
    },
  },
  computed: {
    isInputDisabled() {
      const inputData = this.inputData;
      return (index) => {
        for (let i = 0; i < inputData.length; i++) {
          if ((i !== index && inputData[i])) {
            return true;
          }
        }
        return false;
      };
    },
    inputMade() {
      for (let i = 0; i < this.inputData.length; i++) {
        if (this.inputData[i]) {
          this.configInputIndex = i;
          return true;
        }
      }
      this.configInputIndex = -1;
      return false;
    }
  },
}

</script>

<style scoped>
.add-door-container {

  display: flex;

  justify-content: start;

  align-items: start;

  flex-direction: column;

  max-width: 40vw;

  padding: 20px;

  background-color: #f0f0f0;

  border: 1px solid #ccc;

  border-radius: 5px;

  height: 80vh;

  margin: auto;

  flex-direction: column;

}
.add-credential-to-door-container {

  display: flex;

  justify-content: start;

  align-items: start;

  flex-direction: column;

  max-width: 25vw;

  padding: 20px;

  background-color: #f0f0f0;

  border: 1px solid #ccc;

  border-radius: 5px;

  height: 80vh;

  margin: auto;

  flex-direction: column;

}
.small-space {
  margin-top: 10px;
}

.big-space {
  margin-top: 30px;
}
</style>