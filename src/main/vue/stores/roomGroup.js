import {defineStore} from 'pinia'
import {ref} from 'vue'
import api from '../api'

export const useRoomGroupStore = defineStore('roomGroups', () => {
    const roomGroups = ref([])
    const selectedGroup = ref(null)
    const rooms = ref([])
    //const groupsInSelectedBuilding = ref([])

    function addNewRoomGroup(name,buildingID) {
        return new Promise((resolve, reject) => {
            api.roomGroup.save(name,buildingID).then(res => {
                roomGroups.value.push(res.data)
                resolve()
            }).catch(() => {
                reject()
            })
        })

    }

    function setSelectedGroup(group) {
        selectedGroup.value = group
        //  console.log("ausgewählt: "+selectedMapping.value.name+" id: "+selectedMapping.value.id)
    }

    function requestUpdateRooms(roomIDs) {
        return new Promise((resolve, reject) => {
            api.roomGroup.update(selectedGroup.value.id, roomIDs).then(res => {
                let index = roomGroups.value.indexOf(roomGroups.value.find(room => room.id === selectedGroup.value.id))
                roomGroups.value[index] = res.data;
                selectedGroup.value = res.data;
                //  updateMappingInStore(mappingID, res.data())
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    function requestRoomGroup(id) {
        return new Promise((resolve, reject) => {
            api.roomGroup.get(id).then(res => {
                roomGroups.value = res.data
                resolve()
            }).catch(() => {
                roomGroups.value = []
                reject()
            })
        })

    }


    function requestRoomGroups(id) {
        return new Promise((resolve, reject) => {
            api.roomGroup.listInBuilding(id).then(res => {
                roomGroups.value = res.data
                resolve()
            }).catch(() => {
                roomGroups.value = []
                reject()
            })
        })
    }

    function requestAllRoomsInBuilding(id){
        return new Promise((resolve, reject) => {
            api.roomGroup.getAllRoomsInBuilding(id).then(res => {
                rooms.value = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }


    return {
        selectedGroup,
        rooms,
        setSelectedGroup,
        roomGroups,
        requestUpdateRooms,
        addNewRoomGroup,
        requestRoomGroups,
        requestRoomGroup,
        requestAllRoomsInBuilding
    }
})
