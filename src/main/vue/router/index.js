import { createRouter, createWebHistory } from 'vue-router'
import StartView from '../views/Start.vue'
import Page2View from '../views/Floorplan.vue'
import Page3View from '../views/Credentials.vue'
import Page4View from '../views/Imprint.vue'
import Page5View from '../views/schemeAdministration/CredentialSchemes.vue'
import Page6View from '../views/Publisher.vue'
import Page7View from '../views/Admin.vue'
import Register from '../views/Register.vue'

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
      path: '/admin',
      name: 'Admin-Seite',
      component: Page7View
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
    }
  ]
})

router.beforeEach((to) => {
  // Something which should be executed before each routing
})

export default router
