<template>
  <div class="flex flex-center flex-direction column" style="min-height: 100vh; justify-content: center; align-items: center;">
    <div class="q-pa-sm row justify-center items-start q-gutter-md">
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
      <q-btn label="Laden" @click="fetchCanvasState"
             :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
             :disabled="!selectedFloor"/>
    </div>

    <canvas ref="canvasElement" style="margin-top: 15px;"></canvas>

    <div class="q-pa-sm row justify-center q-gutter-md" style="margin-top: 15px;">
      <div class="flex">
        <q-btn
            label="Raum hinzufügen"
            @click="addRoom"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            :disabled="!this.canvasObject"/>
        <q-btn
            label="Öffentlichen Raum hinzufügen"
            @click="addOpenRoom"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            :disabled="!this.canvasObject"/>
        <q-btn
            label="Raum löschen"
            @click="deleteRoom"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            :disabled="!this.canvasObject"/>
        <q-btn
            label="Speichern"
            @click="saveCanvasState()"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            :disabled="!this.canvasObject"/>
      </div>
    </div>
  </div>
</template>





<script>
import { fabric } from 'fabric';
import axios from 'axios';
import api from "@/main/vue/api";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";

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
        this.clearCanvasStateAndObject();
      },
      immediate: true, // This ensures the handler is also run on initialization, not only on update
    },
    // If a new floor is selected the canvas has to be cleared.
    selectedFloor: {
      handler(newValue, oldValue) {
        this.clearCanvasStateAndObject();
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
      const selection = new fabric.ActiveSelection(objects, {
        canvas: this.canvas,
      });
      this.canvas.setActiveObject(selection);   //selecting all objects...
      this.canvas.discardActiveObject();        //...and deselecting them
      this.canvas.requestRenderAll();
    });
  },
  beforeDestroy() {
    this.canvas.dispose();
    this.canvasObject = null;
  },
  methods: {
    deleteRoom() {

      const activeObject = this.canvas.getActiveObject()

      // If there is an active group
      if (activeObject && activeObject.type === 'group') {

        // Remove the active object (room) from the canvas
        this.canvas.remove(activeObject);

        // Save the current state of the canvas
        this.saveCanvasState();

        this.$q.notify({
          position: "center",
          color: 'white',
          textColor: 'black',
          icon: 'info',
          message: "Raum wurde erfolgreich gelöscht."
        });
      } else {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Bitte wählen Sie einen Raum aus, um ihn zu löschen."
        });
      }
    },
    addDoor(roomName) {
      this.$router.push({ name: 'addDoor', params: { roomName: roomName }});
    },
    clearCanvasStateAndObject() {
      this.canvas.clear();
      this.canvasObject = null;
    },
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
    disableResizingText() {
      // This code has the following purpose:
      // Per default, when scaling the rect, the text will be scaled to.
      // This code resizes the text to the original settings after every scaling.
      this.canvas.on({
        'object:scaling': function(p){
          console.log('p',p.target.scaleX )
          if (p.target.scaleX < 1)
            p.target._objects[1].scaleX = 1 + (1 -p.target.scaleX )
          else
            p.target._objects[1].scaleX = 1 / (p.target.scaleX)
          if (p.target.scaleY < 1)
            p.target._objects[1].scaleY = 1 + (1 -p.target.scaleY)
          else
            p.target._objects[1].scaleY = 1 / (p.target.scaleY)
        },
      });
    },
    async onSubmitRoom(roomName) {
      const room = {
        "roomName": roomName,
        "floor": this.selectedFloor.id,
        "doorList": []
      }
      try {
        await api.floorplan.addRoom(room);

        fabric.Object.prototype.originX = fabric.Object.prototype.originY = 'center';

        this.disableResizingText();

        const rect = new fabric.Rect({top: 110,
          left:110,
          height: 100,
          width: 100,
          fill: 'rgba(30, 30, 30, 0.3)', // dark grey color
          stroke: 'grey', // grey border
          strokeWidth: 1 // border width
        })

        const text = new fabric.IText(roomName, {text: roomName,
          top: 110,
          left:110,
          height: 100,
          width: 100,
          fill:'#000',
          fontSize: 16})

        const group = new fabric.Group([rect,text])

        this.canvas.add(group)

        await this.saveCanvasState();

        this.$q.notify({
          position: "center",
          color: 'white',
          textColor: 'black',
          icon: 'info',
          message: "Raum " + roomName.toUpperCase() + " wurde erfolgreich erstellt."
        })

        this.addDoor(roomName.toUpperCase());

      } catch {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Das Erstellen von Raum " + roomName.toUpperCase() + " ist fehlgeschlagen."
        })
      }
    },
    async addRoom() {
      // the user has to give a name
      this.$q.dialog({
        title: 'Namensgebung',
        message: 'Bitte geben Sie dem neuen Raum einen Namen.',
        prompt: {
          model: '', // the initial value of the input
          type: 'text' // the type of input
        },
        cancel: true,
        persistent: true
      }).onOk(data => {

        this.onSubmitRoom(data)

        // if the user cancel or dismisses the dialog, there will be no room created
      }).onCancel(() => {
        console.log('Cancel pressed');
      }).onDismiss(() => {
        console.log('Dialog dismissed');
      })
    },
    // this method adds an open Room to the canvas
    async addOpenRoom() {
      // the user has to give a name
      this.$q.dialog({
        title: 'Namensgebung',
        message: 'Bitte geben Sie dem neuen öffentlichen Raum einen Namen.',
        prompt: {
          model: '', // the initial value of the input
          type: 'text' // the type of input
        },
        cancel: true,
        persistent: true
      }).onOk(async data => {

        fabric.Object.prototype.originX = fabric.Object.prototype.originY = 'center';

        this.disableResizingText();

        const rect = new fabric.Rect({
          top: 110,
          left: 110,
          height: 100,
          width: 100,
          fill: 'rgba(211, 211, 211, 0.3)', // light grey color
          stroke: 'grey', // grey border
          strokeWidth: 1 // border width
        })

        const text = new fabric.IText(data, {
          text: data,
          top: 110,
          left: 110,
          height: 100,
          width: 100,
          fill: '#000',
          fontSize: 16
        })

        const group = new fabric.Group([rect, text])

        this.canvas.add(group)

        await this.saveCanvasState();

        this.$q.notify({
          position: "center",
          color: 'white',
          textColor: 'black',
          icon: 'info',
          message: "Raum " + data.toUpperCase() + " wurde erfolgreich erstellt."
        })

        // if the user cancel or dismisses the dialog, there will be no room created
      }).onCancel(() => {
        console.log('Cancel pressed');
      }).onDismiss(() => {
        console.log('Dialog dismissed');
      })
    },
    async fetchCanvasState() {
      const response = await fetch('/api/canvas/state/' + this.selectedFloor.id, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json'
        },
      });

      if (response.ok) {

        this.clearCanvasStateAndObject();

        const data = await response.json();

        this.canvasObject = data;

        if(this.canvasObject.jsonState != null) {
          // Load the saved canvas state
          this.canvas.loadFromJSON(this.canvasObject.jsonState, this.canvas.renderAll.bind(this.canvas));
          this.disableResizingText();
        } else {
          this.$q.notify({
            position: "center",
            color: 'white',
            textColor: 'black',
            icon: 'info',
            message: 'Es existiert kein Raumplan für diese Etage. Bitte erstellen Sie einen.'
          })
        }
      } else {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'info',
          message: "Das Laden des Raumplans ist fehlgeschlagen."
        })
      }
    },

    // Save canvas state to database
    async saveCanvasState() {

      //const jsonString = this.canvas.toString()
      const jsonString = JSON.stringify(this.canvas);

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
          this.clearCanvasStateAndObject();
          this.$q.notify({
            position: "center",
            color: 'white',
            textColor: 'black',
            icon: 'info',
            message: "Der Raumplan wurde erfolgreich gespeichert."
          })
      } else {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'info',
          message: "Das Speichern des Raumplans ist fehlgeschlagen!"
        })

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