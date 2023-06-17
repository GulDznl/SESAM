<script>

import {useQuasar} from "quasar";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import {useRouter} from "vue-router";
import router from "@/main/vue/router";
import credentials from "@/main/vue/views/credentialPage/Credentials.vue";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {useCredentialMappingStore} from "@/main/vue/stores/credentialMappings";

export default {
  name: "Profil",
  computed: {
    credentials() {
      return credentials
    }
  },
  methods: {
    router() {
      return router
    }
  },

  data() {
    return {}
  },


  setup() {
    const $q = useQuasar()
    const router = useRouter()

    const userStore = useUserStore()
    const credentialStore = useCredentialStore();
    credentialStore.requestCredentials();

    const profilData = userStore.profildata



    const statusAdmin = ref(null)
    const statusIssuer = ref(null)
    const statusEditor = ref(null)

    const test = ref(null)

    console.log(profilData)
    console.log(credentialStore.credentials)

    if(userStore.profildata.admin === true) {
      statusAdmin.value = "freigeschaltet"
    }


    if(userStore.profildata.issuer === true) {
      statusIssuer.value = "freigeschaltet"
    }

    if(userStore.profildata.editor === true) {
      statusEditor.value = "freigeschaltet"
    }

    return  {profilData, statusAdmin, statusIssuer, statusEditor, credentialStore}


  }
};

</script>

<template>


  <div class="q-pa-md example-row-equal-width fixed-center" style="border-radius: 5px; width: 100vh; height: 80vh; background-color: #f0f0f0; padding: 20px;">
    <q-card style="width: 100%; height: 77vh">
      <div class="row" style="padding: 10px">
        <!-- Profildaten -->
        <div class="col" style="padding-left: 2px;">
          <q-card-section>
            <div class="text-h4" style="font-weight: bolder">Profildaten</div>
            <q-card-section>
              <q-card style="width: auto;">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Benutzername:</span><span style="padding-left: 10px; font-weight: normal">{{profilData.username}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Vorname:</span><span style="padding-left: 10px; font-weight: normal">{{profilData.firstname}}</span>
                  <q-popup-edit title="Vorname" v-model="profilData.firstname" auto-save v-slot="scope">
                    <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Nachname:</span><span style="padding-left: 10px; font-weight: normal">{{profilData.lastname}}</span>
                  <q-popup-edit title="Nachname" v-model="profilData.lastname" auto-save v-slot="scope">
                    <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Email-Adresse:</span><span style="padding-left: 10px; font-weight: normal">{{profilData.email}}</span>
                  <q-popup-edit title="Email-Adresse" v-model="profilData.email" auto-save v-slot="scope">
                    <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto; cursor: pointer">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Telefonnummer:</span><span style="padding-left: 10px; font-weight: normal">{{profilData.phoneNumber}}</span>
                  <q-popup-edit title="Telefonnummer" v-model="profilData.phoneNumber" auto-save v-slot="scope">
                    <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                  </q-popup-edit>
                </q-card-section>
              </q-card>
              <q-card style="width: auto;">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Büro:</span>
                  <q-card-section >
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Gebäude:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{profilData.issuerBuilding}}</span>
                        <q-popup-edit title="Gebäude" v-model="profilData.issuerBuilding" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                        </q-popup-edit>
                    </span>
                    <br>
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Etage:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{profilData.issuerFloor}}</span>
                      <q-popup-edit title="Etage" v-model="profilData.issuerFloor" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                      </q-popup-edit>
                    </span>
                    <br>
                    <span style="padding-left: 5px; font-weight: bold; cursor: pointer">Raumname:
                      <span style="padding-left: 10px; font-weight: normal; cursor: pointer">{{profilData.issuerRoomNumber}}</span>
                      <q-popup-edit title="Raumname" v-model="profilData.issuerRoomNumber" auto-save v-slot="scope">
                          <q-input v-model="scope.value" dense autofocus counter @keyup.enter="scope.set" />
                      </q-popup-edit>
                    </span>
                  </q-card-section>
                </q-card-section>
              </q-card>
              <q-card-section style="">
                <q-btn label="Speichern" color="primary"/>
                <q-btn style="margin-left: 40px;" label="Verwerfen" @click=""  color="negative"/>
              </q-card-section>
            </q-card-section>
          </q-card-section>
          <!-- Rollen  -->
          <q-card-section>
            <div class="text-h5" style="font-weight: bolder">Rollen</div>
            <q-card-section>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Admin:</span><span style="padding-left: 10px; font-weight: normal">{{statusAdmin}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Herausgeber:</span><span style="padding-left: 10px; font-weight: normal">{{statusIssuer}}</span>
                </q-card-section>
              </q-card>
              <q-card style="width: auto">
                <q-card-section style="font-size: 22px">
                  <span style="padding-left: 5px; font-weight: bold">Bearbeiter:</span><span style="padding-left: 10px; font-weight: normal">{{statusEditor}}</span>
                </q-card-section>
              </q-card>
            </q-card-section>
          </q-card-section>
        </div>



        <div class="col" style="padding-left: 2px">
          <q-card-section>
            <div class="text-h4" style="font-weight: bolder">Credentials</div>

              <!-- Liste von credentials -->
                <q-scroll-area style="height: 67vh; width: auto; padding-top: 8px">
                  <q-list>
                    <q-item :key="credential.name" @click=""  clickable v-for="credential in credentialStore.credentials">
                      <q-card class="full-width">
                        <q-card-section>
                          <div style="display: flex; justify-content: space-between;">
                            <div style="display: flex; align-items: center; font-weight: bold; font-size: 25px">

                              {{ credential.name }}
                            </div>
                            <div style="text-align: right; display: flex" v-on:click.stop>
                              <q-btn
                                  @click=""
                                  round color="primary"
                                  style="margin-left: 5px"
                                  icon="edit">
                                <q-tooltip>
                                  Diesen Raum bearbeiten
                                </q-tooltip>
                              </q-btn>
                              <q-btn
                                  @click=""
                                  round color="primary"
                                  style="margin-left: 5px"
                                  icon="delete">
                                <q-tooltip>
                                  Diesen Raum löschen
                                </q-tooltip>
                              </q-btn>
                            </div>
                          </div>
                        </q-card-section>
                      </q-card>
                    </q-item>
                  </q-list>
                </q-scroll-area>


          </q-card-section>
        </div>
      </div>
    </q-card>

  </div>

</template>

<style scoped>


</style>