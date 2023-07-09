import axios from 'axios';

export default {


    unlock(username) {
    let userCmd = {username: username};
    return axios.put('/api/users/unlock/' + userCmd.username);
    },
    reject(username) {
        let userCmd = {username: username};
        return axios.put('/api/users/reject/' + userCmd.username);
    },
    acceptIssuerRequest(username,credentialId) {
        return axios.put('/api/users/'+username+'/acceptIssuerRequest/'+credentialId );
    },

    rejectIssuerRequest(username,credentialId) {
        return axios.put('/api/users/'+username+'/rejectIssuerRequest/'+credentialId );
    },
    addCredential(username,credentialId) {
        return axios.put('/api/users/'+username+'/addCredential/'+credentialId);

    }
}
