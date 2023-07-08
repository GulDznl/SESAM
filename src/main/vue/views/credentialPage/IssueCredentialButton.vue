<template>
  <div @click="goToIssuerPage">

    <!-- text look -->
    <q-btn v-if="look == 'text'" flat color="black">Ausstellen</q-btn>

    <!-- icon  -->
    <q-btn v-else-if="look == 'icon'"
           round
           :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
           style="margin-left: 5px" icon="person_add_alt">
      <q-tooltip>
      Dieses Credential ausstellen
      </q-tooltip>
    </q-btn>
  </div>


</template>

<script>
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
export default {
  name: "IssueCredentialButton",
  props: {
    look: {
      type: String,
      required: true
    },

    credentialID: {
      type: Number,
      required: true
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
  methods: {
    goToIssuerPage() {
      this.$router.push({ path: "/publisher", query: { selectedCredentialID: this.credentialID } });
    }
  }
}
</script>

<style scoped>

</style>