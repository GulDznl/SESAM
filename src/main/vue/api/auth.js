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
    // Macht GET-Aufruf auf /api/admins und gibt das Ergebnis zurück.
    adminList() {
        return axios.get('/api/admins');
    },
    // Macht GET-Aufruf auf /api/issuers und gibt das Ergebnis zurück.
    issuerList() {
        return axios.get('/api/issuers');
    },
    // Macht GET-Aufruf auf /api/editors und gibt das Ergebnis zurück.
    editorList() {
        return axios.get('/api/editors');
    },
    // Macht DELETE-Aufruf auf /api/users/username und gibt das Ergebnis zurück.
    deleteUser(username) {
        return axios.delete(`/api/users/${username}`);
    },
    // Macht PUT-Aufruf auf /api/users/username und gibt das Ergebnis zurück.
    updateUser(user) {
        let usersCmd = {firstname: user.firstname,
                        lastname: user.lastname,
                        birthday: user.birthday,
                        password: user.password,
                        email: user.email,
                        phoneNumber: user.phoneNumber,
                        isAdmin: Boolean(user.roleAdmin),
                        isIssuer: Boolean(user.roleIssuer),
                        isEditor: Boolean(user.roleEditor),
                        roleAdmin: user.roleAdmin,
                        roleIssuer: user.roleIssuer,
                        roleEditor: user.roleEditor};

        console.log('usersCmd-updateUser isAdmin:', usersCmd.isAdmin);
        console.log('usersCmd-updateUser isIssuer:', usersCmd.isIssuer);
        console.log('usersCmd-updateUser isEditor:', usersCmd.isEditor);

        return axios.put('/api/users/' + user.username, usersCmd);
    },
    // Macht PUT-Aufruf auf /api/users/username und gibt das Ergebnis zurück.
    activateUser(username) {
        return axios.put('/api/users/' + username + '/activate');
    }

}