<template>
  <canvas ref="canvasElement"></canvas>
</template>

<script>
import {fabric} from "fabric";

export default {
  name: "CanvasComponentDisplay.vue",
  // the props list, holds the properties from the parent component
  props: ['selectedFloorProp'],
  data() {
    return {
      selectedFloorId: null,
      canvas: null,
      canvasObject: null,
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
    clearCanvasStateAndObject() {
      this.canvas.clear();
      this.canvasObject = null;
    },
    showDetails(objects) {
      const texts = objects
          .filter(object => object.type === 'i-text') // Select only i-text objects
          .map(textObject => textObject.text); // Map to their text contents

      alert(texts.join(', '));

      // Display the notification
      this.$q.notify({
        position: "center",
        color: 'white',
        textColor: 'black',
        icon: 'info',
        message: texts.join(', ')
      });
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

        this.canvasObject = data;

        if (this.canvasObject.jsonState != null) {
          // Load the saved canvas state
          this.canvas.loadFromJSON(this.canvasObject.jsonState, () => {
            // set every object not editable but selectable for the user
            this.canvas.forEachObject((object) => { // <-- Notice the arrow function here
              object.set('selectable', true);
              object.set('lockMovementX', true);
              object.set('lockMovementY', true);
              object.set('hasControls', false);
              object.set('hoverCursor', 'pointer'); // Change the cursor when hovering over the object
              object.set('moveCursor', 'pointer'); // Change the cursor when moving the object

              // the rooms are clustered into groups
              // when the user clicks on a room show the details of it
              if (object.type === 'group') {
                object.on('mousedown', () => {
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
                hasControls: false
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