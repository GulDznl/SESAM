<template>
    <div class="register-container" style="max-width: 400px">
        <div class="q-gutter-md">
            <q-input outlined v-model="firstName" label="Vorname" type="text"/>
            <q-input outlined v-model="lastName" label="Nachname" type="text"/>
            <q-input outlined v-model="email" label="E-Mail" type="email"/>
            <q-input outlined v-model="password" label="Passwort" type="password"/>
            <q-input outlined v-model="passwordRepeat" label="Passwort wiederholen" type="password"/>
            <div class="row items-center">
                <q-option-group
                        v-model="group"
                        :options="options"
                        color="green"
                        type="checkbox"
                />
                <q-space />
                <q-btn class="align-self-center" size="sm" round color="grey" icon="info" @click="carousel = true"/>
                <q-dialog v-model="carousel">
                    <q-carousel
                            transition-prev="slide-right"
                            transition-next="slide-left"
                            swipeable
                            animated
                            v-model="slide"
                            control-color="primary"
                            navigation-icon="radio_button_unchecked"
                            navigation
                            padding
                            height="200px"
                            class="bg-white shadow-1 rounded-borders"
                    >
                        <q-carousel-slide :name="1" class="column no-wrap flex-center">
                            <q-icon name="edit"
                                    :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                                    size="35px" />
                            <div class="q-mt-md text-center">
                                <b>Bearbeiter</b> <br>
                                Legen den Floorplan an und können Räume hinzufügen und <br>
                                die Liste der erforderlichen Berechtigungen konfigurieren.
                            </div>
                        </q-carousel-slide>
                        <q-carousel-slide :name="2" class="column no-wrap flex-center">
                            <q-icon name="volunteer_activism"
                                    :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                                    size="35px" />
                            <div class="q-mt-md text-center">
                                <b>Herausgeber</b> <br>
                                Können Credentials zu Ihnen zugewiesenen Credential <br>
                                Definitionen herausgeben.
                            </div>
                        </q-carousel-slide>
                        <q-carousel-slide :name="3" class="column no-wrap flex-center">
                            <q-icon name="admin_panel_settings"
                                    :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                                    size="35px" />
                            <div class="q-mt-md text-center">
                                <b>Admin</b> <br>
                                Verwalten die im System vorhandenen Nutzer*innen und bekannte <br>
                                Credential Definition IDs. Des Weiteren können sie die Anwendung <br>
                                bezüglich eines Corporate Designs konfigurieren.
                            </div>
                        </q-carousel-slide>
                    </q-carousel>
                </q-dialog>
            </div>
            <div class="col q-mt-sm">
                <q-btn label="Konto erstellen" @click="register()"
                       :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                       class="row-auto q-ma-xs"></q-btn>
                <q-btn label="Zurück" @click="$router.push('/')"></q-btn>
            </div>
        </div>
    </div>
</template>


<script>
import {ref} from 'vue'
import {useQuasar} from "quasar";
import router from "@/main/vue/router/index";
import axios from "axios";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";

export default {
    setup() {
        const $q = useQuasar()

        const firstName = ref('')
        const lastName = ref('')
        const email = ref('')
        const password = ref('')
        const passwordRepeat = ref('')
        const isAdmin = ref(false)
        const isIssuer = ref(false)
        const isEditor = ref(false)

        const designStore = useDesignStore()

        const fontColor = ref(null)
        const foregroundColor  = ref(null)

        designStore.requestDesigns().then(() => { //<2>
          fontColor.value = designStore.design[0].fontColor //<3>
          foregroundColor.value = designStore.design[0].foregroundColor
        })

        let roles = [];

        let group = ref([])
        let options = [
            {
                label: 'Bearbeiter',
                value: 'op1'
            },
            {
                label: 'Herausgeber',
                value: 'op2'
            },
            {
                label: 'Admin',
                value: 'op3'
            }
        ]


        function register() {
            if (password.value !== passwordRepeat.value) {
                $q.notify({
                    type: 'negative',
                    message: 'Registrierung Fehlgeschlagen',
                    caption: 'Passwörter stimmen nicht überein'
                })
                return;
            }
            if (firstName.value.trim().length === 0 || lastName.value.trim().length === 0 ||
                email.value.trim().length === 0 || password.value.trim().length === 0) {
                $q.notify({
                    type: 'negative',
                    message: 'Registrierung Fehlgeschlagen',
                    caption: 'Bitte füllen Sie alle Felder aus'
                })
                return;
            }
            if (group.value.length === 0) {
                $q.notify({
                    type: 'negative',
                    message: 'Registrierung Fehlgeschlagen',
                    caption: 'Bitte wählen Sie mindestens eine Rolle aus'
                })
                return;
            }

            const newUser = {
                username: email.value.toLowerCase(),
                firstname: firstName.value,
                lastname: lastName.value,
                birthday: 0,
                password: password.value,
                email: email.value.toLowerCase(),
                phoneNumber: 0,
                isAdmin: "false",
                isIssuer: "false",
                isEditor: "false",
                roles: []
            }

            for(let i = 0; i < group.value.length; i++){
                if(group.value[i] === 'op1'){
                    newUser.isEditor = true;
                    newUser.roles.push("EDITOR ?");
                }
                if(group.value[i] === 'op2'){
                    newUser.isIssuer = true;
                    newUser.roles.push("ISSUER ?");
                }
                if(group.value[i] === 'op3'){
                    newUser.isAdmin = true;
                    newUser.roles.push("ADMIN ?");
                }
            }



            return axios.post('/api/users', newUser).then(res => {
                router.go(-1)
            }).catch(() => {
                $q.notify({
                    type: 'negative',
                    message: 'Registrierung Fehlgeschlagen',
                    caption: 'Unerwartete Antwort vom Server'
                })
            });


        }


        return {
            firstName,
            lastName,
            email,
            password,
            passwordRepeat,
            register,
            group,
            options,
            carousel: ref(false),
            slide: ref(1),

            isEditor,
            isIssuer,
            isAdmin,

            designStore, fontColor, foregroundColor
        }
    }
}

</script>

<style>
.register-container {
    max-width: 400px;
    margin: auto;
    padding: 20px;
    background-color: #f0f0f0;
    border: 1px solid #ccc;
    border-radius: 5px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    height: 80vh;
}

.q-dialog .q-carousel {
    height: 100%;
    width: 100%;
}

</style>