<template>
  <router-link to="/admin/dashboard" class="flex items-center space-x-3">
    <img class="dark:hidden h-8 w-auto" src="/images/logo/logo.svg" alt="LapZone Logo" />
    <img class="hidden dark:block h-8 w-auto" src="/images/logo/logo-dark.svg" alt="LapZone Logo" />
    <div class="hidden lg:block">
      <span class="text-base font-bold text-gray-900 dark:text-white">LapZone</span>
      <p class="text-xs text-gray-500 dark:text-gray-400">Hệ thống quản lý</p>
    </div>
  </router-link>
</template>

<script setup>
import { RouterLink } from 'vue-router'
</script>
