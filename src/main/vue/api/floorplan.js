import axios from "axios";

export default {
    addRoom(room)  {
        return axios.post('/api/addRoom', room);
    },
    getBuildings() {
        return axios.get("/api/buildings")
    }
}