import axios from 'axios'; //<1>
const config = { headers: {'Content-Type': 'application/json'} };

export default {

    send(email) {
        return axios.post('/api/forgot_password', email, config); //<2>
    }
}