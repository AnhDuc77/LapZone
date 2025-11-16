import { createRouter, createWebHistory } from 'vue-router'

const adminRouter = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/admin',
      redirect: '/admin/dashboard'
    },
    {
      path: '/admin/dashboard',
      name: 'AdminDashboard',
      component: () => import('../views/admin/Dashboard.vue'),
      meta: {
        title: 'Dashboard',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/products',
      name: 'AdminProducts',
      component: () => import('../views/admin/Products.vue'),
      meta: {
        title: 'Quản lý sản phẩm',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/products/new',
      name: 'AdminProductNew',
      component: () => import('../views/admin/ProductDetail.vue'),
      meta: {
        title: 'Thêm sản phẩm mới',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/products/:id',
      name: 'AdminProductDetail',
      component: () => import('../views/admin/ProductDetail.vue'),
      meta: {
        title: 'Chi tiết sản phẩm',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/users',
      name: 'AdminUsers',
      component: () => import('../views/admin/Users.vue'),
      meta: {
        title: 'Quản lý người dùng',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/brands',
      name: 'AdminBrands',
      component: () => import('../views/admin/Brands.vue'),
      meta: {
        title: 'Quản lý thương hiệu',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/categories',
      name: 'AdminCategories',
      component: () => import('../views/admin/Categories.vue'),
      meta: {
        title: 'Quản lý danh mục',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/orders',
      name: 'AdminOrders',
      component: () => import('../views/admin/Orders.vue'),
      meta: {
        title: 'Quản lý đơn hàng',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/orders/:id',
      name: 'AdminOrderDetail',
      component: () => import('../views/admin/OrderDetail.vue'),
      meta: {
        title: 'Chi tiết đơn hàng',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/stats',
      name: 'AdminStats',
      component: () => import('../views/admin/Stats.vue'),
      meta: {
        title: 'Thống kê',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/notifications',
      name: 'AdminNotifications',
      component: () => import('../views/admin/Notifications.vue'),
      meta: {
        title: 'Quản lý thông báo',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
    {
      path: '/admin/profile',
      name: 'AdminProfile',
      component: () => import('../views/admin/Profile.vue'),
      meta: {
        title: 'Hồ sơ',
        isAdmin: true,
        requiresAuth: true,
        roles: ['ADMIN']
      },
    },
  ],
})

export default adminRouter

