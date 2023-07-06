import axios from 'axios';

export default {
    // Macht GET-Aufruf auf /api/design und gibt das Ergebnis zurück.
    list() {
        return axios.get('/api/design');
    },
    // Macht GET-Aufruf auf /api/design/${companyName} und gibt das Ergebnis zurück.
    get(companyName) {
        return axios.get('/api/design/${companyName}');
    }
}