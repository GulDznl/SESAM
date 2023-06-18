import axios from "axios";

export default {
    addRoom(room)  {
        return axios.post('/api/addRoom', room);
    },
    addDoorToRoom(room)  {
        return axios.post('/api/addDoorToRoom', room);
    },
    deleteDoorFromRoom(room) {
        return axios.post("/api/deleteDoorFromRoom", room)
    },
    getBuildings() {
        return axios.get("/api/buildings")
    },
    getDoorConfig(doorName) {
        const config = {headers: {'Content-Type': 'application/json'}};
        return axios.post("/api/doorConfig", doorName, config)
    },
    getDoorList() {
        return axios.get("/api/doorsDb")
    },
    updateDoor(door) {
        return axios.post("/api/updateDoor", door)
    },

    deleteDoor(door) {
        return axios.post("/api/deleteDoor", door)
    },
    changeRoom(room) {
        return axios.post("/api/changeRoom", room)
    },
    deleteRoom(room) {
        return axios.post("/api/deleteRoom", room)
    }
}