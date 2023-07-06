<template>
  <q-card class="my-card absolute-center" id="error" >
    <q-card-section id="wrapper">
        <q-icon name="lock" size="50px"></q-icon>
        <h2 class="q-mb-none q-ml-sm">Kein Zugang</h2>
      <p>Sie besitzen leider nicht die nötige Berechtigung um diese Seite zu sehen</p>
      <q-btn
          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
          @click="$router.push('/')"
          label="Zurück zur Startseite"></q-btn>
    </q-card-section>
  </q-card>
</template>


<script>
import {useDesignStore} from "@/main/vue/stores/corporateDesign";

export default {
  name: "NoAccess",

  setup(){
    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return{designStore, fontColor, foregroundColor}
  }
}
</script>


<style>

h2{
  font-size: 3em;
  color: $negative;
}
#error{
  width: 750px;
}
#wrapper{
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  font-size: 1.25em;
  gap: 1em;
}

</style>