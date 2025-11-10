import { createRouter, createWebHistory } from 'vue-router'
import appRouter from './app'
import templateRouter from './template'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { left: 0, top: 0 }
  },
  routes: [
    // App routes
    ...appRouter.options.routes,
    // Template routes  
    ...templateRouter.options.routes,
    // Default redirect to app
    {
      path: '/',
      redirect: '/app'
    }
  ],
})

export default router

router.beforeEach((to, from, next) => {
  if (to.meta.isApp) {
    document.title = `${to.meta.title} | LapZone - Cửa hàng laptop`
  } else if (to.meta.isTemplate) {
    document.title = `Vue.js ${to.meta.title} | TailAdmin - Vue.js Tailwind CSS Dashboard Template`
  } else {
    document.title = 'LapZone - Cửa hàng laptop'
  }
  next()
})
