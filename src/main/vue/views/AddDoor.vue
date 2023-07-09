<template>
  <!-- Ansicht zum hinzufügen eines Credentials zur Tür-Konfiguration -->
  <div class="add-credential-to-door-container" v-if="view === 'doorCredential'">
    <label v-if="!addPredicates">Bitte zu prüfendes Attribut auswählen. Bei Veroderungen muss immer das gleiche Attribute geprüft werden.</label>
    <label v-if="attributesBroken && !addPredicates">Bis das Hinzufügen von Attributen wieder richtig funktioniert, lassen sich nur Daten als Attribute auswählen.</label>  <!-- Weist auf Workaround hin, solange Attribute kaputt sind -->
    <label v-if="addPredicates">Bitte zu prüfendes Prädikat auswählen. Bei Veroderungen muss immer das gleiche Attribut mit dem gleichen Prädikattyp auf den gleichen Wert geprüft werden.</label>
    <div class="small-space" />
    <div v-for="(attribute, index) in this.selectedCredential.credentialAttributes">
      <div v-if="attribute.dataType === 'LocalDate' && this.addPredicates">
        Festlegen, dass
        <label :for="attribute">{{attribute.clientRepresentation}}</label>
        <q-select v-model="selectedPredicate" :options="predicates" style="width: 10vw" :readonly="currentAttribute.length !== 0"/>
        <q-select v-model="dateType" :options=dateTypes style="width: 10vw" @update:model-value="updateDateType(index)" :readonly="currentAttribute.length !== 0"/>
        <q-btn @click="updateDateType(index)" label="Übernehmen" :disabled="currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute"/>
        <input v-if="dateType === 'Bestimmtes_Datum'" v-model="inputData[index]" style="width: 10vw" type="date" :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute) || currentValue.length !== 0"/>
        <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" style="width: 10vw" type="text" readonly/>
        <div class="big-space" />
      </div>
      <div v-else-if="attribute.dataType !== 'LocalDate' && !this.addPredicates && !this.attributesBroken"> <!-- Solange Attribute nicht Funktionieren, können nur Daten mittels Workaround auf Gleichheit geprüft werden -->
        Festlegen, dass
        <label :for="attribute">{{attribute.clientRepresentation}}</label>
        =
        <input :id="attribute.id" v-model="inputData[index]" style="width: 23vw" type="text" :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute)"/>
        <div class="big-space" />
      </div>
      <div v-else-if="attribute.dataType === 'LocalDate' && !this.addPredicates">
        Festlegen, dass
        <label :for="attribute">{{attribute.clientRepresentation}}</label>
        =
        <q-select v-model="dateType" :options=dateTypes style="width: 10vw" @update:model-value="updateDateType(index)" :readonly="currentAttribute.length !== 0"/>
        <q-btn @click="updateDateType(index)" label="Übernehmen" :disabled="currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute"/>
        <input v-if="dateType === 'Bestimmtes_Datum'" v-model="inputData[index]" style="width: 10vw" type="date" :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute) || currentValue.length !== 0"/>
        <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" style="width: 10vw" type="text" readonly/>
        <div class="big-space" />
      </div>
    </div>
    <div>
      <q-btn @click="addCredentialAttribute"
             label="Hinzufügen"
             :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
             :disabled="!inputMade"/>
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


                </div>
                <div style="text-align: right; display: flex">

                  <q-btn
                      @click="addCredential(credential)"
                      :disabled="credentialLast"
                      round
                      :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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

        <q-item v-for="mapping in credentialMappingStore.credentialMappings">
          <q-card style="width: 32vw">
            <q-card-section>
              <div style="display: flex; justify-content: space-between;">
                <div style="display: flex; align-items: center;">

                  {{ "Credential mapping: " + mapping.name }}


                </div>
                <div style="text-align: right; display: flex">

                  <q-btn
                      @click="addMapping(mapping)"
                      :disabled="credentialLast"
                      round
                      :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                      style="margin-left: 5px"
                      icon="add_circle">
                    <q-tooltip>
                      Der Tür dieses Credential-Mapping hinzufügen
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
           label="Türkonfiguration speichern"
           :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
    />
    <q-btn v-else
           @click="switchToPredicates"
           :disabled="connectionLast && !emptyAttributes || doorIdentifier.length === 0"
           label="Weiter"
           :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
import {useCredentialMappingStore} from "../stores/credentialMappings";
import { useQuasar } from 'quasar'
import {useUserStore} from "@/main/vue/stores/users";
import axios from "axios";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";

export default {
  setup() {
    const $q = useQuasar();
    const credentialStore = useCredentialStore()
    credentialStore.requestCredentials()

    const credentialMappingStore = useCredentialMappingStore()
    credentialMappingStore.requestCredentialMappings()

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return {credentialStore, credentialMappingStore, designStore, fontColor, foregroundColor}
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
      dateType: "Aktueller_Tag",
      dateTypes: ["","Bestimmtes_Datum", "Aktueller_Tag"],
      inputData: [],
      configuration: '',
      hiddenConfiguration: '',
      doorIdentifierProvided: false,
      credentialList: [],
      newDoorFlag: true,
      blockEnded: true,
      configInputIndex: -1,
      currentValue: '',
      selectedMapping: "",
      workaroundAttributes: "",
      attributesBroken: true, //Diese Variable aktiviert einen Workaround wenn sie true ist, sodass wenigstens ein Teil
      // der Funktionalität von Attributen gewährleistet wird solange sie nicht direkt funktionieren
      greaterPredicate: "",
      lesserPredicate: "",
    }
  },
  methods: {
    enableStandardView() {
      if(this.inCanvasComponent){
        this.$router.push('/canvas');
      } else {
        this.view = "door";
      }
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

      if (this.selectedMapping === "") {
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedCredential.name + " " + this.selectedPredicate + " " + this.inputData[index];
          hiddenAdded = this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
        } else {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedCredential.name + " = " + this.inputData[index];
          hiddenAdded = this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + "=" + this.inputData[index];
          //Workaround solange Attributes nicht funktionieren
          if (this.attributesBroken) {
            if (this.workaroundAttributes.length !== 0) {
              this.workaroundAttributes = this.workaroundAttributes + " UND ";
            }
            this.greaterPredicate = this.greaterPredicate + this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + ">=" + this.inputData[index];
            this.lesserPredicate = this.lesserPredicate + this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + "<=" + this.inputData[index];
          }
        }
        this.currentAttribute = this.selectedCredential.credentialAttributes[index].clientRepresentation;
        this.currentValue = this.inputData[index];
        this.configuration = this.configuration + ' ' + added + ' )';
        this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' )';
        if (!this.credentialList.some(c => c.name === this.selectedCredential.name)) {
          this.credentialList.push(this.selectedCredential)
        }
      } else {
        for (let i = 0; i < this.selectedMapping.credentials.length; i++) {
          const credential = this.selectedMapping.credentials[i];
          if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
            hiddenAdded = credential.scheme.name + "." + credential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
          } else {
            hiddenAdded = credential.scheme.name + "." + credential.credentialAttributes[index].name + "=" + this.inputData[index];
            if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
              if (this.workaroundAttributes.length !== 0) {
                this.workaroundAttributes = this.workaroundAttributes + " UND ";
              }
              this.greaterPredicate = this.greaterPredicate + credential.scheme.name + "." + credential.credentialAttributes[index].name + ">=" + this.inputData[index];
              this.lesserPredicate = this.lesserPredicate + credential.scheme.name + "." + credential.credentialAttributes[index].name + "<=" + this.inputData[index];
            }
          }
          if (i+1 === this.selectedMapping.credentials.length) {
            this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' )';
          } else {
            if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
              this.lesserPredicate = this.lesserPredicate + " ODER ";
              this.greaterPredicate = this.greaterPredicate + " ODER ";
            }
            this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' ODER';
          }
          if (!this.credentialList.some(c => c.name === credential.name)) {
            this.credentialList.push(credential)
          }
        }
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedMapping.name + " " + this.selectedPredicate + " " + this.inputData[index];
        } else {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedMapping.name + " = " + this.inputData[index];
        }
        this.currentAttribute = this.selectedCredential.credentialAttributes[index].clientRepresentation;
        this.currentValue = this.inputData[index];
        this.configuration = this.configuration + ' ' + added + ' )';
      }

      this.selectedCredential = "";
      this.selectedMapping = "";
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
        if (this.currentValue.length !== 0) {
          this.inputData[index] = this.currentValue;
        }
      } else if (this.dateType === '') {
        this.inputData = [];
      }
    },
    addCredential(cred) {
      this.selectedCredential = cred;
      this.view = "doorCredential";
    },
    addAnd() {
      if (this.attributesBroken && !this.addPredicates) {  //Workaround solange Attribute kaputt sind
        this.workaroundAttributes = this.workaroundAttributes + "( " + this.lesserPredicate + " ) UND ( " + this.greaterPredicate + " )";
        this.lesserPredicate = "";
        this.greaterPredicate = "";
      }
      this.configuration = this.configuration + ' UND';
      this.hiddenConfiguration = this.hiddenConfiguration + ' UND';
      this.blockEnded = true;
      this.currentAttribute = "";
      this.currentValue = "";
      this.toggleLastStatus();
    },
    toggleLastStatus() {
      this.connectionLast = !this.connectionLast;
      this.credentialLast = !this.credentialLast;
    },
    addOr() {
      if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
        this.lesserPredicate = this.lesserPredicate + " ODER ";
        this.greaterPredicate = this.greaterPredicate + " ODER ";
      }
      //Das " )" am Ende entfernen, sodass das ODER mit in die Klammer geschrieben wird
      this.configuration = this.configuration.slice(0, -2);
      this.hiddenConfiguration = this.hiddenConfiguration.slice(0, -2);
      this.configuration = this.configuration + ' ODER )';
      this.hiddenConfiguration = this.hiddenConfiguration + ' ODER )';
      this.toggleLastStatus();
    },
    async saveDoor() {

      let additionalPredicates = "";
      if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
        if (this.emptyPredicates && !this.emptyAttributes) {
          additionalPredicates = this.workaroundAttributes;
        } else if (!this.emptyAttributes) {
          additionalPredicates = " UND " + this.workaroundAttributes;
        }
      }

      const door = {
        "doorName": this.doorIdentifier.toUpperCase(),
        "config": this.configuration + '|' + this.hiddenConfiguration + additionalPredicates,
        "credentialList": this.credentialList
      }

      if (this.newDoorFlag) {
        const response = await fetch('/api/addDoor', {
          method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify(door)
        });


        if (response.status !== 403) {

          //  ToDo When this view is used in the Canvas Component, go back to the canvas component.
          if(this.inCanvasComponent){

            const roomName = this.$route.params.roomName;
            //await this.addDoorToRoom(roomName, door)
            await this.addDoorToRoom(roomName, door)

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
          body: JSON.stringify(door)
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

      const roomApi = {
        "roomName" : roomName,
        "doorList" : [door]
      }

      const response = await api.floorplan.addDoorToRoom(roomApi)

      this.$q.notify({
        position: "center",
        color: 'white',
        textColor: 'black',
        icon: 'info',
        message: "Tür " + door.doorName.toUpperCase() + " wurde erfolgreich erstellt und dem Raum " +
            roomName.toUpperCase() + " hinzugefügt."
      })
    },
    switchToPredicates() {
      if (this.attributesBroken && !this.emptyAttributes) {  //Workaround solange Attribute kaputt sind
        this.workaroundAttributes = this.workaroundAttributes + "( " + this.lesserPredicate + " ) UND ( " + this.greaterPredicate + " )";
      }
      this.addPredicates = true;
      this.configuration = "Attribute: (" + this.configuration + ") UND Prädikate:";
      if (this.attributesBroken) {  //Während Attribute nicht funktionieren, werden sie nicht in die Konfiguration mit aufgenommen
        this.hiddenConfiguration = "";
      }
      this.hiddenConfiguration = "Attribute: (" + this.hiddenConfiguration + ") UND Prädikate:";
      this.connectionLast = true;
      this.credentialLast = false;
      this.blockEnded = true;
      this.currentAttribute = "";
      this.currentValue = "";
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
    addMapping(mapping) {
      if (mapping.credentials.length > 0) {
        this.selectedMapping = mapping;
        this.selectedCredential = mapping.credentials[0];
        this.view = "doorCredential";
      } else {
        alert("Das gewählte Mapping ist leer!");
      }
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