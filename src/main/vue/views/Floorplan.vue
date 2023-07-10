<template>

    <q-dialog persistent square v-model="roomDeletePopup" >
        <q-card>
            <q-toolbar class="bg-primary text-white">
                <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 28px">
                    Raum löschen
                </q-toolbar-title>
                <q-btn flat round icon="close" v-close-popup @click="selectedDoors = null; newDoorFlag = true" ></q-btn>
            </q-toolbar>
            <q-card-section style="font-weight: normal; font-size: 22px">
                Wollen Sie Raum: {{selectedRoom.name}} wirklich löschen?
            </q-card-section>
            <div style="margin-bottom:  20px; margin-left: 20px">
                <q-btn
                    label="Löschen"
                    v-close-popup
                    @click="deleteRoom(this.selectedRoom)"
                    :style="{ backgroundColor: foregroundColor }"/>
                <q-btn
                    style="margin-left: 10px" label="Abbrechen"
                    v-close-popup @click="this.selectedRoom = ''"
                    :style="{ backgroundColor: foregroundColor }"/>
            </div>
        </q-card>
    </q-dialog>


  <!-- Ansicht zur Detailansicht eines Raumes -->

  <q-dialog persistent square v-model="detailPopup">
    <q-card>
      <q-toolbar class="bg-primary text-white">
        <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
          {{ selectedRoom.name }}
        </q-toolbar-title>
        <q-btn flat round icon="close" v-close-popup
               @click="selectedDoors = null; newDoorFlag = true; searchDoorName = ''"></q-btn>
      </q-toolbar>
      <q-card-section>
        <q-item style="font-size: 22px; font-weight: bold">Etage: {{ selectedFloor["number"] }}</q-item>
        <q-card-section>
          <q-card-section>
            <q-form @submit="addDoorToRoom(selectedRoom,selectedDoors)">
              <div v-if="userStore.editor" class="row" style="margin-left: -16px">
                <div>
                  <q-select
                      v-model="selectedDoors"
                      :options="unusedDoors"
                      option-label="doorName"
                      map-options
                      label="Tür"
                      style="width: 200px"
                      use-chips
                      multiple
                      lazy-rules
                  />
                </div>
                <div style="margin-top: 16px; margin-left: 10px">
                  <q-btn
                      round
                      :style="{ backgroundColor: foregroundColor }"
                      style="margin-left: 5px"
                      type="submit"
                      icon="add">
                    <q-tooltip>
                      Tür hinzufügen
                    </q-tooltip>
                  </q-btn>
                </div>
              </div>
            </q-form>
          </q-card-section>
        </q-card-section>
        <q-item style="font-size: 20px; font-weight: bold">Türen:</q-item>
        <q-card-section>
          <q-input style="width: 25vw" v-model="searchDoorName" filled dense type="search" label="Suche"
                   @update:model-value="doorSearchResult = searchDoor(searchDoorName, doorSearchResult ,selectedRoom['doorList'])['newList']">
            <template v-slot:append>
              <q-icon name="search"/>
            </template>
          </q-input>
        </q-card-section>
        <q-scroll-area style="height: 30vh; width: auto">
          <!-- Türliste -->
          <q-list v-if="selectedBuilding && selectedFloor">
            <q-item :key="door" @click="openDoorDetails(door)" clickable v-for="door in doorSearchResult">
              <q-card class="full-width">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div style="display: flex; align-items: center; font-weight: bold; font-size: 22px">

                      {{ door["doorName"] }}

                    </div>
                    <div style="text-align: right; display: flex" v-on:click.stop>
                      <q-btn
                          v-if="userStore.editor"
                          @click="editDoor(door)"
                          round
                          :style="{ backgroundColor: foregroundColor }"
                          style="margin-left: 5px"
                          icon="edit">
                        <q-tooltip>
                          Diese Tür bearbeiten
                        </q-tooltip>
                      </q-btn>
                      <q-btn
                          v-if="userStore.editor"
                          @click="deleteDoorFromRoom(selectedRoom,door)"
                          round
                          :style="{ backgroundColor: foregroundColor }"
                          style="margin-left: 5px"
                          icon="close">
                        <q-tooltip>
                          Diese Tür entfernen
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
    </q-card>
  </q-dialog>
  <!-- Ansicht zur Detailansicht einer Tür -->
  <q-dialog persistent square v-model="showDoorDetails">
    <q-card style="max-width: 72vh">
      <q-toolbar class="bg-primary text-white">
        <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
          {{ selectedDoor["doorName"] }}
        </q-toolbar-title>
        <q-btn flat round icon="close" v-close-popup @click="detailPopup = true"></q-btn>
      </q-toolbar>
      <q-card-section>
        <q-scroll-area style="height: 50vh; width: 70vh;">
          <q-item style="width: 53vh; font-size: 18px;">{{ this.selectedDoorConfig["data"]["description"] }}</q-item>
          <!-- Credentialliste der Tür -->
          <q-list v-if="selectedBuilding && selectedFloor">
            <q-item :key="credential" @click="" clickable v-for="credential in selectedDoor['credentialList']">
              <q-card>
                <q-expansion-item
                    style="width: 57vh;font-weight: bold; font-size: 22px"
                    icon="key"
                    :label="credential['name']"
                    :key="credential" @click="" clickable
                >
                  <div class="q-pa-md" style="font-weight: normal; font-size: 18px">
                    <q-item>{{ credential["description"] }}</q-item>
                    <q-table
                        :columns="columns"
                        row-key="username"
                        :rows="issuerList.find(x => x.credentialName === credential['name']).issuer"
                    />
                  </div>

                </q-expansion-item>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
      </q-card-section>
    </q-card>
  </q-dialog>
  <div id="q-app">
    <div class="q-pa-sm">
      <div class="row" v-if="view === 'standard'">
        <div class="col-9" v-if="!roomview && this.selectedFloor">
          <component :is="canvasComponent" :selectedFloorProp="this.selectedFloor.id"></component>
        </div>
        <!-- Raumliste -->
        <div class="col-9" v-else-if="roomview && this.selectedFloor">
          <q-item style="font-size: 40px; font-weight: bold">Raumplan</q-item>
          <q-card-section>
            <q-input v-if="!selectedGroup" style="width: 47.5vw" v-model="searchRoomName" filled dense type="search" label="Suche"
                     @update:model-value="roomSearchResult = searchRoom(searchRoomName, roomSearchResult ,selectedFloor['roomList'])['newList']">
              <template v-slot:append>
                <q-icon name="search"/>
              </template>
            </q-input>
            <!-- Suche in der Gruppierung  -->
            <q-input v-else style="width: 47.5vw" v-model="searchRoomName" filled dense type="search" label="Suche"
                     @update:model-value="roomSearchResult = searchRoom(searchRoomName, roomSearchResult ,selectedGroup['roomList'])['newList']">
              <template v-slot:append>
                <q-icon name="search"/>
              </template>
            </q-input>
          </q-card-section>
          <q-scroll-area style="height: 60vh; width: 50vw">
            <q-list v-if="selectedBuilding && selectedGroup">
              <q-item :key="room.name" @click="openRoomDetails(room)" clickable
                      v-for="room in roomSearchResult">
                <q-card class="full-width">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center; font-weight: bold; font-size: 25px">

                        {{ room.name }}

                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            v-if="userStore.editor"
                            @click="this.selectedRoom = room; enableChangeRoomView()"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Diesen Raum bearbeiten
                          </q-tooltip>
                        </q-btn>
                        <q-btn
                            v-if="userStore.editor"
                            @click="this.selectedRoom = room; roomDeletePopup = true"
                            round
                            :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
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
            <q-list v-if="selectedBuilding && selectedFloor&& !selectedGroup">
              <q-item :key="room.name" @click="openRoomDetails(room)" clickable v-for="room in roomSearchResult">
                <q-card class="full-width">
                  <q-card-section>
                    <div style="display: flex; justify-content: space-between;">
                      <div style="display: flex; align-items: center; font-weight: bold; font-size: 25px">

                        {{ room.name }}

                      </div>
                      <div style="text-align: right; display: flex" v-on:click.stop>
                        <q-btn
                            v-if="userStore.editor"
                            @click="this.selectedRoom = room; enableChangeRoomView()"
                            round
                            :style="{ backgroundColor: foregroundColor }"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Diesen Raum bearbeiten
                          </q-tooltip>
                        </q-btn>
                        <q-btn
                            v-if="userStore.editor"
                            @click="this.selectedRoom = room; roomDeletePopup = true"
                            round
                            :style="{ backgroundColor: foregroundColor }"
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
            <q-input v-if="selectedBuilding && selectedFloor&& !selectedGroup" filled v-model="this.credentialSearchQuery" placeholder="Suche Credential in Räumen"></q-input>
            <q-btn
                :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                label="Suchen"
                @click="searchCredentials"
                :disabled="!credentialSearchQuery"></q-btn>
          </q-scroll-area>
          <q-dialog persistent square v-model="showSearchResultsDialog">
            <q-card class="full-width">
              <q-toolbar class="bg-primary text-white">
                <q-btn icon="close" flat round dense @click="showSearchResultsDialog = false" />
                <q-toolbar-title style="text-align: center; font-weight: bold; font-size: 33px">
                  Räume
                </q-toolbar-title>
              </q-toolbar>
              <q-card-section>
                <q-scroll-area style="height: 30vh; width: auto">
                  <q-list > <!--v-if="selectedBuilding && selectedFloor"> -->
                    <q-item :key="room" v-for="room in this.searchResults">
                      <q-card class="full-width">
                        <q-card-section>
                          <div style="display: flex; justify-content: space-between;">
                            <div style="display: flex; align-items: center; font-weight: bold; font-size: 22px">
                              {{ room.roomName }}
                            </div>
                          </div>
                        </q-card-section>
                      </q-card>
                    </q-item>
                  </q-list>
                </q-scroll-area>
              </q-card-section>
            </q-card>
          </q-dialog>
        </div>
        <div class="col-9" v-else>
          <p style="text-align: center; font-size: 28px"> Bitte Wählen Sie ein Gebäude und eine Etage aus.</p>
        </div>
        <div class="col-3">
          <div class="row-1">
            <q-select v-model="selectedBuilding" :options=buildings
                      @update:model-value="selectedFloor = ''; syncBuildings; groupStore.requestRoomGroups(selectedBuilding['id'])"
                      label="Gebäude" option-label="name" option-value="floorList" style="width: 300px" map-options/>
            <q-select v-model="selectedFloor" :options="selectedBuilding['floorList']" label="Etage"
                      @update:model-value="roomSearchResult = selectedFloor['roomList']; sortRoomList"
                      option-label="number" style="width: 80px" map-options/>
          </div>
          <div class="row-1">
            <div class="row" v-if="roomview">
              Ansicht: Raumansicht
            </div>
            <div class="row" v-else>
              Ansicht: Gebäudeansicht
            </div>
            <q-toggle
                v-model="roomview"
            />
          </div>
          <div class="row-10"
               v-if="userStore.editor">

            <div class="column">
              <div class="col">
                <q-btn
                    label="Tür hinzufügen"
                    @click="enableDoorView"
                />
                <q-btn
                    v-if="roomview"
                    label="Raum hinzufügen"
                    @click="enableRoomView"
                />
                <q-btn v-else label="Raum hinzufügen"/>

                <q-btn
                    label="Gruppierungen bearbeiten"
                    @click="openRoomgroupPage"
                />
              </div>
              <div class="col">
                <q-btn
                    v-if="roomview"
                    style="width: 155px;"
                    label="Tür löschen"
                    :style="{ backgroundColor: foregroundColor }"
                    @click="enableDeleteDoorView"
                />
                <q-btn
                    style="width: 155px"
                    v-else
                    label="Tür löschen"
                    :style="{ backgroundColor: foregroundColor }"
                    @click=""
                />

              </div>

            </div>
          </div>
          <div> Gruppierungen:</div>
          <div>
            <q-scroll-area style="height: 85vh; width: 25vw">
              <div class="q-pa-md" style="max-width: 250px">
                <q-list>
                  <q-item v-for="group in groupStore.roomGroups"
                          active-class="my-menu-link"
                          v-ripple
                          :active="selectedGroup === group"
                          clickable
                          @click=" handleGroupClick(group)"
                  >
                    <q-item-section>
                      {{ group.name }}
                      <div style="text-align: right">
                        <q-btn
                            v-if="userStore.editor"
                            @click="configureRoomGroup(group)"
                            round
                            :style="{ backgroundColor: foregroundColor }"
                            style="margin-left: 5px"
                            icon="edit">
                          <q-tooltip>
                            Alle Türen dieser Gruppe gemeinsam konfigurieren
                          </q-tooltip>
                        </q-btn>
                      </div>
                    </q-item-section>
                  </q-item>
                </q-list>
              </div>
            </q-scroll-area>
          </div>
        </div>

      </div>

      <!-- Ansicht zum hinzufügen einer Tür in der Listenansicht -->
      <div class="add-door-container" v-else-if="view === 'door'">
        <q-input v-if="!addPredicates && this.groupToBeEdited === ''" v-model="doorIdentifier" style="width: 36vw"
                 label="Türbezeichner (darf nicht leer sein)" :readonly="this.doorIdentifierProvided"/>
        <div class="small-space"/>
        <div v-if="addPredicates">
          <label>Erforderliche Credential Prädikate wählen:</label>
        </div>
        <div v-else>
          <label>Erforderliche Credential Attribute wählen:</label>
        </div>
        <div class="small-space"/>
        <q-scroll-area style="height: 60vh; width: 34vw">
          <q-list>
            <q-item v-for="credential in credentialStore.credentials">
              <q-card style="width: 32vw">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div style="display: flex; align-items: center;">

                      {{ credential.name }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn
                          @click="addCredential(credential)"
                          :disabled="credentialLast"
                          round
                          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                          style="margin-left: 5px"
                          icon="add_circle">
                        <q-tooltip>
                          Der Tür dieses Credential hinzufügen
                        </q-tooltip>
                      </q-btn>

                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>

            <q-item v-for="mapping in credentialMappingStore.credentialMappings">
              <q-card style="width: 32vw">
                <q-card-section>
                  <div style="display: flex; justify-content: space-between;">
                    <div style="display: flex; align-items: center;">

                      {{ "Credential mapping: " + mapping.name }}


                    </div>
                    <div style="text-align: right; display: flex">

                      <q-btn
                          @click="addMapping(mapping)"
                          :disabled="credentialLast"
                          round
                          :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                          style="margin-left: 5px"
                          icon="add_circle">
                        <q-tooltip>
                          Der Tür dieses Credential-Mapping hinzufügen
                        </q-tooltip>
                      </q-btn>

                    </div>
                  </div>
                </q-card-section>
              </q-card>
            </q-item>
          </q-list>
        </q-scroll-area>
        <label>Durch ODER wird das Credential der aktuellen Klammer hinzugefügt, durch UND wird eine neue Klammer
          geöffnet</label>
        <div class="small-space"/>
        <div class="col">
          <q-btn
              @click="addAnd"
              :disabled="connectionLast"
              label="UND"
          />
          <q-btn
              @click="addOr"
              :disabled="connectionLast"
              label="ODER"
          />
        </div>

        <q-input v-model="configuration" style="width: 25vw" hint="Die Türkonfiguration wird folgendermaßen aussehen"
                 readonly autogrow/>

        <div class="small-space"/>
        <q-btn v-if="addPredicates"
               @click="chooseSavingOption"
               :disabled="(connectionLast && !emptyPredicates) || (emptyAttributes && emptyPredicates)"
               label="Türkonfiguration speichern"
               :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
        />
        <q-btn v-else
               @click="switchToPredicates"
               :disabled="connectionLast && !emptyAttributes || doorIdentifier.length === 0"
               label="Weiter"
               :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
        />
        <div class="small-space"/>
        <q-btn
            @click="cancelAddDoor"
            label="Abbrechen"
        />
      </div>
      <!-- Ansicht zum hinzufügen eines Credentials zur Tür-Konfiguration -->
      <div class="add-credential-to-door-container" v-else-if="view === 'doorCredential'">
        <label v-if="!addPredicates">Bitte zu prüfendes Attribut auswählen. Bei Veroderungen muss immer das gleiche
          Attribute geprüft werden.</label>
        <label v-if="attributesBroken && !addPredicates">Bis das Hinzufügen von Attributen wieder richtig funktioniert,
          lassen sich nur Daten als Attribute auswählen.</label>
        <!-- Weist auf Workaround hin, solange Attribute kaputt sind -->
        <label v-if="addPredicates">Bitte zu prüfendes Prädikat auswählen. Bei Veroderungen muss immer das gleiche
          Attribut mit dem gleichen Prädikattyp auf den gleichen Wert geprüft werden.</label>
        <div class="small-space"/>
        <div v-for="(attribute, index) in this.selectedCredential.credentialAttributes">
          <div v-if="attribute.dataType === 'LocalDate' && this.addPredicates">
            Festlegen, dass
            <label :for="attribute">{{ attribute.clientRepresentation }}</label>
            <q-select v-model="selectedPredicate" :options="predicates" style="width: 10vw"
                      :readonly="currentAttribute.length !== 0"/>
            <q-select v-model="dateType" :options=dateTypes style="width: 10vw"
                      @update:model-value="updateDateType(index)" :readonly="currentAttribute.length !== 0"/>
            <q-btn @click="updateDateType(index)" label="Übernehmen"
                   :disabled="currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute"/>
            <input v-if="dateType === 'Bestimmtes_Datum'" v-model="inputData[index]" style="width: 10vw" type="date"
                   :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute) || currentValue.length !== 0"/>
            <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" style="width: 10vw" type="text"
                   readonly/>
            <div class="big-space"/>
          </div>
          <div v-else-if="attribute.dataType !== 'LocalDate' && !this.addPredicates && !this.attributesBroken">
            <!-- Solange Attribute nicht Funktionieren, können nur Daten mittels Workaround auf Gleichheit geprüft werden -->
            Festlegen, dass
            <label :for="attribute">{{ attribute.clientRepresentation }}</label>
            =
            <input :id="attribute.id" v-model="inputData[index]" style="width: 23vw" type="text"
                   :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute)"/>
            <div class="big-space"/>
          </div>
          <div v-else-if="attribute.dataType === 'LocalDate' && !this.addPredicates">
            Festlegen, dass
            <label :for="attribute">{{ attribute.clientRepresentation }}</label>
            =
            <q-select v-model="dateType" :options=dateTypes style="width: 10vw"
                      @update:model-value="updateDateType(index)" :readonly="currentAttribute.length !== 0"/>
            <q-btn @click="updateDateType(index)" label="Übernehmen"
                   :disabled="currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute"/>
            <input v-if="dateType === 'Bestimmtes_Datum'" v-model="inputData[index]" style="width: 10vw" type="date"
                   :disabled="isInputDisabled(index) || (currentAttribute.length !== 0 && attribute.clientRepresentation !== currentAttribute) || currentValue.length !== 0"/>
            <input v-if="dateType === 'Aktueller_Tag'" v-model="inputData[index]" style="width: 10vw" type="text"
                   readonly/>
            <div class="big-space"/>
          </div>
        </div>
        <div>
          <q-btn @click="addCredentialAttribute"
                 label="Hinzufügen"
                 :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
                 :disabled="!inputMade"/>
          <q-btn @click="cancelAddCredentialAttribute" label="Abbrechen"/>
        </div>
      </div>

      <!-- Ansicht zum hinzufügen eines neuen Raumes -->
      <div class="fixed-center" v-else-if="view === 'room'"
           style="border-radius: 10px; width: 400px; height: 430px; background-color: #f0f0f0; padding: 10px;">
        <div
            style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
          <p class="text-weight-bold text-left" style="font-size: 18px">Raum hinzufügen</p>
        </div>
        <div style="height:40px; width: 280px; padding: 1px">
          <p style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte Rauminformationen eingeben:</p>
          <q-form
              @submit="onSubmitRoom"
              class="q-gutter-md"
          >
            <q-input
                filled
                v-model="roomName"
                label="Raumname"
                lazy-rules
                :rules="[ val => val && val.length > 0 || 'Der Raumname darf nicht leer sein']"
            />
            <q-select v-model="newRoomFloor"
                      :options="selectedBuilding['floorList']"
                      label="Etage"
                      option-label="number"
                      style="width: 80px"
                      map-options
                      :rules="[ val => val['number'] && val['number'] != null || 'Die Etage darf nicht leer sein']"
            />
            <q-select v-model="newRoomGroups"
                      :options="selectedBuilding['groupList']"
                      multiple
                      label="Gruppierungen"
                      option-label="name"
                      style="width: 150px"
            />
            <div>
              <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 40px;" label="Abbrechen"
                     @click="onDiscardRoom"/>
              <q-btn class="fixed-bottom-left" style="margin-bottom: 20px; margin-left: 40px;" label="Raum speichern"
                     type="submit"
                     :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
              />
            </div>
          </q-form>
        </div>
      </div>

      <!-- Ansicht zum ändern eines bestehenden Raumes -->
      <div class="fixed-center" v-else-if="view === 'changeRoom'"
           style="border-radius: 10px; width: 400px; height: 430px; background-color: #f0f0f0; padding: 10px;">
        <div
            style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
          <p class="text-weight-bold text-left" style="font-size: 18px">Raum verändern</p>
        </div>
        <div style="height:40px; width: 280px; padding: 1px">
          <p style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte Rauminformationen ändern oder die
            alten beibehalten:</p>
          <q-form
              @submit="onSubmitChangeRoom"
              class="q-gutter-md"
          >
            <q-input
                filled
                v-model="roomName"
                label="Raumname"
                lazy-rules
                :rules="[ val => val && val.length > 0 || 'Der Raumname darf nicht leer sein']"
            />

            <q-select v-model="newRoomBuilding" :options=buildings @update:model-value="newRoomFloor = ''"
                      @click="syncBuildings" label="Gebäude" option-label="name" option-value="floorList"
                      style="width: 300px" map-options/>

            <q-select v-model="newRoomFloor"
                      :options="newRoomBuilding['floorList']"
                      label="Etage"
                      option-label="number"
                      style="width: 80px"
                      map-options
                      :rules="[ val => val['number'] && val['number'] != null || 'Die Etage darf nicht leer sein']"
            />

            <div>
              <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 40px;" label="Abbrechen"
                     @click="cancelChangeRoom"/>
              <q-btn class="fixed-bottom-left" style="margin-bottom: 20px; margin-left: 40px;" label="Raum speichern"
                     type="submit"
                     :style="{ backgroundColor: foregroundColor }"
              />
            </div>
          </q-form>
        </div>
      </div>

      <!-- Ansicht zum Löschen einer Tür -->
      <div class="fixed-center" v-else-if="view === 'deleteDoor'"
           style="border-radius: 10px; width: 300px; height: 300px; background-color: #f0f0f0; padding: 10px;">
        <div
            style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
          <p class="text-weight-bold text-left" style="font-size: 18px">Türen Löschen</p>
        </div>
        <div style="height:40px; width: 280px; padding: 1px">
          <p style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte wählen Sie eine oder mehr Türen
            aus.</p>
          <q-form
              @submit="onSubmitDeleteDoor(selectedDeleteDoors)"
              class="q-gutter-md"
              style="margin-left: -18px"

          >
            <q-select
                v-model="selectedDeleteDoors"
                :options="doors"
                option-label="doorName"
                map-options
                label="Tür"
                style="width: 200px"
                use-chips
                multiple
                lazy-rules
            />
            <div>
              <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 40px;" label="Abbrechen"
                     @click="cancelDeleteDoor"
                     :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
              />
              <q-btn class="fixed-bottom-left" style="margin-bottom: 20px; margin-left: 40px;" label="Löschen"
                     type="submit"
                     :style="{ backgroundColor: foregroundColor, color: foregroundColor === '#ffffff' ? 'black' : 'white' }"
              />
            </div>
          </q-form>
        </div>

      </div>
    </div>
  </div>
</template>

<script>
import {useCredentialStore} from "../stores/credentials";
import {useCredentialMappingStore} from "../stores/credentialMappings";
import {useQuasar} from 'quasar'
import {useRouter} from 'vue-router'
import api from "@/main/vue/api";

import {ref} from "vue";
import {useUserStore} from "@/main/vue/stores/users";
import credential from "@/main/vue/api/credential";
import axios from "axios";
import CanvasComponentDisplay from './CanvasComponentDisplay.vue';
import {useRoomGroupStore} from "@/main/vue/stores/roomGroup";
import {useDesignStore} from "@/main/vue/stores/corporateDesign";

export async function syncBuildings() {
  const buildings = []
  const buildingResponse = await api.floorplan.getBuildings()
  const buildingLength = await buildingResponse.data.length;
  for (let i = 0; i < buildingLength; i++) {
    //lädt das array vom HTTP response mit den Gebäuden und ihren Feldern in ein array
    buildings.push(buildingResponse.data[i])
  }
  this.buildings = buildings
}

export default {
  name: "Floorplan",
  components: {
    CanvasComponentDisplay
  },
  async beforeMount() {
    await this.syncBuildings();
  },
  async mounted() {
    //const response = await fetch('/api/doors');
    //this.doors = await response.json();
    await this.syncDoors()
    this.existingCredentials = (await api.credential.list()).data
    const arrayLength = this.existingCredentials.length
    // erstellt die issuerListen der credentials wenn die seite geöffnet wird
    for (let i = 0; i < arrayLength; i++) {
      const issuerElement = {
        "credentialName": this.existingCredentials[i].name,
        "issuer": await this.createIssuerList(this.existingCredentials[i].name)
      }
      this.issuerList.push(issuerElement)
    }
  },
  setup() {
    const $q = useQuasar();
    const router = useRouter();
    const userStore = useUserStore();
    const groupStore = useRoomGroupStore();
    const credentialStore = useCredentialStore()
    const designStore = useDesignStore()
    credentialStore.requestCredentials()

    const credentialMappingStore = useCredentialMappingStore()
    credentialMappingStore.requestCredentialMappings()

    const fontColor = ref(null)
    const foregroundColor  = ref(null)

    designStore.requestDesigns().then(() => { //<2>
      fontColor.value = designStore.design[0].fontColor //<3>
      foregroundColor.value = designStore.design[0].foregroundColor
    })

    return {
      credentialStore, router, credentialMappingStore,
      userStore, groupStore, designStore, fontColor, foregroundColor}
  },
  data() {
    return {
      searchResults: null,
      showSearchResultsDialog: false,
      credentialSearchQuery: null,
      canvasComponent: 'CanvasComponentDisplay',
      doors: [],
      unusedDoors: [],
      rooms: [],
      // alle Gebäude die in der Anwendung verwaltet werden
      buildings: [],
      // Gebäude das in der Ansicht ausgewählt wurde
      selectedBuilding: [],
      // Etage die in der Ansicht ausgewählt wurde
      selectedFloor: "",
      selectedGroup: ref(),
      groupToBeEdited: "",
      // Raum der ausgewählt wurde
      selectedRoom: "",
      // Türen die ausgewählt wurden um sie zu einem Raum hinzuzufügen
      selectedDoors: [],
      // Türen die Ausgwählt wurden um sie zu löschen
      selectedDeleteDoors: [],
      selectedCredential: "",
      selectedCredentialAttribute: "",
      selectedMapping: "",
      selectedPredicate: ">=",
      inputData: [],
      dateType: "Aktueller_Tag",
      dateTypes: ["", "Bestimmtes_Datum", "Aktueller_Tag"],
      predicates: ['>', '>=', '<', '<='],
      currentAttribute: '',
      currentValue: '',
      // Etage vom Raum den man neu anlegen möchte
      newRoomFloor: "",
      // Gebäude vom Raum den man neu anlegen möchte
      newRoomBuilding: "",
      newRoomGroups: [],
      roomview: false,
      view: 'standard',
      addPredicates: false,
      configuration: '',
      hiddenConfiguration: '',
      workaroundAttributes: "",
      attributesBroken: true, //Diese Variable aktiviert einen Workaround wenn sie true ist, sodass wenigstens ein Teil
      // der Funktionalität von Attributen gewährleistet wird solange sie nicht direkt funktionieren
      greaterPredicate: "",
      lesserPredicate: "",
      connectionLast: true,
      credentialLast: false,
      emptyAttributes: true,
      emptyPredicates: true,
      blockEnded: true,
      doorIdentifierProvided: false,
      configInputIndex: -1,
      doorIdentifier: '',
      roomName: '',
      floorNumber: '',
      // Öffnen der Detailansicht eines Raumes
      detailPopup: false,
      roomDeletePopup: false,
      // Öffnen des Popups um eine Tür hinzuzufügen
      addDoorPopup: false,
      showDoorDetails: false,
      selectedDoor: "",
      selectedDoorConfig: [],
      // Liste von credentials die für eine Tür benötigt werden
      credentialList: [],
      newDoorFlag: true,
      // Liste an Issuern die ein Credential austellen
      issuerList: [],
      $q: useQuasar(),
      existingCredentials: [],
      label: "change Me",
      searchRoomName: "",
      roomSearchResult: [],
      searchDoorName: "",
      doorSearchResult: [],
      columns: [ // array of Objects
        // column Object definition
        {name: 'issuer', label: 'Herausgeber', field: 'fullname', sortable: true},
        {name: 'building', label: 'Gebäude', field: 'issuerBuilding', sortable: true},
        {name: 'floor', label: 'Etage', field: 'issuerFloor', sortable: true},
        {name: 'room', label: 'Raum', field: 'issuerRoomNumber', sortable: true},
      ]
    }
  },
  computed: {
    isInputDisabled() {
      const inputData = this.inputData;
      return (index) => {
        for (let i = 0; i < inputData.length; i++) {
          if ((i !== index && inputData[i])) {
            return true;
          }
        }
        return false;
      };
    },
    inputMade() {
      for (let i = 0; i < this.inputData.length; i++) {
        if (this.inputData[i]) {
          this.configInputIndex = i;
          return true;
        }
      }
      this.configInputIndex = -1;
      return false;
    }
  },
  methods: {
    enableStandardView() {
      this.view = 'standard';
    },
    async searchCredentials() {
      // Create the URL for the request, including the search query as a parameter.
      const url = `/api/searchCredentials?floorId=${this.selectedFloor.id}&credentialName=${this.credentialSearchQuery}`;

      // Make the request to the server
      const response = await fetch(url, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
        },
      });

      if (response.ok) {
        const data = await response.json();

        if(data != null && data.length>0){
          this.searchResults = data;
          // Show the results in a dialog
          this.showSearchResultsDialog = true;
        }
      } else {
        // Handle errors
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'info',
          message: "Es existiert kein Raum auf dieser Etage mit dem Credential-Namen '"
              + this.credentialSearchQuery + "'."
        })
      }
      this.credentialSearchQuery = null;
    },
    switchToPredicates() {
      if (this.attributesBroken && !this.emptyAttributes) {  //Workaround solange Attribute kaputt sind
        this.workaroundAttributes = this.workaroundAttributes + "( " + this.lesserPredicate + " ) UND ( " + this.greaterPredicate + " )";
      }
      this.addPredicates = true;
      this.configuration = "Attribute: (" + this.configuration + ") UND Prädikate:";
      if (this.attributesBroken) {  //Während Attribute nicht funktionieren, werden sie nicht in die Konfiguration mit aufgenommen
        this.hiddenConfiguration = "";
      }
      this.hiddenConfiguration = "Attribute: (" + this.hiddenConfiguration + ") UND Prädikate:";
      this.connectionLast = true;
      this.credentialLast = false;
      this.blockEnded = true;
      this.currentAttribute = "";
      this.currentValue = "";
    },
    enableDoorView() {
      this.view = 'door';
    },
    enableDeleteDoorView() {
      this.view = 'deleteDoor';
    },
    enableChangeRoomView() {
      this.view = 'changeRoom';
      this.roomName = this.selectedRoom.name;
      this.newRoomFloor = this.selectedFloor;
      this.newRoomBuilding = this.selectedBuilding;
    },
    enableRoomView() {
      if (this.selectedBuilding.length !== 0) {
        this.view = 'room';
      } else {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Wählen Sie erst ein Gebäude aus."
        })
      }
    },
    addCredential(cred) {
      this.selectedCredential = cred;
      this.view = "doorCredential";
    },
    addMapping(mapping) {
      if (mapping.credentials.length > 0) {
        this.selectedMapping = mapping;
        this.selectedCredential = mapping.credentials[0];
        this.view = "doorCredential";
      } else {
        alert("Das gewählte Mapping ist leer!");
      }
    },
    addCredentialAttribute() {
      if (this.emptyAttributes && !this.addPredicates) {
        this.configuration = " ( )";
        this.hiddenConfiguration = " ( )";
      } else if (this.emptyPredicates && this.addPredicates) {
        this.configuration = this.configuration + " ( )";
        this.hiddenConfiguration = this.hiddenConfiguration + " ( )";
      } else if (this.blockEnded) {
        this.configuration = this.configuration + " ( )";
        this.hiddenConfiguration = this.hiddenConfiguration + " ( )";
      }
      if (this.addPredicates) {
        this.emptyPredicates = false;
      } else {
        this.emptyAttributes = false;
      }
      this.blockEnded = false;

      //Das " )" am Ende entfernen, sodass das neue Attribut mit in die Klammer geschrieben wird
      this.configuration = this.configuration.slice(0, -2);
      this.hiddenConfiguration = this.hiddenConfiguration.slice(0, -2);
      let added;
      let hiddenAdded;
      let index = this.configInputIndex;

      if (this.selectedMapping === "") {
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedCredential.name + " " + this.selectedPredicate + " " + this.inputData[index];
          hiddenAdded = this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
        } else {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedCredential.name + " = " + this.inputData[index];
          hiddenAdded = this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + "=" + this.inputData[index];
          //Workaround solange Attributes nicht funktionieren
          if (this.attributesBroken) {
            if (this.workaroundAttributes.length !== 0) {
              this.workaroundAttributes = this.workaroundAttributes + " UND ";
            }
            this.greaterPredicate = this.greaterPredicate + this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + ">=" + this.inputData[index];
            this.lesserPredicate = this.lesserPredicate + this.selectedCredential.scheme.name + "." + this.selectedCredential.credentialAttributes[index].name + "<=" + this.inputData[index];
          }
        }
        this.currentAttribute = this.selectedCredential.credentialAttributes[index].clientRepresentation;
        this.currentValue = this.inputData[index];
        this.configuration = this.configuration + ' ' + added + ' )';
        this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' )';
        if (!this.credentialList.some(c => c.name === this.selectedCredential.name)) {
          this.credentialList.push(this.selectedCredential)
        }
      } else {
        for (let i = 0; i < this.selectedMapping.credentials.length; i++) {
          const credential = this.selectedMapping.credentials[i];
          if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
            hiddenAdded = credential.scheme.name + "." + credential.credentialAttributes[index].name + this.selectedPredicate + this.inputData[index];
          } else {
            hiddenAdded = credential.scheme.name + "." + credential.credentialAttributes[index].name + "=" + this.inputData[index];
            if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
              if (this.workaroundAttributes.length !== 0) {
                this.workaroundAttributes = this.workaroundAttributes + " UND ";
              }
              this.greaterPredicate = this.greaterPredicate + credential.scheme.name + "." + credential.credentialAttributes[index].name + ">=" + this.inputData[index];
              this.lesserPredicate = this.lesserPredicate + credential.scheme.name + "." + credential.credentialAttributes[index].name + "<=" + this.inputData[index];
            }
          }
          if (i + 1 === this.selectedMapping.credentials.length) {
            this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' )';
          } else {
            if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
              this.lesserPredicate = this.lesserPredicate + " ODER ";
              this.greaterPredicate = this.greaterPredicate + " ODER ";
            }
            this.hiddenConfiguration = this.hiddenConfiguration + ' ' + hiddenAdded + ' ODER';
          }
          if (!this.credentialList.some(c => c.name === credential.name)) {
            this.credentialList.push(credential)
          }
        }
        if (this.selectedCredential.credentialAttributes[index].dataType === 'LocalDate' && this.addPredicates) {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedMapping.name + " " + this.selectedPredicate + " " + this.inputData[index];
        } else {
          added = this.selectedCredential.credentialAttributes[index].clientRepresentation + " von " + this.selectedMapping.name + " = " + this.inputData[index];
        }
        this.currentAttribute = this.selectedCredential.credentialAttributes[index].clientRepresentation;
        this.currentValue = this.inputData[index];
        this.configuration = this.configuration + ' ' + added + ' )';
      }

      this.selectedCredential = "";
      this.selectedMapping = "";
      this.inputData = [];
      this.toggleLastStatus();
      this.view = "door";
    },
    updateDateType(index) {
      if (this.dateType === 'Aktueller_Tag') {
        this.inputData = [];
        this.inputData[index] = 'Aktueller_Tag';
      } else if (this.dateType === 'Bestimmtes_Datum') {
        this.inputData = [];
        if (this.currentValue.length !== 0) {
          this.inputData[index] = this.currentValue;
        }
      } else if (this.dateType === '') {
        this.inputData = [];
      }
    },
    addAnd() {
      if (this.attributesBroken && !this.addPredicates) {  //Workaround solange Attribute kaputt sind
        this.workaroundAttributes = this.workaroundAttributes + "( " + this.lesserPredicate + " ) UND ( " + this.greaterPredicate + " )";
        this.lesserPredicate = "";
        this.greaterPredicate = "";
      }
      this.configuration = this.configuration + ' UND';
      this.hiddenConfiguration = this.hiddenConfiguration + ' UND';
      this.blockEnded = true;
      this.currentAttribute = "";
      this.currentValue = "";
      this.toggleLastStatus();
    },
    addOr() {
      if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
        this.lesserPredicate = this.lesserPredicate + " ODER ";
        this.greaterPredicate = this.greaterPredicate + " ODER ";
      }
      //Das " )" am Ende entfernen, sodass das ODER mit in die Klammer geschrieben wird
      this.configuration = this.configuration.slice(0, -2);
      this.hiddenConfiguration = this.hiddenConfiguration.slice(0, -2);
      this.configuration = this.configuration + ' ODER )';
      this.hiddenConfiguration = this.hiddenConfiguration + ' ODER )';
      this.toggleLastStatus();
    },
    toggleLastStatus() {
      this.connectionLast = !this.connectionLast;
      this.credentialLast = !this.credentialLast;
    },
    resetAddDoor() {
      this.configuration = '';
      this.hiddenConfiguration = '';
      this.connectionLast = true;
      this.credentialLast = false;
      this.doorIdentifier = '';
      this.addPredicates = false;
      this.emptyPredicates = true;
      this.emptyAttributes = true;
      this.selectedCredential = "";
      this.selectedCredentialAttribute = "";
      this.selectedPredicate = ">=";
      this.inputData = [];
      this.dateType = "";
      this.currentAttribute = '';
      this.currentValue = '';
      this.blockEnded = true;
      this.configInputIndex = -1;
      this.workaroundAttributes = "";
      this.lesserPredicate = "";
      this.greaterPredicate = "";
      this.groupToBeEdited = "";
    },
    cancelAddDoor() {
      this.resetAddDoor();
      if (this.doorIdentifierProvided) {
        this.doorIdentifierProvided = false;
        this.goBackToDetails();
      }
      this.enableStandardView();
      this.credentialList = [];
    },
    resetAddCredentialAttribute() {
      this.selectedCredential = "";
      this.inputData = [];
    },
    cancelAddCredentialAttribute() {
      this.resetAddCredentialAttribute();
      this.view = "door";
    },
    editDoor(doorIdentifier) {
      this.detailPopup = false;
      this.doorIdentifierProvided = true;
      this.doorIdentifier = doorIdentifier["doorName"];
      this.selectedDoor = doorIdentifier
      this.enableDoorView();
    },
    goBackToDetails() {
      this.detailPopup = true;
    },
    async saveDoor() {

      let additionalPredicates = "";
      if (this.attributesBroken) {  //Workaround solange Attribute kaputt sind
        if (this.emptyPredicates && !this.emptyAttributes) {
          additionalPredicates = this.workaroundAttributes;
        } else if (!this.emptyAttributes) {
          additionalPredicates = " UND " + this.workaroundAttributes;
        }
      }

      const door = {
        "doorName": this.doorIdentifier,
        "config": this.configuration + '|' + this.hiddenConfiguration + additionalPredicates,
        "credentialList": this.credentialList
      }

      if (this.newDoorFlag) {
        const response = await fetch('/api/addDoor', {
          method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify(door)
        });

        if (response.status !== 403) {
          this.resetAddDoor();
          if (this.doorIdentifierProvided) {
            this.doorIdentifierProvided = false;
            this.goBackToDetails();
          }
          this.enableStandardView();
          // um es der liste von Optionen hinzuzufügen
          //hält das Frontend konsistent
          const newDoor = {
            "doorName": this.doorIdentifier,
            "credentialList": this.credentialList,
            "used": false
          }
          this.unusedDoors.push(newDoor)
        } else {
          this.$q.notify({
            position: "center",
            color: 'red',
            textColor: 'white',
            icon: 'error',
            message: "Tür " + this.doorIdentifier.toUpperCase() + " existiert bereits."
          })
        }
      } else {
        const response = await fetch('/api/updateDoor', {
          method: 'POST',
          headers: {'Content-Type': 'application/json'},
          body: JSON.stringify(door)
        });
        //hält das Frontend konsistent
        const newDoor = {
          "doorName": this.doorIdentifier,
          "credentialList": this.credentialList,
          "used": true
        }
        this.selectedDoor["credentialList"] = this.credentialList
      }
      if (this.groupToBeEdited === '') {
        this.resetAddDoor();
        if (this.doorIdentifierProvided) {
          this.doorIdentifierProvided = false;
          this.goBackToDetails();
        }
        this.enableStandardView();
        this.selectedDoor = ""
        this.credentialList = []
        await this.syncDoors()
      }
    },
    // Türen werden neu geladen
    async syncDoors() {
      const response = await api.floorplan.getDoorList()
      this.unusedDoors = response["data"].filter(x => x.used === false)
      this.doors = response["data"]
    },
    // Alle Gebäude werden neu geladen
    syncBuildings,
    // Ein neuer Raum wird hinzugefügt
    async onSubmitRoom() {
      const room = {
        "roomName": this.roomName,
        "floor": this.newRoomFloor["id"],
        "doorList": [],
        "groupList": this.newRoomGroups
      }
      try {
        await api.floorplan.addRoom(room);
        await this.groupStore.requestRoomGroups(this.selectedBuilding['id'])
        // Das feld im floorplan heißt anders als das Feld im Raum
        room["name"] = room["roomName"].toUpperCase()
        delete room["floor"]
        await this.syncBuildings();
        this.selectedBuilding.floorList.filter(x => x.id === this.newRoomFloor["id"])[0].roomList.push(room)
        this.$q.notify({
          position: "center",
          color: 'green',
          textColor: 'white',
          icon: 'check',
          message: "Raum gespeichert mit Raumnummer " + this.roomName + " und Etage " + this.newRoomFloor["number"]
        })
        // Liste wird lexikographisch sortiert
        this.sortRoomList();
        this.enableStandardView();
        this.newRoomGroups = [];
      } catch {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Raum " + this.roomName.toUpperCase() + " existiert bereits."
        })
      }
      this.roomSearchResult = this.searchRoom(this.searchRoomName, this.roomSearchResult ,this.selectedFloor['roomList'])['newList']

      this.roomName = '';
      this.floorNumber = '';
      this.newRoomFloor = '';
    },
    // verwirft einen Raum den man neu anlegen wollte
    onDiscardRoom() {
      this.enableStandardView();
      this.$q.notify({
        position: "center",
        color: 'red',
        textColor: 'white',
        icon: '',
        message: "Raum verworfen!"
      })
      this.roomName = '';
      this.floorNumber = '';
    },
    // Öffnet die Detailansicht eines Raumes
    openRoomDetails(details) {
      this.newDoorFlag = false
      this.detailPopup = true
      this.selectedRoom = details
      this.doorSearchResult = this.selectedRoom['doorList']
      this.sortDoorList()
    },
    // Fügt eine Tür zu einem Raum hinzu.
    async addDoorToRoom(room, doors) {
      // Das Feld für die Raumnummer muss geändert werden damit Http request geht
      const arrayLength = doors.length;
      for (let i = 0; i < arrayLength; i++) {
        const door = {
          "credentialList": doors[i]["credentialList"],
          "doorName": doors[i]["doorName"]
        }
        //aktualisiert das Frontend
        room["doorList"].push(door)
      }

      const roomApi = {
        "roomName": room["name"],
        "doorList": room["doorList"]
      }
      this.sortDoorList()
      await api.floorplan.addDoorToRoom(roomApi)
      await this.syncDoors()
      this.selectedDoors = []
    },
    allAvailableDoors(building) {
      console.log(building)
    },
    // Öffnet die Detailansicht einer Tür
    async openDoorDetails(door) {
      this.selectedDoor = door
      //lädt das array vom HTTP response mit den Gebäuden und ihren Feldern in ein array
      this.selectedDoorConfig = await api.floorplan.getDoorConfig(this.selectedDoor["doorName"])
      this.detailPopup = false;
      this.showDoorDetails = true;
    },
    openRoomgroupPage() {
      this.router.push({name: 'Raum-Gruppierungen', params: {id: this.selectedBuilding.id}})
    },
    handleGroupClick(group) {
      if (this.selectedGroup === group) {
        this.selectedGroup = ""; // Setze Zuweisung zurück
        this.searchRoomName = ""; // setzt Suchleiste zurück
        this.roomSearchResult = this.selectedFloor["roomList"]
      } else {
        this.selectedGroup = group; // Weise Zu
        this.searchRoomName = ""; // setzt Suchleiste zurück
        this.roomSearchResult = this.selectedGroup["roomList"]
      }
    },
    async deleteDoorFromRoom(room, door) {
      this.selectedRoom["doorList"] = room["doorList"].filter(x => x.doorName !== door["doorName"])
      const roomApi = {
        "roomName": room["name"],
        "deletedDoor": door

      }
      await api.floorplan.deleteDoorFromRoom(roomApi)
      await this.syncDoors()
    },
    async createIssuerList(credentialName) {
      // IssuerListe wird generiert
      const issuerList = []
      const response = await axios.get('/api/userList')
      const userListLength = response.data.length
      for (let i = 0; i < userListLength; i++) {
        const credentialListLength = response.data[i].issuerCredentials.length
        for (let j = 0; j < credentialListLength; j++) {
          if (response.data[i].issuerCredentials[j].name === credentialName) {
            response.data[i]["fullname"] = response.data[i].firstname + " " + response.data[i].lastname
            issuerList.push(response.data[i])
          }
        }
      }
      return (issuerList)
    },
    async onSubmitDeleteDoor(doors) {
      // Das Feld für die Raumnummer muss geändert werden damit Http request geht
      const arrayLength = doors.length;
      for (let i = 0; i < arrayLength; i++) {
        const door = {
          "credentialList": doors[i]["credentialList"],
          "doorName": doors[i]["doorName"]
        }
        await api.floorplan.deleteDoor(door)
      }
      await this.syncDoors()
      this.selectedDeleteDoors = []
    },
    cancelDeleteDoor() {
      this.selectedDeleteDoors = []
      this.enableStandardView();
    },
    async onSubmitChangeRoom() {
      const room = {
        "roomName": this.selectedRoom.name,
        "newName": this.roomName,
        "doorList": this.selectedRoom.doorList,
        "floor": this.newRoomFloor.id,
      }

      const response = await fetch('/api/changeRoom', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(room)
      });
      if (response.status !== 403) {
        await this.syncBuildings()
        // Das feld im floorplan heißt anders als das Feld im Raum
        room["oldName"] = room["roomName"]
        room["name"] = room["newName"]
        delete room["roomName"]
        await this.syncBuildings();
        this.selectedFloor.roomList = this.selectedFloor.roomList.filter(x => x.name !== room.oldName)
        //aktualisiert die Etage in der der Raum hinzugefügt wird
        const index = this.selectedBuilding.floorList.findIndex(e => e.id === this.newRoomFloor.id)
        this.selectedBuilding.floorList[index].roomList.push(room)
        this.roomName = "";
        this.newRoomBuilding = "";
        this.newRoomFloor = "";
        this.selectedRoom = "";
        this.enableStandardView();
      } else {
        this.$q.notify({
          position: "center",
          color: 'red',
          textColor: 'white',
          icon: 'error',
          message: "Raum " + this.roomName.toUpperCase() + " existiert bereits."
        })
      }


    },
    cancelChangeRoom() {
      this.roomName = "";
      this.newRoomBuilding = "";
      this.newRoomFloor = "";
      this.selectedRoom = "";
      this.enableStandardView();
    },
    async deleteRoom(room) {
      const group = this.selectedGroup
      const groupsOfRoom = []
      let arrayLength = this.groupStore.roomGroups.length
      // looks through all existing groups and searches for the room

      for (let i = 0; i < arrayLength; i++) {
        let roomListLength = this.groupStore.roomGroups[i].roomList.length
        // searches in the roomLists of the Groups
        for (let j = 0; j < roomListLength; j++) {
          if (this.groupStore.roomGroups[i].roomList[j].name === room.name) {
            await this.groupStore.setSelectedGroup(this.groupStore.roomGroups[i])
            const updatedGroup = this.groupStore.roomGroups[i].roomList.filter( x => x.name !== room.name).map(x => x.name)
            await this.groupStore.requestUpdateRooms(updatedGroup).then().catch()
            roomListLength -= 1
          }
        }
      }
      await this.groupStore.setSelectedGroup(null)
      await api.floorplan.deleteRoom(room)
      // Das feld im floorplan heißt anders als das Feld im Raum
      room["name"] = room["roomName"]
      delete room["roomName"]
      await this.syncBuildings();
      this.selectedFloor.roomList = this.selectedFloor.roomList.filter(x => x.name !== room.name)
      this.roomSearchResult = this.roomSearchResult.filter(x => x.name !== room.name)
      this.selectedRoom = "";
    },
    // Sortiert die Raumliste lexikographisch
    sortRoomList() {
      //sortiert die List der Räume
      const floorListLength = this.selectedBuilding.floorList.length
      for (let i = 0; i < floorListLength; i++) {
        this.selectedBuilding.floorList[i].roomList = this.selectedBuilding.floorList[i].roomList.sort((a, b) => (a.name > b.name) ? 1 : ((b.name > a.name) ? -1 : 0))
      }
    },
    // sortiert die Türliste lexikographisch
    sortDoorList() {
      //sortiert die List der Räume
      const floorListLength = this.selectedBuilding.floorList.length
      for (let i = 0; i < floorListLength; i++) {
        this.selectedRoom.doorList = this.selectedRoom.doorList.sort((a, b) => (a.doorName > b.doorName) ? 1 : ((b.doorName > a.doorName) ? -1 : 0))
      }
    },
    configureRoomGroup(group) {
      this.groupToBeEdited = group;
      this.newDoorFlag = false;
      this.doorIdentifier = "placeHolder";
      this.view = 'door';
    },
    chooseSavingOption() {
      if (this.groupToBeEdited === '') {
        this.saveDoor()
      } else {
        this.saveRoomGroup()
      }
    },
    async saveRoomGroup() {
      this.groupToBeEdited.roomList.forEach((room) => {
        room.doorList.forEach((door) => {
          this.doorIdentifier = door.doorName;
          this.saveDoor();
        })
      })
      this.resetAddDoor();
      this.enableStandardView();
      this.selectedDoor = ""
      this.credentialList = []
      await this.syncDoors()
    },
    sortList(list) {
      //sortiert die List der Räume
      const listLength = list.length
      for (let i = 0; i < listLength; i++) {
        list = list.sort((a, b) => (a.name > b.name) ? 1 : ((b.name > a.name) ? -1 : 0))
      }
      return list
    },
    searchRoom(letters, searchResult, list) {
      let result;
      if (letters !== "") {
        let newList = []
        const listLength = list.length
        for (let i = 0; i < listLength; i++) {
          if (list[i].name.toLowerCase().includes(letters.toLowerCase())) {
            newList.push(list[i])
          }
        }
        newList = this.sortList(newList)
        result = {"newList": newList, "oldList": list}
        return result = {"newList": newList, "oldList": list}
      } else {
        return result = {"newList": list, "oldList": list}
      }
    },
    searchDoor(letters, searchResult, list) {
      let result;
      if (letters !== "") {
        let newList = []
        const listLength = list.length
        for (let i = 0; i < listLength; i++) {
          if (list[i].doorName.toLowerCase().includes(letters.toLowerCase())) {
            newList.push(list[i])
          }
        }
        newList = this.sortList(newList)
        result = {"newList": newList, "oldList": list}
        return result = {"newList": newList, "oldList": list}
      } else {
        return result = {"newList": list, "oldList": list}
      }
    }
  },
}

</script>

<style scoped>
.add-door-container {

  display: flex;

  justify-content: start;

  align-items: start;

  flex-direction: column;

  max-width: 40vw;

  padding: 20px;

  background-color: #f0f0f0;

  border: 1px solid #ccc;

  border-radius: 5px;

  height: 80vh;

  margin: auto;

  flex-direction: column;

}

.my-menu-link {
  color: white;
  background: lightgray;
}


.add-credential-to-door-container {

  display: flex;

  justify-content: start;

  align-items: start;

  flex-direction: column;

  max-width: 25vw;

  padding: 20px;

  background-color: #f0f0f0;

  border: 1px solid #ccc;

  border-radius: 5px;

  height: 80vh;

  margin: auto;

  flex-direction: column;

}

.small-space {
  margin-top: 10px;
}

.big-space {
  margin-top: 30px;
}
</style>