import axios from 'axios';

export default {
    list() {
        return axios.get('/api/credentials');
    },
    get(id) {
        return axios.get('/api/credentials/' + id);
    },
    save(credential, attributes, scheme, description, requirements){
        let credentialCmd = {name: credential, attributes: attributes, scheme:scheme ,description: description,requirements: requirements}
        return axios.post('/api/newCredential', credentialCmd);
    },
    getIssuers(id){
        return axios.get('/api/credentials/'+id+'/issuers');
    }
}
