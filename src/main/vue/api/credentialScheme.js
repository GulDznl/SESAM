import axios from 'axios';

export default {
    list() {
        return axios.get('/api/schemes');
    },
    get(id) {
        return axios.get('/api/schemes/' + id);
    }
}