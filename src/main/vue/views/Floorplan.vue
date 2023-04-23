<template>
  <div id="q-app">
    <div class="row">
      <div v-if="!roomview" style="width: 50vw">
        <div> Gebäudeplan hier:</div>
        <div> An</div>
        <div> dieser</div>
        <div> Stelle</div>
        <div> steht</div>
        <div> später</div>
        <div> der</div>
        <div> Gebäudeplan</div>
      </div>
      <div v-else style="width: 50vw">
        <q-list>
          <div> Raum 1</div>
          <div> Raum 2</div>
          <div> Raum 3</div>
          <div> Raum 4</div>
          <div> Raum 5</div>
        </q-list>
      </div>


      <div class="q-pa-md" style="width: 50vw">
        <q-select v-model="model" :options="['Gebäude 1','Gebäude 2']" label="Gebäude" style="width: 300px"/>
        <div v-if="roomview">
          Anzeige: Raumansicht
        </div>
        <dif v-else>
          Anzeige: Gebäudeansicht
        </dif>
        <q-toggle
            v-model="roomview"
        />
      </div>

    </div>
  </div>
</template>

<script>
export default {
  name: "Floorplan",
  setup() {

  },
  data () {
    return {
      roomview: false
    }
  }
}
</script>

<style scoped>

</style>