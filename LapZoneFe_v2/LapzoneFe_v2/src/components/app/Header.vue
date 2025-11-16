<template>
  <header class="bg-white/95 dark:bg-gray-900/95 backdrop-blur-md shadow-lg border-b border-gray-200/50 dark:border-gray-700/50 sticky top-0 z-50">
    <!-- Main Header -->
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex justify-between items-center h-16">
        <!-- Logo -->
        <div class="flex items-center">
          <router-link to="/app" class="flex items-center space-x-3 group">
            <Logo size="xl" />
            <div>
              <h1 class="text-xl font-bold text-slate-900 dark:text-white group-hover:text-slate-700 dark:group-hover:text-slate-200 transition-colors">LapZone</h1>
              <p class="text-xs text-slate-500 dark:text-slate-400">Cửa hàng laptop chính hãng</p>
            </div>
          </router-link>
        </div>

        <!-- Search Bar (Desktop) -->
        <div class="hidden md:flex flex-1 justify-center mx-8">
          <div class="relative w-full max-w-lg">
            <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <svg class="w-5 h-5 text-slate-400 dark:text-slate-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path>
              </svg>
            </div>
            <input
              type="text"
              v-model="searchQuery"
              @keyup.enter="handleSearch"
              placeholder="Tìm kiếm laptop, phụ kiện..."
              class="w-full pl-10 pr-12 py-2.5 rounded-xl border border-slate-300 dark:border-slate-600 bg-slate-50 dark:bg-slate-800 text-slate-900 dark:text-white placeholder-slate-500 dark:placeholder-slate-400 focus:outline-none focus:ring-2 focus:ring-slate-500 focus:border-transparent transition-all duration-200"
            />
            <button @click="handleSearch" class="absolute inset-y-0 right-0 pr-3 flex items-center">
              <svg class="w-5 h-5 text-slate-400 hover:text-slate-600 dark:hover:text-slate-300 transition-colors duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path>
              </svg>
            </button>
          </div>
        </div>

        <!-- Right side -->
        <div class="flex items-center space-x-2">
          <!-- Admin Dashboard Button (only for admin) -->
          <router-link
            v-if="isAdmin"
            to="/admin/dashboard"
            class="hidden md:flex items-center gap-2 px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors duration-200 text-sm font-medium"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"></path>
            </svg>
            <span>Quản trị</span>
          </router-link>
          
          <!-- Notifications Icon -->
          <div class="relative" ref="notificationMenuRef">
            <button 
              @click="toggleNotifications"
              class="relative flex items-center justify-center text-gray-500 transition-colors bg-white border border-gray-200 rounded-full hover:text-gray-900 h-11 w-11 hover:bg-gray-100 hover:text-gray-700 dark:border-gray-800 dark:bg-gray-900 dark:text-gray-400 dark:hover:bg-gray-800 dark:hover:text-white"
            >
              <span
                v-if="unreadNotifications > 0"
                class="absolute right-0 top-0.5 z-1 h-2 w-2 rounded-full bg-orange-400"
              >
                <span
                  class="absolute inline-flex w-full h-full bg-orange-400 rounded-full opacity-75 -z-1 animate-ping"
                ></span>
              </span>
              <svg
                class="fill-current w-5 h-5"
                viewBox="0 0 20 20"
                fill="none"
                xmlns="http://www.w3.org/2000/svg"
              >
                <path
                  fill-rule="evenodd"
                  clip-rule="evenodd"
                  d="M10.75 2.29248C10.75 1.87827 10.4143 1.54248 10 1.54248C9.58583 1.54248 9.25004 1.87827 9.25004 2.29248V2.83613C6.08266 3.20733 3.62504 5.9004 3.62504 9.16748V14.4591H3.33337C2.91916 14.4591 2.58337 14.7949 2.58337 15.2091C2.58337 15.6234 2.91916 15.9591 3.33337 15.9591H4.37504H15.625H16.6667C17.0809 15.9591 17.4167 15.6234 17.4167 15.2091C17.4167 14.7949 17.0809 14.4591 16.6667 14.4591H16.375V9.16748C16.375 5.9004 13.9174 3.20733 10.75 2.83613V2.29248ZM14.875 14.4591V9.16748C14.875 6.47509 12.6924 4.29248 10 4.29248C7.30765 4.29248 5.12504 6.47509 5.12504 9.16748V14.4591H14.875ZM8.00004 17.7085C8.00004 18.1228 8.33583 18.4585 8.75004 18.4585H11.25C11.6643 18.4585 12 18.1228 12 17.7085C12 17.2943 11.6643 16.9585 11.25 16.9585H8.75004C8.33583 16.9585 8.00004 17.2943 8.00004 17.7085Z"
                  fill=""
                />
              </svg>
            </button>

            <!-- Notification Dropdown -->
            <div
              v-if="showNotifications"
              class="absolute -right-[240px] mt-[17px] flex h-[480px] w-[350px] flex-col rounded-2xl border border-gray-200 bg-white p-3 shadow-lg dark:border-gray-800 dark:bg-gray-900 sm:w-[361px] lg:right-0 z-50"
            >
              <div
                class="flex items-center justify-between pb-3 mb-3 border-b border-gray-100 dark:border-gray-800"
              >
                <h5 class="text-lg font-semibold text-gray-800 dark:text-white/90">Thông báo</h5>

                <button @click="showNotifications = false" class="text-gray-500 dark:text-gray-400">
                  <svg
                    class="fill-current w-6 h-6"
                    viewBox="0 0 24 24"
                    fill="none"
                    xmlns="http://www.w3.org/2000/svg"
                  >
                    <path
                      fill-rule="evenodd"
                      clip-rule="evenodd"
                      d="M6.21967 7.28131C5.92678 6.98841 5.92678 6.51354 6.21967 6.22065C6.51256 5.92775 6.98744 5.92775 7.28033 6.22065L11.999 10.9393L16.7176 6.22078C17.0105 5.92789 17.4854 5.92788 17.7782 6.22078C18.0711 6.51367 18.0711 6.98855 17.7782 7.28144L13.0597 12L17.7782 16.7186C18.0711 17.0115 18.0711 17.4863 17.7782 17.7792C17.4854 18.0721 17.0105 18.0721 16.7176 17.7792L11.999 13.0607L7.28033 17.7794C6.98744 18.0722 6.51256 18.0722 6.21967 17.7794C5.92678 17.4865 5.92678 17.0116 6.21967 16.7187L10.9384 12L6.21967 7.28131Z"
                      fill=""
                    />
                  </svg>
                </button>
              </div>

              <ul class="flex flex-col h-auto overflow-y-auto custom-scrollbar">
                <li v-if="notifications.length === 0" class="text-center py-8 text-gray-500 dark:text-gray-400">
                  Không có thông báo mới
                </li>
                <li v-for="notification in notifications" :key="notification.id" @click="handleNotificationClick(notification)">
                  <a
                    class="flex gap-3 rounded-lg border-b border-gray-100 p-3 px-4.5 py-3 hover:bg-gray-100 dark:border-gray-800 dark:hover:bg-white/5 cursor-pointer"
                    @click.prevent
                  >
                    <span class="relative block w-full h-10 rounded-full z-1 max-w-10">
                      <img :src="notification.image || '/images/user/user-02.jpg'" alt="Notification" class="overflow-hidden rounded-full w-full h-full object-cover" />
                    </span>

                    <span class="block flex-1">
                      <span class="mb-1.5 block text-sm text-gray-500 dark:text-gray-400">
                        <span class="font-medium text-gray-800 dark:text-white/90">
                          {{ notification.title }}
                        </span>
                        {{ notification.message }}
                      </span>

                      <span class="flex items-center gap-2 text-gray-500 text-xs dark:text-gray-400">
                        <span>{{ notification.time }}</span>
                      </span>
                    </span>
                  </a>
                </li>
              </ul>

              <router-link
                to="/app/notifications"
                class="mt-3 flex justify-center rounded-lg border border-gray-300 bg-white p-3 text-sm font-medium text-gray-700 shadow-sm hover:bg-gray-50 hover:text-gray-800 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-400 dark:hover:bg-white/[0.03] dark:hover:text-gray-200"
                @click="showNotifications = false"
              >
                Xem tất cả thông báo
              </router-link>
            </div>
          </div>

          <!-- Wishlist Icon -->
          <button class="relative p-2.5 rounded-lg text-slate-500 hover:text-red-500 hover:bg-red-50 dark:hover:bg-red-900/20 transition-all duration-200 group">
            <svg class="w-5 h-5 group-hover:scale-110 transition-transform duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"></path>
            </svg>
            <span v-if="wishlistCount > 0" class="absolute -top-1 -right-1 bg-red-500 text-white text-xs font-bold rounded-full h-4 w-4 flex items-center justify-center animate-pulse">{{ wishlistCount }}</span>
          </button>

          <!-- Cart Icon -->
          <router-link to="/app/cart" class="relative flex items-center justify-center text-gray-500 transition-colors bg-white border border-gray-200 rounded-full hover:text-gray-900 h-11 w-11 hover:bg-gray-100 hover:text-gray-700 dark:border-gray-800 dark:bg-gray-900 dark:text-gray-400 dark:hover:bg-gray-800 dark:hover:text-white">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13h10m-10 0a2 2 0 100 4 2 2 0 000-4zm10 0a2 2 0 100 4 2 2 0 000-4z"></path>
            </svg>
            <span v-if="cartCount > 0" class="absolute -top-1 -right-1 bg-red-500 text-white text-xs font-bold rounded-full h-5 w-5 flex items-center justify-center shadow-lg">
              {{ cartCount > 99 ? '99+' : cartCount }}
            </span>
          </router-link>

          <!-- Theme Toggle -->
          <button 
            @click="toggleTheme"
            class="p-2.5 rounded-lg text-slate-500 hover:text-slate-700 hover:bg-slate-100 dark:text-slate-400 dark:hover:text-slate-200 dark:hover:bg-slate-800 transition-all duration-200 group"
            title="Toggle theme"
          >
            <svg v-if="isDark" class="w-5 h-5 group-hover:scale-110 transition-transform duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 3v1m0 16v1m9-9h-1M4 12H3m15.364 6.364l-.707-.707M6.343 6.343l-.707-.707m12.728 0l-.707.707M6.343 17.657l-.707.707M16 12a4 4 0 11-8 0 4 4 0 018 0z"></path>
            </svg>
            <svg v-else class="w-5 h-5 group-hover:scale-110 transition-transform duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20.354 15.354A9 9 0 018.646 3.646 9.003 9.003 0 0012 21a9.003 9.003 0 008.354-5.646z"></path>
            </svg>
          </button>

          <!-- User Profile Dropdown -->
          <div class="relative" v-if="isLoggedIn" ref="userMenuRef">
            <button 
              @click="showUserMenu = !showUserMenu"
              class="flex items-center text-gray-700 dark:text-gray-400 hover:text-gray-900 dark:hover:text-gray-200 transition-colors"
            >
              <span class="mr-3 overflow-hidden rounded-full h-11 w-11 border-2 border-gray-200 dark:border-gray-700">
                <img 
                  v-if="userData?.avatarUrl" 
                  :src="userData.avatarUrl" 
                  :alt="userData.name || 'User'" 
                  class="w-full h-full object-cover"
                />
                <div v-else class="w-full h-full bg-gradient-to-br from-blue-500 to-purple-600 flex items-center justify-center text-white font-semibold text-lg">
                  {{ userInitials }}
                </div>
              </span>
              <span class="hidden sm:block mr-1 font-medium text-sm">{{ userData?.name || 'Tài khoản' }}</span>
              <svg 
                class="w-4 h-4 transition-transform duration-200" 
                :class="{ 'rotate-180': showUserMenu }" 
                fill="none" 
                stroke="currentColor" 
                viewBox="0 0 24 24"
              >
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
              </svg>
            </button>
            
            <!-- Dropdown Menu -->
            <div 
              v-if="showUserMenu" 
              class="absolute right-0 mt-[17px] flex w-[260px] flex-col rounded-2xl border border-gray-200 bg-white p-3 shadow-lg dark:border-gray-800 dark:bg-gray-900 z-50"
              @click.stop
            >
              <div class="pb-3 mb-3 border-b border-gray-200 dark:border-gray-800">
                <span class="block font-medium text-gray-700 text-sm dark:text-gray-300">
                  {{ userData?.name || 'Người dùng' }}
                </span>
                <span class="mt-0.5 block text-xs text-gray-500 dark:text-gray-400">
                  {{ userData?.email || '' }}
                </span>
              </div>

              <ul class="flex flex-col gap-1 pb-3 border-b border-gray-200 dark:border-gray-800">
                <li>
                  <router-link
                    to="/app/profile"
                    @click="showUserMenu = false"
                    class="flex items-center gap-3 px-3 py-2 font-medium text-gray-700 rounded-lg group text-sm hover:bg-gray-100 hover:text-gray-700 dark:text-gray-400 dark:hover:bg-white/5 dark:hover:text-gray-300"
                  >
                    <svg class="w-5 h-5 text-gray-500 group-hover:text-gray-700 dark:group-hover:text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"></path>
                    </svg>
                    Hồ sơ
                  </router-link>
                </li>
              </ul>
              
              <button 
                @click="handleLogout"
                class="flex items-center gap-3 px-3 py-2 mt-3 font-medium text-red-600 rounded-lg group text-sm hover:bg-red-50 dark:text-red-400 dark:hover:bg-red-900/20 transition-colors"
              >
                <svg class="w-5 h-5 text-red-500 group-hover:text-red-700 dark:group-hover:text-red-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"></path>
                </svg>
                Đăng xuất
              </button>
            </div>
          </div>
          
          <!-- Login Button -->
          <router-link 
            v-else
            to="/app/login"
            class="flex items-center space-x-2 px-3 py-2 bg-blue-600 dark:bg-blue-700 text-white rounded-lg shadow-md hover:shadow-lg transition-all duration-200 hover:scale-105"
          >
            <span class="text-sm font-medium">Đăng nhập</span>
          </router-link>

          <!-- Mobile menu button -->
          <button 
            @click="toggleMobileMenu"
            class="md:hidden p-2 rounded-lg text-slate-500 hover:text-slate-700 hover:bg-slate-100 dark:text-slate-400 dark:hover:text-slate-200 dark:hover:bg-slate-800 transition-all duration-200"
          >
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"></path>
            </svg>
          </button>
        </div>
      </div>
    </div>

    <!-- Navigation Menu -->
    <div class="border-t border-slate-200 dark:border-slate-700 bg-white dark:bg-gray-900">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <nav class="hidden lg:flex items-center justify-center space-x-8 py-3">
          <router-link 
            to="/app" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path === '/app' ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Trang chủ
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path === '/app' ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
          <router-link 
            to="/app/products" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path.startsWith('/app/products') ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Sản phẩm
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path.startsWith('/app/products') ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
          <router-link 
            to="/app/about" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path === '/app/about' ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Giới thiệu
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path === '/app/about' ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
          <router-link 
            to="/app/policy" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path === '/app/policy' ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Chính sách
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path === '/app/policy' ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
          <router-link 
            to="/app/support" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path === '/app/support' ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Hỗ trợ
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path === '/app/support' ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
          <router-link 
            to="/app/contact" 
            class="font-medium transition-colors duration-200 relative group py-2"
            :class="$route.path === '/app/contact' ? 'text-slate-900 dark:text-white' : 'text-slate-700 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'"
          >
            Liên hệ
            <span class="absolute -bottom-1 left-0 h-0.5 bg-slate-900 dark:bg-white transition-all duration-300" :class="$route.path === '/app/contact' ? 'w-full opacity-100' : 'w-0 opacity-0 group-hover:w-full group-hover:opacity-100'"></span>
          </router-link>
        </nav>
      </div>
    </div>

    <!-- Mobile Menu -->
    <div v-if="isMobileMenuOpen" class="lg:hidden border-t border-slate-200 dark:border-slate-700 bg-white dark:bg-gray-900">
      <div class="px-4 py-4 space-y-2">
        <router-link 
          v-for="link in mobileLinks" 
          :key="link.to"
          :to="link.to"
          class="block px-4 py-2 text-slate-700 dark:text-slate-300 hover:bg-slate-100 dark:hover:bg-slate-800 rounded-lg transition-colors"
          @click="isMobileMenuOpen = false"
        >
          {{ link.label }}
        </router-link>
        <!-- Admin Dashboard Link (Mobile) -->
        <router-link
          v-if="isAdmin"
          to="/admin/dashboard"
          class="flex items-center gap-2 px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors font-medium"
          @click="isMobileMenuOpen = false"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"></path>
          </svg>
          <span>Quản trị</span>
        </router-link>
      </div>
    </div>

  </header>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import Logo from '../common/Logo.vue'
import { authService, notificationService } from '@/services'
import { useTheme, useCart, useToast, useConfirm } from '@/composables'

const router = useRouter()
const { isDark, toggleTheme, initTheme } = useTheme()
const { itemCount: cartCount, loadCart } = useCart()
const toast = useToast()
const { confirm } = useConfirm()

const searchQuery = ref('')
const isMobileMenuOpen = ref(false)
const showNotifications = ref(false)
const showUserMenu = ref(false)
const unreadNotifications = ref(0)
const wishlistCount = ref(0)
const isLoggedIn = ref(false)
const isAdmin = ref(false)
const userData = ref<any>(null)
const userMenuRef = ref<HTMLElement | null>(null)
const notificationMenuRef = ref<HTMLElement | null>(null)

const notifications = ref<Array<{
  id: number
  title: string
  message: string
  time: string
  image?: string
  actionUrl?: string
  isRead?: boolean
}>>([])

const userInitials = computed(() => {
  if (!userData.value?.name) return 'U'
  const names = userData.value.name.split(' ')
  if (names.length >= 2) {
    return (names[0][0] + names[names.length - 1][0]).toUpperCase()
  }
  return userData.value.name.substring(0, 2).toUpperCase()
})

const mobileLinks = [
  { to: '/app', label: 'Trang chủ' },
  { to: '/app/products', label: 'Sản phẩm' },
  { to: '/app/about', label: 'Giới thiệu' },
  { to: '/app/policy', label: 'Chính sách' },
  { to: '/app/support', label: 'Hỗ trợ' },
  { to: '/app/contact', label: 'Liên hệ' }
]

const toggleMobileMenu = () => {
  isMobileMenuOpen.value = !isMobileMenuOpen.value
}

const loadNotifications = async () => {
  if (!isLoggedIn.value) return
  
  try {
    const unread = await notificationService.getUnreadNotifications()
    // Sort by createdAt DESC (newest first) - backend already sorts, but ensure frontend also sorts
    const sorted = unread.sort((a, b) => {
      const dateA = new Date(a.createdAt).getTime()
      const dateB = new Date(b.createdAt).getTime()
      return dateB - dateA // DESC order
    })
    notifications.value = sorted.map(n => ({
      id: n.id,
      title: n.title,
      message: n.message,
      time: formatNotificationTime(n.createdAt),
      actionUrl: n.actionUrl,
      isRead: n.isRead
    }))
    unreadNotifications.value = unread.length
  } catch (error) {
    console.error('Error loading notifications:', error)
  }
}

const formatNotificationTime = (dateString: string) => {
  const date = new Date(dateString)
  const now = new Date()
  const diff = now.getTime() - date.getTime()
  const minutes = Math.floor(diff / 60000)
  const hours = Math.floor(minutes / 60)
  const days = Math.floor(hours / 24)
  
  if (minutes < 1) return 'Vừa xong'
  if (minutes < 60) return `${minutes} phút trước`
  if (hours < 24) return `${hours} giờ trước`
  return `${days} ngày trước`
}

const toggleNotifications = async () => {
  showNotifications.value = !showNotifications.value
  if (showNotifications.value && isLoggedIn.value) {
    await loadNotifications()
  }
}

const handleNotificationClick = async (notification: any) => {
  try {
    // Mark as read
    if (!notification.isRead) {
      await notificationService.markAsRead(notification.id)
      await loadNotifications()
    }
    
    // Navigate if has action URL
    if (notification.actionUrl) {
      router.push(notification.actionUrl)
    }
    
    showNotifications.value = false
  } catch (error) {
    console.error('Error handling notification:', error)
  }
}

const handleSearch = () => {
  if (searchQuery.value.trim()) {
    router.push(`/app/products?search=${encodeURIComponent(searchQuery.value)}`)
  }
}

const handleLogout = async () => {
  const confirmed = await confirm({
    title: 'Xác nhận đăng xuất',
    message: 'Bạn có chắc chắn muốn đăng xuất?',
    type: 'info',
    confirmText: 'Đăng xuất',
    cancelText: 'Hủy'
  })
  
  if (confirmed) {
    authService.logout()
    showUserMenu.value = false
    toast.success('Đăng xuất thành công')
    router.push('/app/login')
  }
}

const checkAuth = async () => {
  isLoggedIn.value = authService.isAuthenticated()
  if (isLoggedIn.value) {
    const user = authService.getCurrentUser()
    userData.value = user
    isAdmin.value = user?.role === 'ADMIN'
    loadCart()
    await loadNotifications()
    
    // Poll for new notifications every 30 seconds
    const notificationInterval = setInterval(() => {
      if (isLoggedIn.value) {
        loadNotifications()
      } else {
        clearInterval(notificationInterval)
      }
    }, 30000)
    
    onUnmounted(() => {
      clearInterval(notificationInterval)
    })
  } else {
    isAdmin.value = false
  }
}

// Watch for auth changes
watch(() => authService.isAuthenticated(), (isAuth) => {
  isLoggedIn.value = isAuth
  if (isAuth) {
    const user = authService.getCurrentUser()
    userData.value = user
    isAdmin.value = user?.role === 'ADMIN'
    loadCart()
  } else {
    userData.value = null
    isAdmin.value = false
  }
})

// Close dropdowns when clicking outside
const handleClickOutside = (event: MouseEvent) => {
  if (userMenuRef.value && !userMenuRef.value.contains(event.target as Node)) {
    showUserMenu.value = false
  }
  if (notificationMenuRef.value && !notificationMenuRef.value.contains(event.target as Node)) {
    showNotifications.value = false
  }
}

onMounted(() => {
  initTheme()
  checkAuth()
  document.addEventListener('click', handleClickOutside)
  
  // Refresh cart every 30 seconds if logged in
  if (authService.isAuthenticated()) {
    const interval = setInterval(() => {
      loadCart()
    }, 30000)
    
    onUnmounted(() => {
      clearInterval(interval)
    })
  }
})

onUnmounted(() => {
  document.removeEventListener('click', handleClickOutside)
})
</script>


