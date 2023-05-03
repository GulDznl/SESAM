import { createApp } from 'vue'
import { createPinia } from 'pinia'
import { Quasar } from 'quasar'
import quasarUserOptions from './quasar-user-options'

import App from './App.vue'
import router from './router'

// import store from "./stores";

import 'quasar/src/css/index.sass'
import '@quasar/extras/material-icons/material-icons.css'
import nodemailer from "nodemailer";

const app = createApp(App)

//Konfiguration des Ports, um Emails am Maildev Server zu erreichen.
process.env.NODE_TLS_REJECT_UNAUTHORIZED = "0";
const transport = nodemailer.createTransport({
    port: 1025,
    // other settings...
});


app.use(createPinia())
app.use(router)
app.use(Quasar, quasarUserOptions)
// app.use(store)

app.mount('#app')
