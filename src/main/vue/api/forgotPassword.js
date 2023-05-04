import axios from 'axios'; //<1>

export default {
    send(email) {
        return axios.post('/api/forgot_password', email); //<2>
    }
}