<template>
  <q-scroll-area style="height: 85vh; width: 25vw">
    <div class="q-pa-md" style="max-width: 250px">
      <q-list bordered padding class="rounded-borders text-primary">
        <q-item v-for="group in groupStore.roomGroups"
            clickable
            v-ripple
            :active="link === group.id"
            @click="link = group.id"
            active-class="my-menu-link"
        >
          <q-item-section>{{ group.name }}</q-item-section>
        </q-item>
      </q-list>
    </div>
    <q-page-sticky>

      <q-btn fab icon="add" color="primary" @click="newGroupPrompt" />

    </q-page-sticky>
  </q-scroll-area>

</template>

<script>
import {useRoomGroupStore} from "@/main/vue/stores/roomGroup";
import {useQuasar} from "quasar";
import { ref } from 'vue';


export default {
  name: "Roomgroups",
  data() {
    return {
      roomsForGroup: [],
      link: ref(null)

    }
  },
  setup() {

    const $q = useQuasar();
    const groupStore = useRoomGroupStore();

    groupStore.requestRoomGroups();


    return {groupStore, $q}
  },
  methods: {
    newGroupPrompt() {
      this.$q.dialog({
        title: 'Neue Gruppierung:',
        prompt: {
          model: '',
          type: 'text',
          required: true
        },
        cancel: true,
        persistent: true
      }).onOk(data => {
        this.groupStore.addNewRoomGroup(data).then(this.groupStore.requestRoomGroups)
      })
    },
    changeRoomsOfGroup() {
      let indexArray = []
      let length = this.roomsForGroup.length
      for (let i = 0; i < length; i++) {
        if (this.roomsForGroup[i].bool === true) {
          indexArray.push(this.roomsForGroup[i].id)
        }
      }
      this.groupStore.requestUpdateRooms(indexArray).then().catch()
      this.credentialsForMapping = [];
     }//,
    // preparenewGroupPrompt() {
    //   this.croomsForGroup = this.roomStore.credentials.map(function (x) {
    //     return {id: x.id, name: x.name, bool: false}
    //   })
    //
    //   let length = this.credentialMappingStore.selectedMapping.credentials.length
    //   for (let i = 0; i < length; i++) {
    //     //  console.log(this.credentialMappingStore.selectedMapping.credentials[i].name)
    //     this.credentialsForMapping.find(cred => cred.id === this.credentialMappingStore.selectedMapping.credentials[i].id).bool = true
    //   }
    //   this.showCredAddMapping = true
    // }
  }
}
</script>

<style lang="sass">
.my-menu-link
  color: white
  background: lightgray
</style>