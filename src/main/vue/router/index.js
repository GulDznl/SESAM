import { createRouter, createWebHistory } from 'vue-router'
import AddDoor from '../views/AddDoor.vue'
import StartView from '../views/Start.vue'
import Page2View from '../views/Floorplan.vue'
import Page3View from '../views/credentialPage/Credentials.vue'
import Page4View from '../views/Imprint.vue'
import Page5View from '../views/schemeAdministration/CredentialSchemes.vue'
import Page6View from '../views/Publisher.vue'
import Page7View from '../views/Admin.vue'
import Register from '../views/Register.vue'
import Passwort_Vergessen from "../views/Forgot.vue"
import Passwort_Zuruecksetzen from "../views/ResetPassword.vue"
import NoAccess from "../views/NoAccess.vue"
import Profile from "../views/Profile.vue"
import Page9View from "../views/CanvasComponent.vue"
import Page10View from "../views/Roomgroups.vue"
import ToDos from "../views/ToDo.vue"

import {useUserStore} from "@/main/vue/stores/users";


const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: StartView
    },
    {
      path: '/floorplan',
      name: 'RAUMPLAN',
      component: Page2View
    },
    {
      path: '/credentials',
      name: 'CREDENTIALS',
      component: Page3View
    },
    {
      path: '/imprint',
      name: 'IMPRESSUM',
      component: Page4View
    },
    {
      path: '/credentialSchemes',
      name: 'SCHEMAS',
      component: Page5View,
      meta: {requiresAuth: true}
    },
    {
      path: '/publisher/:selectedCredentialID',
      name: 'issue-credential-id',
      component: Page6View,
      props: true,
      meta: {requiresAuth: true}
    },
    {
      path: '/admin',
      name: 'Admin-Seite',
      component: Page7View,
      meta: {requiresAuth: true}
    },
    {
        path: '/publisher',
        name: 'Herausgeber-Seite',
        component: Page6View,
      meta: {requiresAuth: true}
    },
    {
      path: '/register',
      name: 'Register',
      component: Register
    },
    {
      path: '/forgot_password',
      name: 'Passwort_Vergessen',
      component: Passwort_Vergessen
    },
    {
      path: '/reset_password',
      name: 'Passwort_Zuruecksetzen',
      component: Passwort_Zuruecksetzen
    },
    {
      path: '/canvas',
      name: 'RaumplanAnsicht',
      component: Page9View
    },
    {
      path: '/addDoor/:roomName',
      name: 'addDoor',
      component: AddDoor
    },
    {
      path: '/no_access',
      name: 'No_Access',
      component: NoAccess
    },
    {
      path: '/profile',
      name: 'Profile',
      component: Profile,
      meta: {requiresAuth: true}
    },
    {
      path: '/room_groups/:id',
      name: 'Raum-Gruppierungen',
      component: Page10View,
      props:true
    },
    {
      path: '/todos',
      name: 'ToDos',
      component: ToDos,
      meta: {requiresAuth: true}
    }
  ]
})

router.beforeEach((to) => {
  const userStore = useUserStore()
  if (to.meta.requiresAuth && !userStore.authenticated) {
    return '/'
  }
})

export default router
