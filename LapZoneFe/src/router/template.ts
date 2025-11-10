import { createRouter, createWebHistory } from 'vue-router'

const templateRouter = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { left: 0, top: 0 }
  },
  routes: [
    {
      path: '/template',
      redirect: '/template/ecommerce'
    },
    {
      path: '/template/ecommerce',
      name: 'TemplateEcommerce',
      component: () => import('../template/views/Ecommerce.vue'),
      meta: {
        title: 'eCommerce Dashboard',
        isTemplate: true
      },
    },
    {
      path: '/template/calendar',
      name: 'TemplateCalendar',
      component: () => import('../template/views/Others/Calendar.vue'),
      meta: {
        title: 'Calendar',
        isTemplate: true
      },
    },
    {
      path: '/template/profile',
      name: 'TemplateProfile',
      component: () => import('../template/views/Others/UserProfile.vue'),
      meta: {
        title: 'Profile',
        isTemplate: true
      },
    },
    {
      path: '/template/form-elements',
      name: 'TemplateFormElements',
      component: () => import('../template/views/Forms/FormElements.vue'),
      meta: {
        title: 'Form Elements',
        isTemplate: true
      },
    },
    {
      path: '/template/basic-tables',
      name: 'TemplateBasicTables',
      component: () => import('../template/views/Tables/BasicTables.vue'),
      meta: {
        title: 'Basic Tables',
        isTemplate: true
      },
    },
    {
      path: '/template/line-chart',
      name: 'TemplateLineChart',
      component: () => import('../template/views/Chart/LineChart/LineChart.vue'),
      meta: {
        title: 'Line Chart',
        isTemplate: true
      },
    },
    {
      path: '/template/bar-chart',
      name: 'TemplateBarChart',
      component: () => import('../template/views/Chart/BarChart/BarChart.vue'),
      meta: {
        title: 'Bar Chart',
        isTemplate: true
      },
    },
    {
      path: '/template/alerts',
      name: 'TemplateAlerts',
      component: () => import('../template/views/UiElements/Alerts.vue'),
      meta: {
        title: 'Alerts',
        isTemplate: true
      },
    },
    {
      path: '/template/avatars',
      name: 'TemplateAvatars',
      component: () => import('../template/views/UiElements/Avatars.vue'),
      meta: {
        title: 'Avatars',
        isTemplate: true
      },
    },
    {
      path: '/template/badge',
      name: 'TemplateBadge',
      component: () => import('../template/views/UiElements/Badges.vue'),
      meta: {
        title: 'Badge',
        isTemplate: true
      },
    },
    {
      path: '/template/buttons',
      name: 'TemplateButtons',
      component: () => import('../template/views/UiElements/Buttons.vue'),
      meta: {
        title: 'Buttons',
        isTemplate: true
      },
    },
    {
      path: '/template/images',
      name: 'TemplateImages',
      component: () => import('../template/views/UiElements/Images.vue'),
      meta: {
        title: 'Images',
        isTemplate: true
      },
    },
    {
      path: '/template/videos',
      name: 'TemplateVideos',
      component: () => import('../template/views/UiElements/Videos.vue'),
      meta: {
        title: 'Videos',
        isTemplate: true
      },
    },
    {
      path: '/template/blank',
      name: 'TemplateBlank',
      component: () => import('../template/views/Pages/BlankPage.vue'),
      meta: {
        title: 'Blank',
        isTemplate: true
      },
    },
    {
      path: '/template/error-404',
      name: 'Template404Error',
      component: () => import('../template/views/Errors/FourZeroFour.vue'),
      meta: {
        title: '404 Error',
        isTemplate: true
      },
    },
    {
      path: '/template/signin',
      name: 'TemplateSignin',
      component: () => import('../template/views/Auth/Signin.vue'),
      meta: {
        title: 'Signin',
        isTemplate: true
      },
    },
    {
      path: '/template/signup',
      name: 'TemplateSignup',
      component: () => import('../template/views/Auth/Signup.vue'),
      meta: {
        title: 'Signup',
        isTemplate: true
      },
    },
  ],
})

export default templateRouter

