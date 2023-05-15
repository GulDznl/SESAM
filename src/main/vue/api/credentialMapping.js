import axios from 'axios';

export default {
    list() {
        return axios.get('/api/mappings');
    },
    get(id) {
        return axios.get('/api/mappings/' + id);
    },
    save(mapping){
        let credentialMappingCmd = {title: mapping}
       // console.log(credentialMappingCmd);
        return axios.post('/api/newMapping', credentialMappingCmd);
    },
    update(mapping, indices){
        return axios.put('/api/mappings/' + mapping,indices)
    }
}
