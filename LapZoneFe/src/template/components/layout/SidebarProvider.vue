<template>
  <slot></slot>
</template>

<script setup lang="ts">
import { useSidebarProvider } from '@/template/composables/useSidebar'

useSidebarProvider()
</script>
