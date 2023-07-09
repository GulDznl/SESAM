<template>
  <!-- if the credential list is empty -->
  <div v-if="credentialStore.credentials.length === 0" style="text-align: center; background-color: #f36363">
    Keine Credentials gefunden
  </div>

  <!--  &lt;!&ndash; else &ndash;&gt;-->
  <div v-else>
    <div class="row">
      <div style="display: inline">


        <q-scroll-area style="height: 85vh; width: 25vw">
          <div class="q-pa-md" style="max-width: 25vw">
            <q-list bordered padding class="rounded-borders">
              <q-item
                  clickable
                  v-ripple
                  :active="link === 'all'"
                  @click="link = 'all',credentialMappingStore.setSelectedMapping(null)"
                  active-class="my-menu-link"
              >

                <q-item-section>Alle Credentials</q-item-section>
              </q-item>
              <q-item v-for="credentialM in credentialMappingStore.credentialMappings"
                      clickable
                      v-ripple
                      :active="link === credentialM.id"
                      @click="link = credentialM.id ,credentialMappingStore.setSelectedMapping(credentialM)"
                      active-class="my-menu-link"
              >

                <q-item-section>{{ credentialM.name }}</q-item-section>

              </q-item>

              <q-page-sticky v-if="userRoles&&userRoles.isAdmin">

                <q-btn v-if="userStore.admin" fab icon="add" @click="addMappingPrompt" />

              </q-page-sticky>

            </q-list>

          </div>
        </q-scroll-area>

      </div>

      <div v-if="credentialMappingStore.selectedMapping == null">
        <div style="display: inline">
          <q-scroll-area style="height: 85vh; width: 25vw">
            <q-list>
              <q-item v-for="credential in credentialStore.credentials">
                <q-card
                    v-if="credentialStore.selectedCredential != null && credentialStore.selectedCredential.id === credential.id"
                    class="full-width" style="background-color: #e5e5e5; height: 70px"
                    @click="credentialStore.credentialClickedHandler(credential.id)">
                  <CredentialQCardContent :credential="credential" :store="credentialStore" :show-issuer-button="userStore.authenticated && credentialStore.isIssuable(credential.id)"/>
                </q-card>
                <q-card v-else class="full-width" style="height: 70px"
                        @click="credentialStore.credentialClickedHandler(credential.id)">
                  <CredentialQCardContent :credential="credential" :store="credentialStore" :show-issuer-button="userStore.authenticated && credentialStore.isIssuable(credential.id)"/>
                </q-card>
              </q-item>
            </q-list>
          </q-scroll-area>
        </div>
      </div>
      <div v-else>
        <div style="display: inline">
          <q-scroll-area style="height: 85vh; width: 25vw">
            <q-list>
              <q-item v-for="credential in credentialMappingStore.selectedMapping.credentials">
                <q-card
                    v-if="credentialStore.selectedCredential != null && credentialStore.selectedCredential.id === credential.id"
                    class="full-width" style="background-color: #e5e5e5; height: 70px"
                    @click="credentialStore.credentialClickedHandler(credential.id)">
                  <CredentialQCardContent :credential="credential" :store="credentialStore" :show-issuer-button="userStore.authenticated && credentialStore.isIssuable(credential.id)"/>
                </q-card>
                <q-card v-else class="full-width" style="height: 70px"
                        @click="credentialStore.credentialClickedHandler(credential.id)">
                  <CredentialQCardContent :credential="credential" :store="credentialStore" :show-issuer-button="userStore.authenticated && credentialStore.isIssuable(credential.id)"/>
                </q-card>

              </q-item>
              <q-page-sticky v-if="userRoles&&userRoles.isAdmin">
                <q-btn v-if="userStore.admin"
                       fab
                       icon="add"
                       :style="{ backgroundColor: foregroundColor, color:'#ffffff' }"
                       @click="prepareAddCredToMapList"/>
              </q-page-sticky>
            </q-list>

          </q-scroll-area>
        </div>

      </div>

      <q-dialog v-model="showCredAddMapping">
        <div class="row-sm">
          <div>
            <q-list>
              <q-item v-for="credential in credentialsForMapping">
                <q-card class="full-width">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div>
                        <q-checkbox v-model="credential.bool"
                                    :style="{ backgroundColor: foregroundColor, color:'#ffffff' }"/>
                        {{ credential.name }}


                      </div>

                    </div>
                  </q-card-section>
                </q-card>

              </q-item>

            </q-list>
          </div>
        </div>
        <div>
          <!--        </q-scroll-area>-->
          <q-card-actions align="right">
            <q-btn label="Abbrechen"
                   :style="{ backgroundColor: foregroundColor, color:'#ffffff' }"
                   v-close-popup/>
            <q-btn label="Bestätigen"
                   :style="{ backgroundColor: foregroundColor, color:'#ffffff' }"
                   @click="addCredentialToMapping" v-close-popup/>
          </q-card-actions>
        </div>
      </q-dialog>


      <div class="col">

        <div v-if="credentialStore.selectedCredential != null">
          <q-card class="full-width">
            <q-card-section>
              <div class="text-h6">{{ credentialStore.selectedCredential.name }}</div>
            </q-card-section>

            <q-card-section>
              {{ credentialStore.selectedCredential.description }}
            </q-card-section>
            <q-card-section v-if="credentialStore.credentialIssuers[credentialStore.selectedCredential.id]!=undefined &&credentialStore.credentialIssuers[credentialStore.selectedCredential.id].length != 0">
              Herausgeber:

              <ul>
              <li v-for="issuer in credentialStore.credentialIssuers[credentialStore.selectedCredential.id]" :key="issuer.username">
                <b>{{ issuer.firstname + " " + issuer.lastname  }}</b>
                <br>
                {{issuer.issuerBuilding + ", Etage " + issuer.issuerFloor + ", Raum " + issuer.issuerRoomNumber}}
                <br>
                <q-icon name="call"></q-icon>
                <a href="'tel:'+issuer.phoneNumber" style="color: black">{{ issuer.phoneNumber }}</a>
              </li>
              </ul>
            </q-card-section>
            <q-card-section v-else style="color: darkred">Für dieses Credential ist noch kein Herausgeber angegeben.

            </q-card-section>


            <q-card-actions>
              <div>

              <IssueCredentialButton
                  look = "text"
                  :credential-i-d = "credentialStore.selectedCredential.id"
                  v-if="userStore.authenticated && credentialStore.isIssuable(credentialStore.selectedCredential.id) "></IssueCredentialButton>
              <div v-else-if="userStore.authenticated && userRoles && userRoles.isIssuer" style="text-align: center">

                <div v-if="[...requestedIssuerPermissions].some(credential => credential.id === credentialStore.selectedCredential.id)" style="color: orange">
                  <q-icon class="material-symbols-outlined" name="hourglass_top" style="color:orange"/>

                  Sie haben die Herausgabe dieses Credentials angefragt.
                </div>
                <div v-else style="color: darkred">
                  Sie haben keine Ausstellberechtigung für dieses Credential.
                  <q-btn @click="updateRequestedCredentials(credentialStore.selectedCredential)">Anfragen</q-btn>
                </div>

              </div>
              <br>
              <div>
              <q-btn
                  v-if="userRoles&&userRoles.isAdmin&&(credentialStore.selectedCredential.intern===true)&&userStore.admin"
                  @click="toggleShowIssuerManagement">Herausgeber verwalten</q-btn>
              </div>
              </div>
            </q-card-actions>
          </q-card>

        </div>
        <div v-else>Klicken Sie auf ein Credential, um weitere Informationen anzuzeigen</div>
        <br>
        <div>
          <q-card v-if="this.showIssuerManagement">

              <q-input outlined type="" v-model="addIssuerInput" placeholder="Username">
              </q-input>
            <br>
            <q-btn
                @click="addIssuerToCredential(this.addIssuerInput,this.credentialStore.selectedCredential.id)"
                :style="{ backgroundColor: foregroundColor, color:'#ffffff' }">Hinzufügen</q-btn>

          </q-card>
        </div>

      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../../stores/credentials";
import {useCredentialMappingStore} from "../../stores/credentialMappings";
import {useQuasar} from 'quasar'
import {ref} from "vue";
import CredentialQCardContent from "./CredentialQCardContent.vue";
import IssueCredentialButton from "./IssueCredentialButton.vue";

import {useUserStore} from "@/main/vue/stores/users";

import {getUserRoles} from "../../util/userdata"
import api from "../../api";
import axios from "axios";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";


export default {
  name: "Credentials",
  components: {

    CredentialQCardContent,

    IssueCredentialButton

  },


  data() {
    return {
      //  selectedCredentialMapping: ref(null),
      credentialsForMapping: [],
      userRoles: null,
      showIssuerManagement: false,
      addIssuerInput: '',
      requestedIssuerPermissions: [],
    }
  },
  async created() {
    this.userRoles = await getUserRoles()
  },

  async mounted() {
    await this.userStore.loadUser(this.userStore.profildata.username)
    this.requestedIssuerPermissions  = this.userStore.profildata.requestedCredentials

  },

  setup() {
    const $q = useQuasar();
    const userStore = useUserStore();
    const credentialStore = useCredentialStore();
    const credentialMappingStore = useCredentialMappingStore()
    credentialStore.requestCredentials();
    credentialMappingStore.requestCredentialMappings()


    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })




    return {credentialStore, credentialMappingStore, $q, showCredAddMapping: ref(false), link: ref('all'),
      userStore, designStore, fontColor, foregroundColor}
  },
  methods: {


    async updateRequestedCredentials(credential) {
      this.userStore.loadUser(this.userStore.profildata.username)
      console.log("credentials updated")
      const config = {headers: {'Content-Type': 'application/json'}};
      this.userStore.profildata["requestedCredentials"].push(credential)
      await axios.post("api/profile/requestCredential", this.userStore.profildata, config)
      this.requestedIssuerPermissions.push(credential)


    },


    addIssuerToCredential(username,credentialId) {
      this.addIssuerInput = ''
      console.log("add "+username+" to "+credentialId)
      this.requestAddIssuerToCredential(username,credentialId).then(()=>{
        this.credentialStore.loadCredentialIssuers(credentialId)
      })
    },

    toggleShowIssuerManagement() {
      this.showIssuerManagement = !this.showIssuerManagement
    },
    requestAddIssuerToCredential(username,credentialId) {
      return new Promise((resolve, reject) => {
        api.users.addCredential(username, credentialId).then(res => {
        resolve()
     }).catch(() => {
      reject()
      })
    })
    },

    addMappingPrompt() {
      this.$q.dialog({
        title: 'Neue Gruppierung:',
        prompt: {
          model: '',
          type: 'text',
          required: true
        },
        cancel: true,
        persistent: true
      }).onOk(data => {
        this.credentialMappingStore.addCredentialMapping(data).then(this.credentialMappingStore.requestCredentialMappings)
      })
    },
    addCredentialToMapping() {
      let indexArray = []
      let length = this.credentialsForMapping.length
      for (let i = 0; i < length; i++) {
        if (this.credentialsForMapping[i].bool === true) {
          indexArray.push(this.credentialsForMapping[i].id)
        }
      }
      this.credentialMappingStore.requestUpdateCredentials(indexArray).then().catch()
      this.credentialsForMapping = [];
    },
    prepareAddCredToMapList() {
      this.credentialsForMapping = this.credentialStore.credentials.map(function (x) {
        return {id: x.id, name: x.name, bool: false}
      })

      let length = this.credentialMappingStore.selectedMapping.credentials.length
      for (let i = 0; i < length; i++) {
        //  console.log(this.credentialMappingStore.selectedMapping.credentials[i].name)
        this.credentialsForMapping.find(cred => cred.id === this.credentialMappingStore.selectedMapping.credentials[i].id).bool = true
      }
      this.showCredAddMapping = true
    }
  }
}

</script>

<style lang="sass">
.my-menu-link
  color: white
  background: lightgray
</style>

