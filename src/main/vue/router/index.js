import { createRouter, createWebHistory } from 'vue-router'
import StartView from '../views/Start.vue'
import Page2View from '../views/Floorplan.vue'
import Page3View from '../views/credentialPage/Credentials.vue'
import Page4View from '../views/Imprint.vue'
import Page5View from '../views/schemeAdministration/CredentialSchemes.vue'
import Page6View from '../views/Publisher.vue'
import Register from '../views/Register.vue'
import Page7View from "../views/Forgot.vue"
import Page8View from "../views/ResetPassword.vue"
import NoAccess from "../views/NoAccess.vue"
import Page9View from "../views/Profile.vue"
import Page10View from "../views/Roomgroups.vue"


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
      component: Page5View
    },
    {
      path: '/publisher/:selectedCredentialID',
      name: 'issue-credential-id',
      component: Page6View,
      props: true
    },
    {
        path: '/publisher',
        name: 'Herausgeber-Seite',
        component: Page6View
    },
    {
      path: '/register',
      name: 'Register',
      component: Register
    },
    {
      path: '/forgot_password',
      name: 'Passwort_Vergessen',
      component: Page7View
    },
    {
      path: '/reset_password',
      name: 'Passwort_Zuruecksetzen',
      component: Page8View
    },
    {
      path: '/no_access',
      name: 'No_Access',
      component: NoAccess
    },
    {
      path: '/profile',
      name: 'Profil',
      component: Page9View
    },
    {
      path: '/room_groups/:id',
      name: 'Raum-Gruppierungen',
      component: Page10View,
      props:true
    }
  ]
})

router.beforeEach((to) => {
  // Something which should be executed before each routing
})

export default router
