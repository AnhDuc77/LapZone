<template>
  <footer class="bg-gray-800 dark:bg-gray-900 text-white">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <div class="grid grid-cols-1 md:grid-cols-4 gap-8">
        <!-- Company Info -->
        <div class="space-y-4">
          <div class="flex items-center space-x-3">
            <Logo dark />
            <div>
              <h3 class="text-lg font-bold">LapZone</h3>
              <p class="text-sm text-gray-400">Cửa hàng laptop</p>
            </div>
          </div>
          <p class="text-gray-300 text-sm leading-relaxed">
            Cửa hàng laptop hàng đầu với chất lượng tốt nhất và giá cả hợp lý. 
            Chúng tôi cam kết mang đến những sản phẩm tốt nhất cho khách hàng.
          </p>
        </div>

        <!-- Products -->
        <div class="space-y-4">
          <h4 class="font-semibold text-white">Sản phẩm</h4>
          <ul class="space-y-2 text-sm">
            <li>
              <router-link to="/app/products" class="text-gray-300 hover:text-white transition-colors">
                Laptop Gaming
              </router-link>
            </li>
            <li>
              <router-link to="/app/products" class="text-gray-300 hover:text-white transition-colors">
                Laptop Văn phòng
              </router-link>
            </li>
            <li>
              <router-link to="/app/products" class="text-gray-300 hover:text-white transition-colors">
                Laptop Cao cấp
              </router-link>
            </li>
            <li>
              <router-link to="/app/products" class="text-gray-300 hover:text-white transition-colors">
                Phụ kiện
              </router-link>
            </li>
          </ul>
        </div>

        <!-- Support -->
        <div class="space-y-4">
          <h4 class="font-semibold text-white">Hỗ trợ</h4>
          <ul class="space-y-2 text-sm">
            <li>
              <router-link to="/app/contact" class="text-gray-300 hover:text-white transition-colors">
                Liên hệ
              </router-link>
            </li>
            <li>
              <router-link to="/app/policy" class="text-gray-300 hover:text-white transition-colors">
                Bảo hành
              </router-link>
            </li>
            <li>
              <router-link to="/app/support" class="text-gray-300 hover:text-white transition-colors">
                Hướng dẫn
              </router-link>
            </li>
            <li>
              <router-link to="/app/support" class="text-gray-300 hover:text-white transition-colors">
                FAQ
              </router-link>
            </li>
          </ul>
        </div>

        <!-- Contact -->
        <div class="space-y-4">
          <h4 class="font-semibold text-white">Liên hệ</h4>
          <div class="space-y-3 text-sm">
            <div class="flex items-center space-x-3">
              <svg class="w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"></path>
              </svg>
              <span class="text-gray-300">0395480412</span>
            </div>
            <div class="flex items-center space-x-3">
              <svg class="w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
              </svg>
              <span class="text-gray-300">info@lapzone.com</span>
            </div>
            <div class="flex items-start space-x-3">
              <svg class="w-4 h-4 text-gray-400 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
              </svg>
              <span class="text-gray-300">Số 1 Phạm Văn Bạch, Cầu Giấy, Hà Nội</span>
            </div>
          </div>
        </div>
      </div>

      <!-- Bottom -->
      <div class="border-t border-gray-700 mt-8 pt-8">
        <div class="flex flex-col md:flex-row justify-between items-center space-y-4 md:space-y-0">
          <p class="text-gray-400 text-sm">
            &copy; 2025 LapZone. Tất cả quyền được bảo lưu.
          </p>
          <div class="flex space-x-6">
            <router-link to="/app/policy" class="text-gray-400 hover:text-white transition-colors text-sm">
              Chính sách bảo mật
            </router-link>
            <router-link to="/app/policy" class="text-gray-400 hover:text-white transition-colors text-sm">
              Điều khoản sử dụng
            </router-link>
          </div>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup lang="ts">
import Logo from '../common/Logo.vue'
</script>

