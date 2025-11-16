import { createRouter, createWebHistory } from 'vue-router'

const appRouter = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/app',
      name: 'AppHome',
      component: () => import('../views/app/Home.vue'),
      meta: {
        title: 'LapZone - Cửa hàng laptop',
        isApp: true
      },
    },
    {
      path: '/app/login',
      name: 'AppLogin',
      component: () => import('../views/app/Auth/Login.vue'),
      meta: {
        title: 'Đăng nhập',
        isApp: true
      },
    },
    {
      path: '/app/register',
      name: 'AppRegister',
      component: () => import('../views/app/Auth/Register.vue'),
      meta: {
        title: 'Đăng ký',
        isApp: true
      },
    },
    {
      path: '/app/forgot-password',
      name: 'AppForgotPassword',
      component: () => import('../views/app/Auth/ForgotPassword.vue'),
      meta: {
        title: 'Quên mật khẩu',
        isApp: true
      },
    },
    {
      path: '/app/reset-password',
      name: 'AppResetPassword',
      component: () => import('../views/app/Auth/ResetPassword.vue'),
      meta: {
        title: 'Đặt lại mật khẩu',
        isApp: true
      },
    },
    {
      path: '/app/verify-email',
      name: 'AppVerifyEmail',
      component: () => import('../views/app/Auth/VerifyEmail.vue'),
      meta: {
        title: 'Xác thực email',
        isApp: true
      },
    },
    {
      path: '/app/oauth2/callback',
      name: 'OAuth2Callback',
      component: () => import('../views/app/Auth/OAuth2Callback.vue'),
      meta: {
        title: 'Xử lý đăng nhập',
        isApp: true
      },
    },
    {
      path: '/app/products',
      name: 'AppProducts',
      component: () => import('../views/app/Products.vue'),
      meta: {
        title: 'Sản phẩm',
        isApp: true
      },
    },
    {
      path: '/app/products/:id',
      name: 'AppProductDetail',
      component: () => import('../views/app/ProductDetail.vue'),
      meta: {
        title: 'Chi tiết sản phẩm',
        isApp: true
      },
    },
    {
      path: '/app/cart',
      name: 'AppCart',
      component: () => import('../views/app/Cart.vue'),
      meta: {
        title: 'Giỏ hàng',
        isApp: true,
        requiresAuth: true
      },
    },
    {
      path: '/app/checkout',
      name: 'AppCheckout',
      component: () => import('../views/app/Checkout.vue'),
      meta: {
        title: 'Thanh toán',
        isApp: true,
        requiresAuth: true
      },
    },
    {
      path: '/app/profile',
      name: 'AppProfile',
      component: () => import('../views/app/Profile.vue'),
      meta: {
        title: 'Hồ sơ cá nhân',
        isApp: true,
        requiresAuth: true
      },
    },
    {
      path: '/app/about',
      name: 'AppAbout',
      component: () => import('../views/app/About.vue'),
      meta: {
        title: 'Giới thiệu',
        isApp: true
      },
    },
    {
      path: '/app/policy',
      name: 'AppPolicy',
      component: () => import('../views/app/Policy.vue'),
      meta: {
        title: 'Chính sách',
        isApp: true
      },
    },
    {
      path: '/app/support',
      name: 'AppSupport',
      component: () => import('../views/app/Support.vue'),
      meta: {
        title: 'Hỗ trợ',
        isApp: true
      },
    },
    {
      path: '/app/contact',
      name: 'AppContact',
      component: () => import('../views/app/Contact.vue'),
      meta: {
        title: 'Liên hệ',
        isApp: true
      },
    },
    // Employee routes - TODO: Create these pages
    // {
    //   path: '/app/employee/products',
    //   name: 'EmployeeProducts',
    //   component: () => import('../views/employee/Products.vue'),
    //   meta: {
    //     title: 'Quản lý sản phẩm',
    //     isApp: true,
    //     requiresAuth: true,
    //     roles: ['EMPLOYEE', 'ADMIN']
    //   },
    // },
    // {
    //   path: '/app/employee/orders',
    //   name: 'EmployeeOrders',
    //   component: () => import('../views/employee/Orders.vue'),
    //   meta: {
    //     title: 'Quản lý đơn hàng',
    //     isApp: true,
    //     requiresAuth: true,
    //     roles: ['EMPLOYEE', 'ADMIN']
    //   },
    // },
    // {
    //   path: '/app/employee/stats',
    //   name: 'EmployeeStats',
    //   component: () => import('../views/employee/Stats.vue'),
    //   meta: {
    //     title: 'Thống kê bán hàng',
    //     isApp: true,
    //     requiresAuth: true,
    //     roles: ['EMPLOYEE', 'ADMIN']
    //   },
    // },
    // Admin routes - TODO: Create these pages
    // {
    //   path: '/app/admin',
    //   name: 'AdminDashboard',
    //   component: () => import('../views/admin/Dashboard.vue'),
    //   meta: {
    //     title: 'Admin Dashboard',
    //     isApp: true,
    //     requiresAuth: true,
    //     roles: ['ADMIN']
    //   },
    // },
  ],
})

export default appRouter
