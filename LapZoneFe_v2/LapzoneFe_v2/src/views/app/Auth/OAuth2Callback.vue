<template>
  <FullScreenLayout>
    <div class="relative p-6 bg-white z-1 dark:bg-gray-900 sm:p-0">
      <div class="relative flex flex-col justify-center w-full h-screen lg:flex-row dark:bg-gray-900">
        <div class="flex flex-col flex-1 w-full lg:w-1/2">
          <div class="flex flex-col justify-center flex-1 w-full max-w-md mx-auto">
            <div class="text-center">
              <div v-if="isLoading" class="mb-6">
                <div class="w-16 h-16 border-4 border-blue-600 border-t-transparent rounded-full animate-spin mx-auto mb-4"></div>
                <h2 class="text-2xl font-semibold text-gray-900 dark:text-white mb-2">Đang xử lý đăng nhập...</h2>
                <p class="text-gray-600 dark:text-gray-400">Vui lòng đợi trong giây lát</p>
              </div>
              
              <div v-else-if="error" class="mb-6">
                <div class="w-16 h-16 bg-red-100 dark:bg-red-900 rounded-full flex items-center justify-center mx-auto mb-4">
                  <svg class="w-8 h-8 text-red-600 dark:text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                  </svg>
                </div>
                <h2 class="text-2xl font-semibold text-gray-900 dark:text-white mb-2">Đăng nhập thất bại</h2>
                <p class="text-gray-600 dark:text-gray-400 mb-6">{{ error }}</p>
                <Button @click="$router.push('/app/login')" variant="primary">
                  Quay lại trang đăng nhập
                </Button>
              </div>
              
              <div v-else class="mb-6">
                <div class="w-16 h-16 bg-green-100 dark:bg-green-900 rounded-full flex items-center justify-center mx-auto mb-4">
                  <svg class="w-8 h-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                  </svg>
                </div>
                <h2 class="text-2xl font-semibold text-gray-900 dark:text-white mb-2">Đăng nhập thành công!</h2>
                <p class="text-gray-600 dark:text-gray-400">Đang chuyển hướng...</p>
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
import { useRouter, useRoute } from 'vue-router'
import FullScreenLayout from '@/components/layout/FullScreenLayout.vue'
import CommonGridShape from '@/components/common/CommonGridShape.vue'
import Logo from '@/components/common/Logo.vue'
import Button from '@/components/app/Button.vue'
import { authService } from '@/services'

const router = useRouter()
const route = useRoute()

const isLoading = ref(true)
const error = ref('')

onMounted(async () => {
  try {
    // Lấy token từ URL params
    const token = route.query.token as string
    const userData = route.query.user as string

    if (!token) {
      // Nếu không có token trong URL, thử lấy từ backend
      await fetchOAuth2Data()
      return
    }

    // Lưu token và user data
    if (token) {
      localStorage.setItem('token', token)
      localStorage.setItem('isLoggedIn', 'true')
    }

    if (userData) {
      try {
        const user = JSON.parse(decodeURIComponent(userData))
        localStorage.setItem('user', JSON.stringify(user))
      } catch (e) {
        console.error('Error parsing user data:', e)
      }
    }

    isLoading.value = false
    
    // Get user from localStorage to check role
    const userStr = localStorage.getItem('user')
    const user = userStr ? JSON.parse(userStr) : null
    
    // Redirect based on user role
    setTimeout(() => {
      if (user && user.role === 'ADMIN') {
        router.push('/admin/dashboard')
      } else {
        router.push('/app')
      }
    }, 1000)
  } catch (err: any) {
    error.value = err.message || 'Có lỗi xảy ra khi xử lý đăng nhập'
    isLoading.value = false
  }
})

const fetchOAuth2Data = async () => {
  try {
    // Gọi API để lấy token từ backend
    const response = await fetch('http://localhost:8080/api/oauth2/success', {
      method: 'GET',
      credentials: 'include', // Include cookies for session
    })

    if (!response.ok) {
      throw new Error('Không thể lấy thông tin đăng nhập')
    }

    const data = await response.json()

    if (data.success && data.data) {
      const { token, user } = data.data

      // Lưu token và user
      localStorage.setItem('token', token)
      localStorage.setItem('user', JSON.stringify(user))
      localStorage.setItem('isLoggedIn', 'true')

      // Redirect based on user role
      setTimeout(() => {
        if (user && user.role === 'ADMIN') {
          router.push('/admin/dashboard')
        } else {
          router.push('/app')
        }
      }, 1000)
    } else {
      throw new Error(data.message || 'Đăng nhập thất bại')
    }
  } catch (err: any) {
    error.value = err.message || 'Có lỗi xảy ra khi xử lý đăng nhập'
    isLoading.value = false
  }
}
</script>

