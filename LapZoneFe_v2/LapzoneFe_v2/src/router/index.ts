import { createRouter, createWebHistory } from 'vue-router'
import appRouter from './app'
import templateRouter from './template'
import adminRouter from './admin'
import { authService } from '../services'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { left: 0, top: 0 }
  },
  routes: [
    // Default redirect to app
    {
      path: '/',
      redirect: '/app'
    },
    // App routes
    ...appRouter.options.routes,
    // Template routes  
    ...templateRouter.options.routes,
    // Admin routes
    ...adminRouter.options.routes,
  ],
})

export default router

router.beforeEach(async (to, from, next) => {
  // Set document title
  if (to.meta.isApp) {
    document.title = `${to.meta.title} | LapZone - Cửa hàng laptop`
  } else if (to.meta.isTemplate) {
    document.title = `Vue.js ${to.meta.title} | TailAdmin - Vue.js Tailwind CSS Dashboard Template`
  } else if (to.meta.isAdmin) {
    document.title = `${to.meta.title} | Admin - LapZone`
  } else {
    document.title = 'LapZone - Cửa hàng laptop'
  }

  // Helper function to show toast
  const showToast = (message: string, type: 'error' | 'warning' | 'info' | 'success' = 'warning') => {
    const event = new CustomEvent('show-toast', {
      detail: {
        type,
        message,
        duration: 4000
      }
    })
    window.dispatchEvent(event)
  }

  // Auth guard
  const requiresAuth = to.meta.requiresAuth === true
  const allowedRoles = to.meta.roles as string[] | undefined
  
  if (requiresAuth) {
    const isAuthenticated = authService.isAuthenticated()
    
    if (!isAuthenticated) {
      // Show toast and redirect to login
      showToast('Trang này yêu cầu đăng nhập. Vui lòng đăng nhập để tiếp tục.', 'warning')
      next({ path: '/app/login', query: { redirect: to.fullPath } })
      return
    }

    // Role-based access control
    if (allowedRoles && allowedRoles.length > 0) {
      const user = authService.getCurrentUser()
      if (user) {
        const userRole = user.role || 'CUSTOMER'
        
        if (!allowedRoles.includes(userRole)) {
          // Show toast error
          showToast('Bạn không có quyền truy cập trang này.', 'error')
          next({ path: '/app', replace: true })
          return
        }
      } else {
        showToast('Vui lòng đăng nhập để tiếp tục.', 'warning')
        next({ path: '/app/login', query: { redirect: to.fullPath } })
        return
      }
    }
  }

  next()
})
