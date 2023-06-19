<template>
  <div class="flex flex-center">
    <div class="q-pa-md row justify-center items-start q-gutter-md">
      <div>
        <q-select
            filled
            v-model="selectedBuilding"
            :options="buildings"
            option-value="id"
            option-label="name"
            label="Gebäude"
            style="width: 250px;"
        />
      </div>

      <div v-if="selectedBuilding">
        <q-select
            filled
            v-model="selectedFloor"
            :options="selectedBuilding.floorList"
            option-value="id"
            option-label="number"
            label="Etage"
            style="width: 250px;"
        />
      </div>
      <q-btn label="Laden" @click="fetchCanvasState" color="primary" :disabled="!selectedFloor"/>
      </div>
    </div>

    <canvas ref="canvasElement"></canvas>

    <div class="q-pa-md row justify-center q-gutter-md">
      <div class="flex">
        <q-btn label="Raum hinzufügen" @click="addRoom" color="primary" :disabled="!this.canvasObject"/>
        <q-btn label="Öffentlichen Raum hinzufügen" @click="addOpenRoom" color="primary" :disabled="!this.canvasObject"/>
        <q-btn label="Speichern" @click="saveCanvasState" color="primary" :disabled="!this.canvasObject"/>
      </div>
    </div>
</template>




<script>
import { fabric } from 'fabric';
import axios from 'axios';
import {createApp} from "vue";
import QRCodeWindow from "@/main/vue/views/schemeAdministration/QRCodeWindow.vue";

export default {
  data() {
    return {
      buildings: [],
      selectedBuilding: null,
      floors: [],
      selectedFloor: null,
      canvas: null,
      canvasObject: null,
    };
  },
  watch: {
    // If a new building is selected, the list of floors has to be updated and
    // a selected floor deselected. Also the canvas has to be cleared.
    selectedBuilding: {
      handler(newValue, oldValue) {
        // When a new building is selected, clear the selected floor
        this.selectedFloor = null;

        if (newValue) {
          this.floors = newValue.floorList;
        } else {
          this.floors = [];
        }
        this.canvas.clear();
      },
      immediate: true, // This ensures the handler is also run on initialization, not only on update
    },
    // If a new floor is selected the canvas has to be cleared.
    selectedFloor: {
      handler(newValue, oldValue) {
        this.canvas.clear();
      },
      immediate: true, // This ensures the handler is also run on initialization, not only on update
    }
  },
  mounted() {

    // Fetch buildings when the component is created
    this.fetchBuildings();

    // create canvas
    this.canvas = new fabric.Canvas(this.$refs.canvasElement, {
      height: 450,
      width: 1350,
    });

    /**
     * This a workaround, because of the following problem: The created rooms are not resizable or rotable unless
     * the user groups multiple rooms beforehand.
     * The recommended fix (https://github.com/fabricjs/fabric.js/issues/7012) of making the canvas raw, does not work.
     * In that case it is not possible to reach the canvas in vue properly.
     * So this a workaround found here: https://stackoverflow.com/questions/43452849/resize-rectangle-with-four-corners-using-fabric-js
     */

    const helperObj = new fabric.Object({});    //abstract invisible object
    helperObj.set("selectable", false);         //so the user is not able to select and modify it manually
    this.canvas.add(helperObj);

    this.canvas.on("object:added", () => {
      //workaround - selecting all objects to enable object controls

      let objects = this.canvas.getObjects();
      var selection = new fabric.ActiveSelection(objects, {
        canvas: this.canvas,
      });
      this.canvas.setActiveObject(selection);   //selecting all objects...
      this.canvas.discardActiveObject();        //...and deselecting them
      this.canvas.requestRenderAll();
    });
  },
  beforeDestroy() {
    this.canvas.dispose();
  },
  methods: {
    fetchBuildings() {
      axios.get('/api/buildings')
          .then(response => {
            this.buildings = response.data;
          })
          .catch(error => {
            console.error('Could not fetch buildings: ', error);
          });
    },
    fetchFloors() {
      if (this.selectedBuilding) {
        this.floors = this.selectedBuilding.floorList
      } else {
        this.floors = [];
      }
    },
    // this method adds an open Room to the canvas
    addOpenRoom() {
      const rect = new fabric.Rect({
        left: 50,
        top: 50,
        fill: 'lightgrey', // Light grey fill
        stroke: 'black', // Black border
        strokeWidth: 1, // Border width
        width: 60,
        height: 70,
        selectable: true,
        hasBorders: true,
        hasControls: true,
        lockUniScaling: false,
      });

      this.canvas.add(rect);
    },
    // this method adds a Room to the canvas
    addRoom() {
      const rect = new fabric.Rect({
        left: 50,
        top: 50,
        fill: 'lightgrey', // Light grey fill
        stroke: 'black', // Black border
        strokeWidth: 1, // Border width
        width: 60,
        height: 70,
        selectable: true,
        hasBorders: true,
        hasControls: true,
        lockUniScaling: false,
      });

      this.canvas.add(rect);
    },
    async fetchCanvasState() {
      const response = await fetch('/api/canvas/state/' + this.selectedFloor.id, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json'
        },
      });

      if (response.ok) {
        const data = await response.json();

        this.canvasObject = data;

        // Clear current canvas
        this.canvas.clear();

        if(this.canvasObject.jsonState != null) {
          // Load the saved canvas state
          this.canvas.loadFromJSON(this.canvasObject.jsonState, this.canvas.renderAll.bind(this.canvas));
        } else {

          alert('Es existiert kein Raumplan für diese Etage. Bitte erstellen Sie einen.');
        }
      } else {
        alert('Loading the floor plan failed!');
      }
    },

    // Save canvas state to database
    async saveCanvasState() {

      //const jsonString = this.canvas.toString()
      const jsonString = JSON.stringify(this.canvas);;

      this.canvasObject.jsonState = jsonString;


      const canvasRequest = {

        canvas: this.canvasObject
      };

      const response = await fetch('/api/canvas/state', {

        method: 'POST',

        headers: {

          'Content-Type': 'application/json'

        },

        body: JSON.stringify(canvasRequest)

      });

      if (response.ok) {

        // Clear current canvas
        this.canvas.clear();

        alert('Der Raumplan wurde erfolgreich gespeichert.');

      } else {

        alert('Das Speichern des Raumplans ist fehlgeschlagen!');

      }
    },
  },
};
</script>

<style scoped>
canvas {
  border: 1px solid black;
}
</style>