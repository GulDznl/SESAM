import axios from "axios";

export default {
    addRoom(room) {
        return axios.post('/api/addRoom', room);
    }
}