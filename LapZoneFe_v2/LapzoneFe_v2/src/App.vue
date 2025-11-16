<template>
  <div>
    <!-- App Layout -->
    <div v-if="isAppRoute">
      <RouterView />
      <FloatingActions />
    </div>
    
    <!-- Template Layout -->
    <ThemeProvider v-else-if="isTemplateRoute">
      <SidebarProvider>
        <RouterView />
      </SidebarProvider>
    </ThemeProvider>
    
    <!-- Admin Layout -->
    <ThemeProvider v-else-if="isAdminRoute">
      <SidebarProvider>
        <RouterView />
      </SidebarProvider>
    </ThemeProvider>
    
    <!-- Default Layout -->
    <div v-else>
      <RouterView />
    </div>
    
    <!-- Toast Notification -->
    <Toast />
    
    <!-- Confirm Dialog -->
    <Confirm />
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import ThemeProvider from './components/layout/ThemeProvider.vue'
import SidebarProvider from './components/layout/SidebarProvider.vue'
import Toast from './components/app/Toast.vue'
import Confirm from './components/app/Confirm.vue'
import FloatingActions from './components/app/FloatingActions.vue'

const route = useRoute()

const isAppRoute = computed(() => {
  return route.meta.isApp === true
})

const isTemplateRoute = computed(() => {
  return route.meta.isTemplate === true
})

const isAdminRoute = computed(() => {
  return route.meta.isAdmin === true
})
</script>
