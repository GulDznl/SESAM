<template>
  <div class="row">
      <div style="display: inline">


      <q-scroll-area style="height: 85vh; width: 25vw">
    <div class="q-pa-md" style="max-width: 250px">
      <q-list bordered padding class="rounded-borders text-primary">
        <q-item v-for="group in groupStore.roomGroups"
            clickable
            v-ripple
            :active="link === group.id"
            @click="link = group.id, groupStore.setSelectedGroup(group)"
            active-class="my-menu-link"
        >
          <q-item-section>{{ group.name }}</q-item-section>
        </q-item>
      </q-list>
    </div>
    <q-page-sticky>

      <q-btn
          fab
          icon="add"
          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
          @click="newGroupPrompt" />

    </q-page-sticky>
  </q-scroll-area>
  </div>
<div v-if="groupStore.selectedGroup != null">

  <q-scroll-area style="height: 85vh; width: 25vw">
    <div class="q-pa-md" style="max-width: 250px">
      <q-list>
        <q-item v-for="room in groupStore.selectedGroup.roomList"
                clickable
                @click=""
        >
          <q-item-section>{{ room.name }}</q-item-section>
        </q-item>
      </q-list>
    </div>
    <q-page-sticky>

      <q-btn
          fab
          icon="edit" :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
          @click="editRoomsPrompt" />

    </q-page-sticky>
  </q-scroll-area>

</div>
  </div>
  <q-dialog v-model="showEditGroup">
    <div class="row-sm">
      <div>
        <q-list>
          <!--          </q-item>-->

          <q-item v-for="room in roomsForGroup">
            <q-card class="full-width">
              <q-card-section>
                <div style="display: flex; justify-content: space-between;">
                  <div>
                    <q-checkbox v-model="room.bool" :color="foregroundColor"/>
                    {{ room.name}}


                  </div>

                </div>
              </q-card-section>
            </q-card>

          </q-item>

        </q-list>
      </div>
    </div>
    <div>
      <q-card-actions align="right">
        <q-btn
            label="Abbrechen"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            v-close-popup/>
        <q-btn
            label="Bestätigen"
            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
            @click="changeRoomsOfGroup" v-close-popup/>
      </q-card-actions>
    </div>
  </q-dialog>
</template>

<script>
import {useRoomGroupStore} from "@/main/vue/stores/roomGroup";
import {useQuasar} from "quasar";
import {ref} from 'vue';
import {useRouter} from "vue-router";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";


export default {
  name: "Roomgroups",
  created() {
  //   const stringParameter = this.$router.params;
  //   console.log(this.router);
  //   console.log(this.$router);
  //   console.log(this.router.params.id.toString());
  //   console.log(this.$router.params.id.toString());
  // console.log(stringParameter); // Gibt den übergebenen String aus
  },
  props:['id'],
  data() {
    return {
      buildingID: 1,
      roomsForGroup: [],
      link: ref(null),
      showEditGroup: ref(false)

    }
  },
  mounted(){
    this.groupStore.requestRoomGroups(this.id);
    this.groupStore.requestAllRoomsInBuilding(this.id)

  },

  setup() {

    const $q = useQuasar();
    const router = useRouter();
    const groupStore = useRoomGroupStore();

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return {groupStore, $q,router, designStore, fontColor, foregroundColor}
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
        this.groupStore.addNewRoomGroup(data,this.id).then(this.groupStore.requestRoomGroups(this.id))
      })
    },
    changeRoomsOfGroup() {
      let indexArray = []
      let length = this.roomsForGroup.length
      for (let i = 0; i < length; i++) {
        if (this.roomsForGroup[i].bool === true) {
          indexArray.push(this.roomsForGroup[i].name)
        }
      }
      //console.log(indexArray);
      this.groupStore.requestUpdateRooms(indexArray).then().catch()
      this.credentialsForMapping = [];
     },
    editRoomsPrompt() {
      this.roomsForGroup = this.groupStore.rooms.map(function (x) {
        return {name: x.name, bool: false}
      })

      let length = this.groupStore.selectedGroup.roomList.length
      console.log(length)
      for (let i = 0; i < length; i++) {
        console.log(this.roomsForGroup[i])
       this.roomsForGroup.find(r => r.name === this.groupStore.selectedGroup.roomList[i].name).bool = true
      }
      this.showEditGroup = true
    },
printRommlist(){
  //     let a = this.groupStore.rooms.length
  // for(let i = 0;i<a;i++){
  //  // console.log(this.groupStore.rooms.values()[i]);
  //  // console.log(this.groupStore.rooms.values()[i].roomNumber);
  //  console.log(this.groupStore.rooms[i].number);
  // }
  this.groupStore.rooms.forEach(room => console.log(room) )
}
  }
}
</script>

<style lang="sass">
.my-menu-link
  color: white
  background: lightgray
</style>