<template>
  <p>Schema Info Seite</p>
  <p>{{scheme}}</p>
  <ul>
    <li v-for="attribute in credentialStore" :key="attribute.id">{{ attribute.name }}</li>

  </ul>
</template>

<script>
import credentialScheme from "@/main/vue/api/credentialScheme";
import {useCredentialStore} from "../../stores/credentials";
//import {useCredentialSchemeStore} from "@/main/vue/stores/credentialSchemes";

export default {
  name: "SchemeInfo",
  props: {
    scheme:{type: Number}
  },
  setup(props) {
    const credentialStore = useCredentialStore()
    credentialStore.requestCredential(props.scheme)

    return {credentialStore}
  }
}
</script>

<style scoped>

</style>