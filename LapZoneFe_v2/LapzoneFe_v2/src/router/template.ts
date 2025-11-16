import { createRouter, createWebHistory } from 'vue-router'

const templateRouter = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    // Template routes are now hidden/disabled
    // Uncomment to enable template demo pages for reference
    // {
    //   path: '/template',
    //   redirect: '/template/ecommerce'
    // },
    // {
    //   path: '/template/ecommerce',
    //   name: 'TemplateEcommerce',
    //   component: () => import('../views/Ecommerce.vue'),
    //   meta: {
    //     title: 'eCommerce Dashboard',
    //     isTemplate: true
    //   },
    // },
    // All template routes are commented out to hide them
    // Uncomment if you need to reference template pages
    // {
    //   path: '/template/calendar',
    //   name: 'TemplateCalendar',
    //   component: () => import('../views/Others/Calendar.vue'),
    //   meta: {
    //     title: 'Calendar',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/profile',
    //   name: 'TemplateProfile',
    //   component: () => import('../views/Others/UserProfile.vue'),
    //   meta: {
    //     title: 'Profile',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/form-elements',
    //   name: 'TemplateFormElements',
    //   component: () => import('../views/Forms/FormElements.vue'),
    //   meta: {
    //     title: 'Form Elements',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/basic-tables',
    //   name: 'TemplateBasicTables',
    //   component: () => import('../views/Tables/BasicTables.vue'),
    //   meta: {
    //     title: 'Basic Tables',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/line-chart',
    //   name: 'TemplateLineChart',
    //   component: () => import('../views/Chart/LineChart/LineChart.vue'),
    //   meta: {
    //     title: 'Line Chart',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/bar-chart',
    //   name: 'TemplateBarChart',
    //   component: () => import('../views/Chart/BarChart/BarChart.vue'),
    //   meta: {
    //     title: 'Bar Chart',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/alerts',
    //   name: 'TemplateAlerts',
    //   component: () => import('../views/UiElements/Alerts.vue'),
    //   meta: {
    //     title: 'Alerts',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/avatars',
    //   name: 'TemplateAvatars',
    //   component: () => import('../views/UiElements/Avatars.vue'),
    //   meta: {
    //     title: 'Avatars',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/badge',
    //   name: 'TemplateBadge',
    //   component: () => import('../views/UiElements/Badges.vue'),
    //   meta: {
    //     title: 'Badge',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/buttons',
    //   name: 'TemplateButtons',
    //   component: () => import('../views/UiElements/Buttons.vue'),
    //   meta: {
    //     title: 'Buttons',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/images',
    //   name: 'TemplateImages',
    //   component: () => import('../views/UiElements/Images.vue'),
    //   meta: {
    //     title: 'Images',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/videos',
    //   name: 'TemplateVideos',
    //   component: () => import('../views/UiElements/Videos.vue'),
    //   meta: {
    //     title: 'Videos',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/blank',
    //   name: 'TemplateBlank',
    //   component: () => import('../views/Pages/BlankPage.vue'),
    //   meta: {
    //     title: 'Blank',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/error-404',
    //   name: 'Template404Error',
    //   component: () => import('../views/Errors/FourZeroFour.vue'),
    //   meta: {
    //     title: '404 Error',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/signin',
    //   name: 'TemplateSignin',
    //   component: () => import('../views/Auth/Signin.vue'),
    //   meta: {
    //     title: 'Signin',
    //     isTemplate: true
    //   },
    // },
    // {
    //   path: '/template/signup',
    //   name: 'TemplateSignup',
    //   component: () => import('../views/Auth/Signup.vue'),
    //   meta: {
    //     title: 'Signup',
    //     isTemplate: true
    //   },
    // },
  ],
})

export default templateRouter

