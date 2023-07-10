<template>
  <canvas ref="canvasElement"></canvas>
  <div v-if="canvasObject">
    <q-input filled v-model="this.credentialSearchQuery" placeholder="Suche Credential in Räumen"></q-input>
    <q-btn
        :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
        label="Suchen"
        @click="searchCredentials"
        :disabled="!credentialSearchQuery"></q-btn>
  </div>
  <q-dialog persistent square v-model="showSearchResultsDialog">
    <q-card class="full-width">
      <q-toolbar class="bg-primary text-white">
        <q-btn icon="close" flat round dense @click="showSearchResultsDialog = false" />
        <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
          Räume
        </q-toolbar-title>
      </q-toolbar>
      <q-card-section>
        <q-scroll-area style="height: 30vh; width: auto">
      <q-list > <!--v-if="selectedBuilding && selectedFloor"> -->
        <q-item :key="room" v-for="room in this.searchResults">
          <q-card class="full-width">
            <q-card-section>
              <div style="display: flex; justify-content: space-between;">
                <div style="display: flex; align-items: center; font-weight: bold; font-size: 22px">
                  {{ room.roomName }}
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
  <q-dialog persistent square v-model="this.detailPopup">
    <q-card class="full-width">
      <q-toolbar class="bg-primary text-white">
        <q-btn dense flat round icon="close" color="white" @click="closeDialog" />
        <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
          {{selectedRoom.name}}
        </q-toolbar-title>
      </q-toolbar>
      <q-card-section>
        <q-item style="font-size: 22px; font-weight: bold">Etage: {{selectedRoom.floor.number}}</q-item>
        <q-card-section>
          <q-card-section>
            <q-scroll-area style="height: 30vh; width: auto">
              <!-- Türliste -->
              <q-list > <!--v-if="selectedBuilding && selectedFloor"> -->
                <q-item style="font-size: 20px; font-weight: bold">Türen:</q-item>
                <q-item :key="door" v-for="door in selectedRoom.doorList">
                  <q-card class="full-width">
                    <q-card-section>
                      <div style="display: flex; justify-content: space-between;">
                        <div style="display: flex; align-items: center; font-weight: bold; font-size: 22px">
                          {{door.doorName}}
                        </div>
                      </div>
                    </q-card-section>
                    <q-card-section>
                      <q-item style="font-size: 20px; font-weight: bold">Credentials:</q-item>
                      <q-item style="width: 53vh; font-size: 18px;">{{this.doorDescriptions.get(door.doorName)}}}</q-item>
                      <q-item :key="credential" v-for="credential in door.credentialList">
                        <q-card>
                          <q-card-section>
                            <div style="display: flex; align-items: center;">
                              {{credential.name}}
                            </div>
                          </q-card-section>
                        </q-card>
                      </q-item>
                    </q-card-section>
                  </q-card>
                </q-item>
              </q-list>
            </q-scroll-area>
          </q-card-section>
        </q-card-section>
      </q-card-section>
    </q-card>
  </q-dialog>

</template>

<script>
import {fabric} from "fabric";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";
import api from "@/main/vue/api";

export default {
  name: "CanvasComponentDisplay.vue",
  // the props list, holds the properties from the parent component
  props: ['selectedFloorProp'],
  watch: {
    selectedFloorProp(newFloorId) {
      if(newFloorId) {
      // Update the local copy of selectedFloorId
      this.selectedFloorId = newFloorId;
      // Call the method to update the canvas
      this.fetchCanvasState();
      } else {
        this.clearData();
        this.clearCanvasStateAndObject();
      }
    }
  },
  setup() {
    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return {designStore, fontColor, foregroundColor}
  },
  data() {
    return {
      selectedFloorId: null,
      canvas: null,
      canvasObject: null,
      selectedRoom: null,
      detailPopup: false,
      credentialSearchQuery: '',
      searchResults: [],
      showSearchResultsDialog: false,
      doorDescriptions: new Map(),
    }
  },
  mounted() {
    this.selectedFloorId = this.selectedFloorProp
    this.canvas = new fabric.Canvas(this.$refs.canvasElement, {
      height: 450,
      width: 1350,
    });
    this.fetchCanvasState()
  },
  methods: {
    async fetchDoorDescriptions() {
      for (let door of this.selectedRoom.doorList) {
        const description = await this.getDescription(door);
        this.doorDescriptions.set(door.doorName, description);
      }
    },
    async getDescription(door) {
      const result = await api.floorplan.getDoorConfig(door.doorName);
      return result["data"]["description"];
    },
    async searchCredentials() {
      // Create the URL for the request, including the search query as a parameter.
      const url = `/api/searchCredentials?floorId=${this.selectedFloorId}&credentialName=${this.credentialSearchQuery}`;

      // Make the request to the server
      const response = await fetch(url, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
        },
      });

      if (response.ok) {
        const data = await response.json();

        if(data != null && data.length>0){
          this.searchResults = data;
          // Show the results in a dialog
          this.showSearchResultsDialog = true;
        }
      } else {
        // Handle errors
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'info',
          message: "Es existiert kein Raum auf dieser Etage mit dem Credential-Namen '"
              + this.credentialSearchQuery + "'."
        })
      }
      this.credentialSearchQuery = null;
    },

    closeDialog() {
      this.detailPopup = false;
    },
    clearCanvasStateAndObject() {
      this.canvas.clear();
      this.canvasObject = null;
      this.selectedRoom = null;
    },
    clearData() {
      this.selectedFloorId = null;
      this.credentialSearchQuery = null;
      this.searchResults = [];
      this.doorDescriptions = new Map();
    },
    async showDetails(objects) {

      const fill = objects
          .filter(object => object.type === 'rect') // Select only i-text objects
          .map(rectObject => rectObject.fill)[0]; // Map to their text contents

      const text = objects
          .filter(object => object.type === 'i-text') // Select only i-text objects
          .map(textObject => textObject.text)[0]; // Map to their text contents

      if(fill == 'rgba(211, 211, 211, 0.3)'){

        this.$q.notify({
          position: "center",
          color: 'white',
          textColor: 'black',
          icon: 'info',
          message: "Es handelt sich bei Raum " + text + " um einen öffentlichen Raum."
        })
      } else {


        const response = await fetch(`/api/getRoom?name=${text}`, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json'
          },
        });


        if (response.ok) {

          const data = await response.json();

          this.selectedRoom = data;

          await this.fetchDoorDescriptions();

          // show Pop-Up with details of the Room
          this.detailPopup = true;

        } else {
          this.$q.notify({
            position: "center",
            color: 'red',
            textColor: 'white',
            icon: 'info',
            message: "Das Laden der Raum-Details ist fehlgeschlagen."
          })
        }
      }
    },
    // get and visualize the canvas
    async fetchCanvasState() {
      const response = await fetch('/api/canvas/state/' + this.selectedFloorId, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json'
        },
      });

      // if the canvas was retrieved from the database:
      if (response.ok) {

        this.clearCanvasStateAndObject();

        const data = await response.json();

        if (data.jsonState != null) {

          this.canvasObject = data;

          // Load the saved canvas state
          this.canvas.loadFromJSON(this.canvasObject.jsonState, () => {
            // set every object not editable but selectable for the user
            this.canvas.forEachObject((object) => { // <-- Notice the arrow function here
              object.set('selectable', true);
              object.set('lockMovementX', true);
              object.set('lockMovementY', true);
              object.set('hasControls', false);
              object.set('lockScalingX', true);
              object.set('lockScalingY', true);
              object.set('hoverCursor', 'pointer'); // Change the cursor when hovering over the object
              object.set('moveCursor', 'pointer'); // Change the cursor when moving the object

              // The rooms are clustered into groups.
              // When the user clicks on a room show the details of it.
              // It is necessary to make the object not editable again, if not the user can edit
              // the selected group before the details are shown.
              if (object.type === 'group') {
                object.on('mousedown', () => {
                  object.set('lockMovementX', true);
                  object.set('lockMovementY', true);
                  object.set('hasControls', false);
                  object.set('lockScalingX', true);
                  object.set('lockScalingY', true);
                  object.set('hoverCursor', 'pointer');
                  object.set('moveCursor', 'pointer');
                  this.showDetails(object.getObjects());
                });
              }
            });
          });
            // set from the user created groups not editable
            this.canvas.on('selection:created', (ev) => {
              ev.target.set({
                lockScalingX: true,
                lockScalingY: true,
                hasControls: false,
                lockMovementX: true,
                lockMovementY: true,
                hoverCursor: 'pointer',
                moveCursor: 'pointer'
              });
            });

            // set existing groups not editable
            this.fabric.Group.prototype.hasControls = false
            fabric.Group.prototype.lockScalingX = true;
            fabric.Group.prototype.lockScalingY = true;

            // set also the default cursor
            this.canvas.defaultCursor = 'pointer';

            // show canvas
            this.canvas.renderAll()

        } else {
          // if there exist no canvas, inform the user
          this.$q.notify({
            position: "center",
            color: 'white',
            textColor: 'black',
            icon: 'info',
            message: 'Es existiert aktuell kein Raumplan für diese Etage.'
          })
        }
      } else {
        // if something went wrong, inform the user
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'info',
          message: "Das Laden des Raumplans ist fehlgeschlagen."
        })
      }
    },
  }
}
</script>

<style scoped>
</style>
