<template>
<q-scroll-area style = "height: 85vh; width: 40vw; border: 1px solid gray">
  <q-list>
   <q-item v-for="i in nbuttons">
     <q-card>
       <q-card-section>
         Credential
       </q-card-section>
     </q-card>
   </q-item>
  </q-list>
</q-scroll-area>
</template>

<script>
export default {
  name: "Credentials",

  data() {
    return {
      nbuttons: 20
    }
  },
}
</script>

<style scoped>

</style>