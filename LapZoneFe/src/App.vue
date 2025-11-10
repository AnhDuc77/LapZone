<template>
  <div>
    <!-- App Layout -->
    <div v-if="isAppRoute">
      <RouterView />
    </div>
    
    <!-- Template Layout -->
    <ThemeProvider v-else-if="isTemplateRoute">
      <SidebarProvider>
        <RouterView />
      </SidebarProvider>
    </ThemeProvider>
    
    <!-- Default Layout -->
    <div v-else>
      <RouterView />
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import ThemeProvider from './template/components/layout/ThemeProvider.vue'
import SidebarProvider from './template/components/layout/SidebarProvider.vue'

const route = useRoute()

const isAppRoute = computed(() => {
  return route.meta.isApp === true
})

const isTemplateRoute = computed(() => {
  return route.meta.isTemplate === true
})
</script>
