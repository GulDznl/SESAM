import { createRouter, createWebHistory } from 'vue-router'
import StartView from '../views/Start.vue'
import Page2View from '../views/Imprint.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: StartView
    },
    {
      path: '/impressum',
      name: 'Impressum',
      component: Page2View
    }
  ]
})

router.beforeEach((to) => {
  // Something which should be executed before each routing
})

export default router
