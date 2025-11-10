<template>
  <div class="bg-white shadow-sm border-b">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex justify-between items-center h-16">
        <div class="flex items-center">
          <router-link to="/app" class="text-2xl font-bold text-gray-900 hover:text-blue-600">
            LapZone
          </router-link>
          <span class="ml-2 text-sm text-gray-500">Cửa hàng laptop</span>
        </div>
        <nav class="flex space-x-8">
          <router-link 
            to="/app" 
            class="text-gray-700 hover:text-blue-600 transition-colors"
            :class="{ 'text-blue-600 font-semibold': $route.path === '/app' }"
          >
            Trang chủ
          </router-link>
          <router-link 
            to="/app/products" 
            class="text-gray-700 hover:text-blue-600 transition-colors"
            :class="{ 'text-blue-600 font-semibold': $route.path === '/app/products' }"
          >
            Sản phẩm
          </router-link>
          <router-link 
            to="/app/cart" 
            class="text-gray-700 hover:text-blue-600 transition-colors"
            :class="{ 'text-blue-600 font-semibold': $route.path === '/app/cart' }"
          >
            Giỏ hàng
          </router-link>
          <router-link 
            to="/app/profile" 
            class="text-gray-700 hover:text-blue-600 transition-colors"
            :class="{ 'text-blue-600 font-semibold': $route.path === '/app/profile' }"
          >
            Hồ sơ
          </router-link>
          <router-link 
            to="/template/ecommerce" 
            class="text-blue-600 hover:text-blue-800 transition-colors"
          >
            Template Demo
          </router-link>
        </nav>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
// App Header Component
</script>

