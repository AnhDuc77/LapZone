import './assets/main.css'
// Import Swiper styles
import 'swiper/css'
import 'swiper/css/navigation'
import 'swiper/css/pagination'
import 'jsvectormap/dist/jsvectormap.css'
import 'flatpickr/dist/flatpickr.css'

import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import VueApexCharts from 'vue3-apexcharts'

// Initialize dark mode
const initDarkMode = () => {
  const savedTheme = localStorage.getItem('theme')
  const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches
  const htmlElement = document.documentElement
  
  if (savedTheme === 'dark' || (!savedTheme && prefersDark)) {
    htmlElement.classList.add('dark')
    htmlElement.style.colorScheme = 'dark'
    htmlElement.style.backgroundColor = '#111827'
  } else {
    htmlElement.classList.remove('dark')
    htmlElement.style.colorScheme = 'light'
    htmlElement.style.backgroundColor = '#f9fafb'
  }
}

// Initialize dark mode before app mounts
initDarkMode()

const app = createApp(App)

app.use(router)
app.use(VueApexCharts)

app.mount('#app')
