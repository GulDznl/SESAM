import axios from 'axios';

export default {
    list() {
        return axios.get('/api/credentials');
    },
    get(id) {
        return axios.get('/api/credentials/' + id);
    },
    save(credential){
        let credentialCmd = {id:credential.id,name: credential.name, attributes: credential.attributes}
        return axios.post('/api/credentials', credentialCmd);
    }
}
