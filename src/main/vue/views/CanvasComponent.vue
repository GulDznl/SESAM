<template>
  <div>
    <canvas ref="canvasElement"></canvas>
    <button @click="addRoom">Raum hinzufügen</button>
    <button @click="addOpenRoom">Öffentlichen Raum hinzufügen</button>
    <button @click="saveCanvasState">Speichern</button>
  </div>
</template>

<script>
import { fabric } from 'fabric';
import axios from 'axios';

export default {
  data() {
    return {
      canvas: null,
    };
  },
  mounted() {
    // create canvas
    this.canvas = new fabric.Canvas(this.$refs.canvasElement, {
      height: 550,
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
    // Save canvas state to database
    saveCanvasState() {
      const canvasState = this.canvas.toJSON();
      axios.post('/api/canvas/state', canvasState)
          .then(response => {
            console.log('Canvas state saved');
          })
          .catch(error => {
            console.error('Could not save canvas state: ', error);
          });
    },
  },
};
</script>

<style scoped>
canvas {
  border: 1px solid black;
}
</style>