<template>
  <!--  <div class="row">-->
  <!--    <div style="display: inline">-->
  <!--      <div>-->
  <!--      <div class="col">-->
  <!--        <q-scroll-area style="height: 85vh; width: 25vw">-->
  <!--          <div class="q-pa-md" style="max-width: 25vw">-->
  <!--            <q-list bordered padding class="rounded-borders">-->
  <!--              <div v-for="credentialScheme in credentialSchemeStore.credentialSchemes">-->
  <!--                <div v-if="credentialScheme.intern === true">-->
  <!--                  <q-item clickable-->
  <!--                          v-ripple-->
  <!--                          :active="selectedCredentialScheme === credentialScheme"-->
  <!--                          @click="selectedCredentialScheme = credentialScheme, onClickScheme()"-->
  <!--                          active-class="my-menu-link"-->
  <!--                  >-->
  <!--                    <q-item-section>{{ credentialScheme.name }}</q-item-section>-->
  <!--                  </q-item>-->
  <!--                </div>-->
  <!--              </div>-->
  <!--            </q-list>-->
  <!--          </div>-->
  <!--        </q-scroll-area>-->
  <!--      </div>-->
  <!--    </div>-->
  <!--    <div>-->
  <!--      <div class="col">-->
  <!--        <q-scroll-area v-if="selectedCredentialScheme" style="height: 85vh; width: 65vw">-->
  <!--          <q-card>-->
  <!--            <q-card-section>-->
  <!--              <div class="row items-center">-->
  <!--                <div class="col">Name des neuen Credentials:</div>-->
  <!--                <div class="col">-->
  <!--                  <q-input v-model="name" dense></q-input>-->
  <!--                </div>-->
  <!--              </div>-->
  <!--            </q-card-section>-->
  <!--          </q-card>-->
  <!--          <q-card>-->
  <!--            <q-card-section>-->
  <!--              <div class="row items-center">-->
  <!--                <div class="col">Beschreibung:</div>-->
  <!--                <div class="col">-->
  <!--                  <q-input v-model="description" dense></q-input>-->
  <!--                </div>-->
  <!--              </div>-->
  <!--            </q-card-section>-->
  <!--          </q-card>-->
  <!--          <div v-for=" list in inputAttributes">-->
  <!--            <q-card>-->
  <!--              <q-card-section>-->
  <!--                <div class="row items-center">-->
  <!--                  <div class="col">{{ list.attribute.clientRepresentation }}</div>-->
  <!--                  <div class="col">-->
  <!--                    <div v-if="'LocalDate' === list.attribute.dataType">-->
  <!--                      <q-input :id="list.attribute.id" v-model="list.value" type="date"/>-->
  <!--                    </div>-->
  <!--                    <div v-else>-->
  <!--                      <q-input :id="list.attribute.id" v-model="list.value" type="text"/>-->
  <!--                    </div>-->
  <!--                  </div>-->
  <!--                </div>-->
  <!--              </q-card-section>-->
  <!--            </q-card>-->
  <!--          </div>-->
  <!--          <q-card>-->
  <!--            <q-card-section>-->
  <!--              <div class="row items-center">-->
  <!--                <div class="col">Hinzufügen von benötigten Vorraussetzungen zum erwerben des Credentials</div>-->
  <!--                <div class="col">-->
  <!--                  <q-btn fab icon="add" @click="addRequPrompt"/>-->
  <!--                </div>-->
  <!--              </div>-->
  <!--            </q-card-section>-->
  <!--          </q-card>-->
  <!--          <div v-for=" requirement in requirements">-->
  <!--            <q-card>-->
  <!--              <q-card-section>-->
  <!--                <div class="row">-->
  <!--                  <div class="col">{{ requirement }}</div>-->
  <!--                  <div class="col items-end">-->
  <!--                    <q-btn fab icon="delete" @click="requirements.splice(requirements.indexOf(requirement),1) "/>-->
  <!--                  </div>-->
  <!--                </div>-->
  <!--              </q-card-section>-->
  <!--            </q-card>-->
  <!--          </div>-->
  <!--          <q-btn unelevated rounded @click="createCredential" color="primary">Neue-->
  <!--            Credential-Definition erstellen-->
  <!--          </q-btn>-->
  <!--        </q-scroll-area>-->
  <!--      </div>-->
  <!--    </div>-->
  <!--  </div>-->
  <!--  </div>-->
  <!--  &lt;!&ndash; else &ndash;&gt;-->
  <div class="row">
    <div style="display: inline">
      <q-scroll-area style="height: 85vh; width: 25vw">
        <div class="q-pa-md" style="max-width: 25vw">
          <q-list bordered padding class="rounded-borders">
            <div v-for="credentialScheme in credentialSchemeStore.credentialSchemes">
              <div v-if="credentialScheme.intern === true">
                <q-item clickable
                        v-ripple
                        :active="selectedCredentialScheme === credentialScheme"
                        @click="selectedCredentialScheme = credentialScheme, onClickScheme()"
                        active-class="my-menu-link"
                >
                  <q-item-section>{{ credentialScheme.name }}</q-item-section>
                </q-item>
              </div>
            </div>
          </q-list>
        </div>
      </q-scroll-area>
    </div>
    <div style="display: inline">
      <q-scroll-area v-if="selectedCredentialScheme" style="height: 85vh; width: 65vw">
        <q-form
            @submit="onSubmit"
            class="q-gutter-md"
        >
          <q-card class="no-separator-card">
            <q-card-section>
              <div class="row items-center">
                <div class="col">Name des neuen Credentials:</div>
                <div class="col">
                  <q-input filled v-model="name" dense lazy-rules
                           :rules="[ val => val && val.length > 0 || 'Credential muss benannt werden']"></q-input>
                </div>
              </div>
            </q-card-section>
          </q-card>
          <q-card class="no-separator-card">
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
            <q-card class="no-separator-card">
              <q-card-section>
                <div class="row items-center">
                  <div class="col">{{ list.attribute.clientRepresentation }}</div>
                  <div class="col">
                    <div v-if="'LocalDate' === list.attribute.dataType">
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
          <q-card class="no-separator-card">
            <q-card-section>
              <div style="display: flex; justify-content: space-between;">
                <div
                    style="display: flex; align-items: center;">
                  Hinzufügen von benötigten Vorraussetzungen zum erwerben des Credentials
                </div>
                <div style="text-align: right; display: flex">
                  <q-btn fab icon="add" @click="addRequPrompt"/>
                </div>
              </div>
            </q-card-section>
          </q-card >
          <div v-for=" requirement in requirements">
            <q-card class="no-separator-card">
              <q-card-section>
                <div style="display: flex; justify-content: space-between;">
                  <div
                      style="display: flex; align-items: center;">
                    requirement }}
                  </div>
                  <div style="text-align: right; display: flex">
                    <q-btn fab icon="delete" @click="requirements.splice(requirements.indexOf(requirement),1) "/>
                  </div>
                </div>
              </q-card-section>
            </q-card>
          </div>
          <div class="q-pa-ld">
            <div style="text-align: center; display: flex">
              <q-btn unelevated rounded type="submit"  :style="{ backgroundColor: foregroundColor }">Neue
                Credential-Definition erstellen
              </q-btn>
            </div>
          </div>
        </q-form>
      </q-scroll-area>
    </div>
  </div>
</template>
<script>
import {useCredentialSchemeStore} from "../../stores/credentialSchemes";
import {useCredentialStore} from "@/main/vue/stores/credentials";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";
import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import router from "@/main/vue/router";
export default {
  name: "CredentialSchemes",
  data() {
    return {
      selectedCredentialScheme: null,
      inputAttributes: ref([]),
      requirements: [],
      description: "",
      name: ""
    };
  },
  methods: {
    onSubmit () {
      if (name.value === "") {
        this.$q.notify({
          color: 'red-5',
          textColor: 'white',
          icon: 'warning',
          message: 'Credential muss benannt werden'
        })
      }
      else {
        this.createCredential()
      }
    },
    async createCredential() {
      try{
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
        this.credentialStore.requestSaveCredential(this.name, finalAttList, this.selectedCredentialScheme, this.description, this.requirements).then(r => {
          this.$q.notify({
            position: "center",
            color: 'green',
            textColor: 'white',
            icon: 'check',
            message: "Credential wurde erstellt"
          })
        })
      } catch {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Credential konnte nicht erstellt werden"
        })
      }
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
    }
  },
  setup() {
    const credentialSchemeStore = useCredentialSchemeStore()
    const credentialStore = useCredentialStore()
    const userStore = useUserStore()
    credentialSchemeStore.requestCredentialSchemes()

    const designStore = useDesignStore()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return {credentialSchemeStore, credentialStore, userStore, designStore, fontColor, foregroundColor}
  },
  created() {
    if (!this.userStore.admin) {
      router.push("/no_access");
    }
  }
}
</script>
<style scoped>
.my-menu-link {
  color: white;
  background: lightgray;
}
.no-separator-card {
  margin-bottom: 0;
  border: none;
  box-shadow: none;
}
</style>