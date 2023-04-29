<template>
  <p>Schema Info Seite</p>
  <p>{{scheme}}</p>
<!--  <ul>-->
<!--    <li v-for="attribute in credentialSchemeStore" :key="attribute.id">{{ attribute.name }}</li>-->

<!--  </ul>-->
</template>

<script>
import credentialScheme from "@/main/vue/api/credentialScheme";
import {useCredentialStore} from "../../stores/credentials";
import {useCredentialSchemeStore} from "@/main/vue/stores/credentialSchemes";

export default {
  name: "SchemeInfo",
  props: {
    scheme:{type: Number}
  },
  setup(props) {
    const credentialSchemeStore = useCredentialSchemeStore()
    credentialSchemeStore.requestCredentialScheme(props.scheme)

    return {credentialSchemeStore}

  }
}
</script>

<style scoped>

</style>