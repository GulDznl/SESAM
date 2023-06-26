import axios from 'axios';

export default {
    list() {
        return axios.get('/api/credentials');
    },
    get(id) {
        return axios.get('/api/credentials/' + id);
    },
    save(credential, attributes){
        let credentialCmd = {name: credential, attributes: attributes}
        return axios.post('/api/newCredential', credentialCmd);
    },
    getIssuers(id){
        return axios.get('/api/credentials/'+id+'/issuers');
    }
}
