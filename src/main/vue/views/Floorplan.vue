<template>
  <div id="q-app">
    <div class="q-pa-sm">
      <div class="row" v-if="!addRoomWindow">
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
          <q-scroll-area style="height: 60vh; width: 25vw">
            <q-list>
              <q-item v-for="room in rooms">
                <q-card class="full-width">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center;">

                        {{ room }}

                      </div>
                      <div style="text-align: right; display: flex">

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
            <q-select :options="['Gebäude 1','Gebäude 2']" label="Gebäude" style="width: 300px"/>
          </div>
          <div class="row-1">
            <div class="row" v-if="roomview">
              Ansicht: Raumansicht
            </div>
            <dif class="row" v-else>
              Ansicht: Gebäudeansicht
            </dif>
            <q-toggle
                v-model="roomview"
            />
          </div>
          <div class="row-10">
            <!-- TODO: Buttons nur für eingeloggte Bearbeiter sichtbar machen -->
            <q-btn
                v-if="roomview"
                label="Raum hinzufügen"
                @click="toggleAddRoom"
            />
            <q-btn v-else label="Raum hinzufügen" />
          </div>
        </div>

      </div>

      <!-- Ansicht zum hinzufügen eines Raumes in der Listenansicht -->
      <div class="col" v-else>
        <q-input v-model="roomIdentifier" style="width: 25vw" label="Raumbezeichner" />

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
                          @click="addCredential(credential.name)"
                          :disabled="credentialLast"
                          round color="primary"
                          style="margin-left: 5px"
                          icon="add_circle">
                        <q-tooltip>
                          Dem Raum dieses Credential hinzufügen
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
              @click="putInParenthesis"
              :disabled="connectionLast"
              label="Ausdruck einklammern"
          />
        </div>

        <q-input v-model="configuration" style="width: 25vw" hint="Die Raumkonfiguration wird folgendermaßen aussehen" readonly autogrow/>

        <!-- @click="saveRoom" -->
        <q-btn
            @click="saveRoom"
            :disabled="connectionLast"
            label="Raum speichern"
        />
        <q-btn
            @click="cancelAddRoom"
            label="Abbrechen"
        />
      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../stores/credentials";
export default {
  name: "Floorplan",
  async mounted() {
    const response = await fetch('/api/rooms');
    this.rooms = await response.json();
  },
  setup() {
    const credentialStore = useCredentialStore()
    credentialStore.requestCredentials()

    return {credentialStore}
  },
  data () {
    return {
      rooms: [],
      roomview: false,
      addRoomWindow: false,
      configuration: '',
      connectionLast: true,
      credentialLast: false,
      roomIdentifier: ''
    }
  },

  methods: {
    toggleAddRoom() {
      this.addRoomWindow = !this.addRoomWindow;
    },
    addCredential(cred) {
      this.configuration = this.configuration + ' ' + cred;
      this.toggleLastStatus();
    },
    addAnd() {
      this.configuration = this.configuration + ' UND';
      this.toggleLastStatus();
    },
    addOr() {
      this.configuration = this.configuration + ' ODER';
      this.toggleLastStatus();
    },
    putInParenthesis() {
      this.configuration = '(' + this.configuration + ')';
    },
    toggleLastStatus() {
      this.connectionLast = !this.connectionLast;
      this.credentialLast = !this.credentialLast;
    },
    resetAddRoom() {
      this.configuration='';
      this.connectionLast=true;
      this.credentialLast=false;
      this.roomIdentifier='';
    },
    cancelAddRoom() {
      this.resetAddRoom();
      this.toggleAddRoom();
    },
    async saveRoom() {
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


      const demoRoom = {
        "roomName": this.roomIdentifier,
        "config": JSON.stringify(demoConfig)
      }

      const response = await fetch('/api/addRoom', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(demoRoom)
      });
      this.resetAddRoom();
      this.toggleAddRoom();
    },
    async syncRooms() {
      const response = await fetch('/api/rooms');
      this.rooms = await response.json();
    }
  }
}

</script>

<style scoped>

</style>