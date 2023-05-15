import axios from 'axios';

export default {
    login(username, password) { //<1>
        const credentials = new URLSearchParams();
        credentials.append('username', username);
        credentials.append('password', password);
        return axios.post('/api/authenticate', credentials); //<2>
    },
    // Macht GET-Aufruf auf /api/users und gibt das Ergebnis zurück.
    list() {
        return axios.get('/api/users');
    },
    adminList() {
        return axios.get('/api/admins');
    },
    issuerList() {
        return axios.get('/api/issuers');
    },
    editorList() {
        return axios.get('/api/editors');
    }
}