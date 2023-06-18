import axios from 'axios';

export default {
    list() {
        return axios.get('/api/todos');
    },
    get(id) {
        return axios.get('/api/todos/' + id);
    }
    delete(id) {
        return axios.get('/api/todos/delete/' + id);
    }
}
