import axios from 'axios';

export default {
    list() {
        return axios.get('/api/credentials');
    },
    get(id) {
        return axios.get('/api/credentials/' + id);
    }
}
