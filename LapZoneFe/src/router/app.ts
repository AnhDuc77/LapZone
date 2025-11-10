import { createRouter, createWebHistory } from 'vue-router'

const appRouter = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { left: 0, top: 0 }
  },
  routes: [
    {
      path: '/app',
      name: 'AppHome',
      component: () => import('../app/views/Home.vue'),
      meta: {
        title: 'LapZone - Cửa hàng laptop',
        isApp: true
      },
    },
    {
      path: '/app/products',
      name: 'AppProducts',
      component: () => import('../app/views/Products.vue'),
      meta: {
        title: 'Sản phẩm',
        isApp: true
      },
    },
    {
      path: '/app/products/:id',
      name: 'AppProductDetail',
      component: () => import('../app/views/ProductDetail.vue'),
      meta: {
        title: 'Chi tiết sản phẩm',
        isApp: true
      },
    },
    {
      path: '/app/cart',
      name: 'AppCart',
      component: () => import('../app/views/Cart.vue'),
      meta: {
        title: 'Giỏ hàng',
        isApp: true
      },
    },
            {
              path: '/app/profile',
              name: 'AppProfile',
              component: () => import('../app/views/Profile.vue'),
              meta: {
                title: 'Hồ sơ',
                isApp: true
              },
            },
            {
              path: '/app/about',
              name: 'AppAbout',
              component: () => import('../app/views/About.vue'),
              meta: {
                title: 'Giới thiệu',
                isApp: true
              },
            },
            {
              path: '/app/policy',
              name: 'AppPolicy',
              component: () => import('../app/views/Policy.vue'),
              meta: {
                title: 'Chính sách',
                isApp: true
              },
            },
            {
              path: '/app/support',
              name: 'AppSupport',
              component: () => import('../app/views/Support.vue'),
              meta: {
                title: 'Hỗ trợ',
                isApp: true
              },
            },
            {
              path: '/app/contact',
              name: 'AppContact',
              component: () => import('../app/views/Contact.vue'),
              meta: {
                title: 'Liên hệ',
                isApp: true
              },
            },
            {
              path: '/app/login',
              name: 'AppLogin',
              component: () => import('../app/views/Login.vue'),
              meta: {
                title: 'Đăng nhập',
                isApp: true
              },
            },
            {
              path: '/app/register',
              name: 'AppRegister',
              component: () => import('../app/views/Register.vue'),
              meta: {
                title: 'Đăng ký',
                isApp: true
              },
            },
  ],
})

export default appRouter
