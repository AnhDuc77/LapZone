<template>
  <FullScreenLayout>
    <div class="relative p-6 bg-white z-1 dark:bg-gray-900 sm:p-0">
      <div class="relative flex flex-col justify-center w-full h-screen lg:flex-row dark:bg-gray-900">
        <div class="flex flex-col flex-1 w-full lg:w-1/2">
          <div class="w-full max-w-md pt-10 mx-auto">
            <router-link
              to="/app"
              class="inline-flex items-center text-sm text-gray-500 transition-colors hover:text-gray-700 dark:text-gray-400 dark:hover:text-gray-300"
            >
              <svg class="stroke-current" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 20 20" fill="none">
                <path d="M12.7083 5L7.5 10.2083L12.7083 15.4167" stroke="" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round" />
              </svg>
              Quay lại trang chủ
            </router-link>
          </div>
          <div class="flex flex-col justify-center flex-1 w-full max-w-md mx-auto">
            <div>
              <div class="mb-5 sm:mb-8 text-center">
                <div class="mx-auto mb-4 w-16 h-16 bg-brand-100 dark:bg-brand-900/20 rounded-full flex items-center justify-center">
                  <svg class="w-8 h-8 text-brand-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                  </svg>
                </div>
                <h1 class="mb-2 font-semibold text-gray-800 text-title-sm dark:text-white/90 sm:text-title-md">
                  Xác thực email
                </h1>
                <p class="text-sm text-gray-500 dark:text-gray-400">
                  {{ isVerifying ? 'Đang xác thực email của bạn...' : (isVerified ? 'Email đã được xác thực thành công!' : 'Vui lòng đợi trong giây lát') }}
                </p>
              </div>
              <!-- Error Message -->
              <div v-if="errorMessage" class="p-3 text-sm text-red-600 bg-red-50 rounded-lg dark:bg-red-900/20 dark:text-red-400 mb-5">
                {{ errorMessage }}
              </div>
              <!-- Success Message -->
              <div v-if="successMessage" class="p-3 text-sm text-green-600 bg-green-50 rounded-lg dark:bg-green-900/20 dark:text-green-400 mb-5">
                {{ successMessage }}
              </div>
              <!-- Loading -->
              <div v-if="isVerifying" class="text-center">
                <svg class="animate-spin h-8 w-8 text-brand-500 mx-auto" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                </svg>
              </div>
              <!-- Success Icon -->
              <div v-if="isVerified && !isVerifying" class="text-center">
                <div class="mx-auto mb-4 w-16 h-16 bg-green-100 dark:bg-green-900/20 rounded-full flex items-center justify-center">
                  <svg class="w-8 h-8 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                  </svg>
                </div>
              </div>
              <!-- Button -->
              <div v-if="isVerified && !isVerifying" class="mt-5">
                <router-link
                  to="/app/login"
                  class="flex items-center justify-center w-full px-4 py-3 text-sm font-medium text-white transition rounded-lg bg-brand-500 shadow-theme-xs hover:bg-brand-600"
                >
                  Đăng nhập ngay
                </router-link>
              </div>
            </div>
          </div>
        </div>
        <div class="relative items-center hidden w-full h-full lg:w-1/2 bg-brand-950 dark:bg-white/5 lg:grid">
          <div class="flex items-center justify-center z-1">
            <common-grid-shape />
            <div class="flex flex-col items-center max-w-xs">
              <Logo class="mb-4" />
              <p class="text-center text-gray-400 dark:text-white/60">
                Cửa hàng laptop và phụ kiện công nghệ hàng đầu
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </FullScreenLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import FullScreenLayout from '@/components/layout/FullScreenLayout.vue'
import CommonGridShape from '@/components/common/CommonGridShape.vue'
import Logo from '@/components/common/Logo.vue'
import { authService } from '@/services'

const router = useRouter()

const token = ref('')
const isVerifying = ref(false)
const isVerified = ref(false)
const errorMessage = ref('')
const successMessage = ref('')

const verifyEmail = async () => {
  if (!token.value) {
    errorMessage.value = 'Token không hợp lệ'
    return
  }

  isVerifying.value = true
  errorMessage.value = ''
  successMessage.value = ''

  try {
    await authService.verifyEmail(token.value)
    isVerified.value = true
    successMessage.value = 'Email đã được xác thực thành công! Bạn có thể đăng nhập ngay bây giờ.'
  } catch (error: any) {
    errorMessage.value = error.message || 'Xác thực email thất bại. Token có thể đã hết hạn.'
  } finally {
    isVerifying.value = false
  }
}

onMounted(() => {
  // Get token and status from query params
  const urlParams = new URLSearchParams(window.location.search)
  const tokenParam = urlParams.get('token')
  const successParam = urlParams.get('success')
  const errorParam = urlParams.get('error')
  
  if (successParam === 'true' && tokenParam) {
    // Already verified by backend, just show success
    token.value = tokenParam
    isVerified.value = true
    successMessage.value = 'Email đã được xác thực thành công! Bạn có thể đăng nhập ngay bây giờ.'
  } else if (errorParam) {
    // Error from backend redirect
    errorMessage.value = decodeURIComponent(errorParam)
    if (tokenParam) {
      token.value = tokenParam
    }
  } else if (tokenParam) {
    // Need to verify
    token.value = tokenParam
    verifyEmail()
  } else {
    errorMessage.value = 'Token không hợp lệ hoặc không được cung cấp'
  }
})
</script>

