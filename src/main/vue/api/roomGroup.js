import axios from 'axios';

export default {
    list() {
        return axios.get('/api/groups');
    },
    get(id) {
        return axios.get('/api/groups/' + id);
    },
    save(name) {
        return axios.post('/api/newGroup', name);
    },
    update(group, indices) {
        return axios.put('/api/groups/' + group, indices)
    }
}