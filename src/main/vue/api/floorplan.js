import axios from "axios";

export default {
    addRoom(room)  {
        return axios.post('/api/addRoom', room);
    },
    addDoorToRoom(room)  {
        return axios.post('/api/addDoorToRoom', room);
    },
    getBuildings() {
        return axios.get("/api/buildings")
    }
}