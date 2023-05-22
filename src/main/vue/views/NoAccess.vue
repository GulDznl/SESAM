<template>
  <q-card class="my-card absolute-center" id="error" >
    <q-card-section id="wrapper">
        <q-icon name="lock" size="50px"></q-icon>
        <h2 class="q-mb-none q-ml-sm">Kein Zugang</h2>
      <p>Sie besitzten leider nicht die nötige Berechtigung um diese Seite zu sehen</p>
      <q-btn color="primary" @click="$router.push('/')" label="Zurück zur Startseite">
      </q-btn>
    </q-card-section>
  </q-card>
</template>


<script>

export default {
  name: "NoAccess",

  setup(){
    return{

    }
  }
}
</script>


<style>

h1{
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