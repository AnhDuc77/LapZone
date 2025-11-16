<template>
  <div class="inline-flex items-center">
    <img 
      v-if="shouldUseDark"
      :src="logoDark" 
      alt="LapZone Logo" 
      :class="sizeClass"
    />
    <img 
      v-else 
      :src="logo" 
      alt="LapZone Logo" 
      :class="sizeClass"
    />
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import logo from '@/icons/logo/logo.svg'
import logoDark from '@/icons/logo/logoDark.svg'

const props = withDefaults(defineProps<{
  dark?: boolean
  size?: 'sm' | 'md' | 'lg' | 'xl' | '2xl' | '3xl'
}>(), {
  size: 'md'
})

const isDarkMode = ref(false)

const shouldUseDark = computed(() => {
  if (props.dark !== undefined) return props.dark
  return isDarkMode.value
})

const sizeClass = computed(() => {
  const sizes = {
    sm: 'h-8 w-auto',
    md: 'h-16 w-auto',
    lg: 'h-24 w-auto',
    xl: 'h-32 w-auto',
    '2xl': 'h-40 w-auto',
    '3xl': 'h-64 w-auto'
  }
  return sizes[props.size]
})

onMounted(() => {
  isDarkMode.value = document.documentElement.classList.contains('dark')
  
  // Watch for theme changes
  const observer = new MutationObserver(() => {
    isDarkMode.value = document.documentElement.classList.contains('dark')
  })
  
  observer.observe(document.documentElement, {
    attributes: true,
    attributeFilter: ['class']
  })
})
</script>

