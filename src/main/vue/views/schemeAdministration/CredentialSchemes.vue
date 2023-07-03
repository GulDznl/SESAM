<template>
      <div class="row">
  <div style="display: inline">

    <div class="col">
      <q-scroll-area style="height: 85vh; width: 25vw">
        <div class="q-pa-md" style="max-width: 25vw">
          <q-list bordered padding class="rounded-borders">
            <q-item v-for="credentialScheme in credentialSchemeStore.credentialSchemes"
                    clickable
                    v-ripple
                    :active="selectedCredentialScheme === credentialScheme"
                    @click="selectedCredentialScheme = credentialScheme, onClickScheme()"
                    active-class="my-menu-link"
            >

              <q-item-section>{{ credentialScheme.name }}</q-item-section>

            </q-item>
          </q-list>
        </div>
      </q-scroll-area>
</div>

    <div class="col">
    <q-scroll-area v-if="selectedCredentialScheme" style="height: 85vh; width: 65vw">
      <q-card>
        <q-card-section>
          <div class="row items-center">
            <div class="col">Name des neuen Credentials:</div>
            <div class="col">
              <q-input v-model="name" dense></q-input>
            </div>
          </div>
        </q-card-section>
      </q-card>

      <q-card>
        <q-card-section>
          <div class="row items-center">
            <div class="col">Beschreibung:</div>
            <div class="col">
              <q-input v-model="description" dense></q-input>
            </div>
          </div>
        </q-card-section>
      </q-card>

      <div v-for=" list in inputAttributes">
        <q-card>
          <q-card-section>
            <div class="row items-center">
              <div class="col">{{ list.attribute.clientRepresentation }}</div>
              <div class="col">

                <div v-if="'LocalDate' == list.attribute.dataType">
                  <q-input :id="list.attribute.id" v-model="list.value" type="date"/>
                </div>
                <div v-else>
                  <q-input :id="list.attribute.id" v-model="list.value" type="text"/>
                </div>
              </div>
            </div>
          </q-card-section>
        </q-card>
      </div>

      <q-card>
        <q-card-section>
          <div class="row items-center">
            <div class="col">Hinzufügen von benötigten Vorraussetzungen zum erwerben des Credentials</div>
            <div class="col">
              <q-btn fab icon="add" @click="addRequPrompt"/>
            </div>
          </div>
        </q-card-section>
      </q-card>
      <div v-for=" requirement in requirements">
        <q-card>
          <q-card-section>
            <div class="row">
            <div class="col">{{ requirement }}</div>
            <div class="col items-end">
              <q-btn fab icon="delete" @click="requirements.splice(requirements.indexOf(requirement),1) "/>
            </div>
            </div>
          </q-card-section>
        </q-card>
      </div>


      <q-btn unelevated rounded @click="createCredential" color="primary">Neue
        Credential-Definition erstellen
      </q-btn>
    </q-scroll-area>
    </div>
  </div>
    </div>
</template>


<script>
import {useCredentialSchemeStore} from "../../stores/credentialSchemes";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import router from "@/main/vue/router";

export default {
  name: "CredentialSchemes",
  data() {
    return {
      selectedCredentialScheme: null,
      inputAttributes: ref([]),
      requirements: ["test", "test2"],
      description: "",
      name: ""
    };
  },
  methods: {
    async createCredential() {
      this.requirements.push("requ1")
      this.requirements.push("requ2")
      this.description = "Hier eine Beschreibung"
      console.log(this.inputAttributes)
      const finalAttList = [];
      let i = 1;
      for (const att of this.inputAttributes) {
        const newAtt = {
          name: att.attribute.name,
          clientRepresentation: att.attribute.clientRepresentation,
          dataType: att.attribute.dataType,
          credentialAttributeValue: att.value
        }
        finalAttList.push(newAtt);
        i = i + 1;
      }
      // console.log("Aus vue: ")
      // console.log("name: "+this.name)
      // console.log("beschr: "+this.description)
      // console.log("att: "+finalAttList)
      // console.log("requ: "+this.requirements)
      this.credentialStore.requestSaveCredential(this.name, finalAttList, this.selectedCredentialScheme, this.description, this.requirements).then(r => {
      })
    },
    async addRequPrompt() {
      this.$q.dialog({
        title: 'Neue Vorraussetzung:',
        prompt: {
          model: '',
          type: 'text',
          required: true
        },
        cancel: true,
        persistent: true
      }).onOk(data => {
        this.requirements.push(data)
      })
    },
    onClickScheme() {
      this.inputAttributes = this.selectedCredentialScheme.credentialSchemeAttributes.map(function (x) {
        return {attribute: x, value: null}
      })
      console.log("Hii")
      console.log(this.inputAttributes)
    }
  },
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    const credentialStore = useCredentialStore()
    const userStore = useUserStore()
    credentialSchemeStore.requestCredentialSchemes()

    return {credentialSchemeStore, credentialStore, userStore}
  },
  created() {
    if (!this.userStore.admin) {
      router.push("/no_access");
    }
  }
}
</script>

<style scoped>
.right-area-container {
  position: relative;
  width: 65vw;
  height: 85vh;
  overflow-y: scroll;
  text-align: center
}

.my-menu-link {
  color: white;
  background: lightgray;
}
</style>
