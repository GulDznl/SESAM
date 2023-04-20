<template>

  <div>
    <div class="row">
      <div style="display: inline">
        <q-scroll-area style="height: 85vh; width: 25vw">
          <q-list>
            <q-item v-for="[name, x] in credentials">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div
                        style="display: flex; align-items: center;">

                      {{ name }}

                    </div>
                    <div style="text-align: right; display: flex">

                      <!-- TODO hide this button for users without permission -->
                      <q-btn round color="primary" style="margin-left: 5px" icon="person_add_alt">
                        <q-tooltip>
                          Dieses Credential ausstellen
                        </q-tooltip>
                      </q-btn>

                      <q-btn round color="primary" style="margin-left: 5px" icon="info"/>

                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
      </div>

      <div class="col">

        <div style="background-color: #4b4ba8">detailansicht</div>
        <div style="background-color: #2b9a19">ausstellen</div>

      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "Credentials",

  data() {
    return {

      // dummy data
      credentials: [
        ['Training 1', 'Aussteller 1'],
        ['Training 2', 'Aussteller 2'],
        ['Training 3', 'Aussteller 3'],
        ['Training 4', 'Aussteller 4'],
        ['Training 5', 'Aussteller 5'],
        ['Member 1', 'Aussteller 1'],
        ['Member 2', 'Aussteller 2'],
        ['Member 3', 'Aussteller 3'],
        ['Member 4', 'Aussteller 4'],
        ['Member 5', 'Aussteller 5'],

      ]
    }
  },
}
</script>

<style scoped>
</style>