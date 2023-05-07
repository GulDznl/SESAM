import axios from 'axios';

export default {
    list() {
        return axios.get('/api/mappings');
    },
    get(id) {
        return axios.get('/api/mappings/' + id);
    }
}
