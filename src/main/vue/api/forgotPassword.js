import axios from 'axios'; //<1>
const config = { headers: {'Content-Type': 'application/json'} };

export default {

    send(email) {
        return axios.post('/api/forgot_password', email, config); //<2>
    },

    isValidToken(token) {
        return axios.get('/api/reset_password' + token, config)
    },

    updatePassword(token, password) {
        let forgotPwCmd = {token: token, password: password};
        return axios.post('/api/reset_password', forgotPwCmd, config)
    }
}