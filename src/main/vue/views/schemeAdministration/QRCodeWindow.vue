<template>
  <div class="qrcode-window">
    <vue-qrcode v-bind:value="credentialString" />
  </div>
</template>

<script>
import VueQrcode from 'vue-qrcode'

export default {
  name: 'QRCodeWindow',
  props: ['credentialString'],
  components:{
    VueQrcode
  }
};
</script>

<style>
.qrcode-window {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
}
</style>
