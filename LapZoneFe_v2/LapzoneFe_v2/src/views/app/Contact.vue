<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <!-- Hero Section -->
      <div class="text-center mb-16">
        <h1 class="text-4xl font-bold text-gray-900 dark:text-white mb-4">
          Liên hệ với chúng tôi
        </h1>
        <p class="text-xl text-gray-600 dark:text-gray-300 max-w-3xl mx-auto">
          Chúng tôi luôn sẵn sàng lắng nghe và hỗ trợ bạn. Hãy liên hệ với chúng tôi qua các kênh dưới đây.
        </p>
      </div>

      <!-- Contact Methods -->
      <div class="grid md:grid-cols-2 lg:grid-cols-4 gap-6 mb-16">
        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200">
          <div class="w-16 h-16 bg-blue-100 dark:bg-blue-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Hotline</h3>
          <p class="text-blue-600 dark:text-blue-400 font-bold text-xl mb-2">1900 1234</p>
          <p class="text-gray-600 dark:text-gray-300 text-sm">Hỗ trợ 24/7</p>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200">
          <div class="w-16 h-16 bg-green-100 dark:bg-green-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Email</h3>
          <p class="text-green-600 dark:text-green-400 font-bold text-lg mb-2">support@lapzone.vn</p>
          <p class="text-gray-600 dark:text-gray-300 text-sm">Phản hồi trong 24h</p>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200">
          <div class="w-16 h-16 bg-purple-100 dark:bg-purple-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Zalo</h3>
          <p class="text-purple-600 dark:text-purple-400 font-bold text-lg mb-2">@lapzone</p>
          <p class="text-gray-600 dark:text-gray-300 text-sm">Chat trực tiếp</p>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200">
          <div class="w-16 h-16 bg-orange-100 dark:bg-orange-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-orange-600 dark:text-orange-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Địa chỉ</h3>
          <p class="text-orange-600 dark:text-orange-400 font-bold text-lg mb-2">123 Nguyễn Huệ</p>
          <p class="text-gray-600 dark:text-gray-300 text-sm">Q1, TP.HCM</p>
        </Card>
      </div>

      <!-- Contact Form and Map -->
      <div class="grid lg:grid-cols-2 gap-12 mb-16">
        <!-- Contact Form -->
        <Card class="p-8">
          <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-6">Gửi tin nhắn cho chúng tôi</h2>
          <form @submit.prevent="submitContactForm" class="space-y-6">
            <div class="grid md:grid-cols-2 gap-6">
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ và tên *</label>
                <Input v-model="contactForm.name" placeholder="Nhập họ và tên" required />
              </div>
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Email *</label>
                <Input v-model="contactForm.email" type="email" placeholder="Nhập email" required />
              </div>
            </div>
            
            <div class="grid md:grid-cols-2 gap-6">
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Số điện thoại</label>
                <Input v-model="contactForm.phone" type="tel" placeholder="Nhập số điện thoại" />
              </div>
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Chủ đề</label>
                <select 
                  v-model="contactForm.subject"
                  class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
                  <option value="">Chọn chủ đề</option>
                  <option value="general">Thông tin chung</option>
                  <option value="product">Sản phẩm</option>
                  <option value="support">Hỗ trợ kỹ thuật</option>
                  <option value="warranty">Bảo hành</option>
                  <option value="partnership">Hợp tác</option>
                  <option value="feedback">Góp ý</option>
                </select>
              </div>
            </div>
            
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Tin nhắn *</label>
              <textarea 
                v-model="contactForm.message"
                rows="6"
                class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
                placeholder="Nhập tin nhắn của bạn..."
                required
              ></textarea>
            </div>
            
            <div class="flex items-center">
              <input 
                type="checkbox" 
                v-model="contactForm.agree"
                class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 rounded focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-800 focus:ring-2 dark:bg-gray-700 dark:border-gray-600"
                required
              />
              <label class="ml-2 text-sm text-gray-700 dark:text-gray-300">
                Tôi đồng ý với <a href="#" class="text-blue-600 dark:text-blue-400 hover:underline">chính sách bảo mật</a> của LapZone
              </label>
            </div>
            
            <Button type="submit" size="lg" class="w-full" :disabled="isSubmitting || !recaptchaReady">
              {{ isSubmitting ? 'Đang gửi...' : 'Gửi tin nhắn' }}
            </Button>
          </form>
        </Card>

        <!-- Map and Office Info -->
        <div class="space-y-8">
          <!-- Map Placeholder -->
          <Card class="p-8">
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-6">Vị trí cửa hàng</h2>
            <div class="bg-gray-200 dark:bg-gray-700 rounded-lg h-64 flex items-center justify-center">
              <div class="text-center">
                <svg class="w-16 h-16 text-gray-400 dark:text-gray-500 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
                </svg>
                <p class="text-gray-500 dark:text-gray-400">Bản đồ sẽ được tích hợp ở đây</p>
              </div>
            </div>
          </Card>

          <!-- Office Hours -->
          <Card class="p-8">
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-6">Giờ làm việc</h2>
            <div class="space-y-4">
              <div class="flex justify-between items-center py-2 border-b border-gray-200 dark:border-gray-700">
                <span class="text-gray-700 dark:text-gray-300">Thứ 2 - Thứ 6</span>
                <span class="font-semibold text-gray-900 dark:text-white">8:00 - 22:00</span>
              </div>
              <div class="flex justify-between items-center py-2 border-b border-gray-200 dark:border-gray-700">
                <span class="text-gray-700 dark:text-gray-300">Thứ 7</span>
                <span class="font-semibold text-gray-900 dark:text-white">9:00 - 21:00</span>
              </div>
              <div class="flex justify-between items-center py-2">
                <span class="text-gray-700 dark:text-gray-300">Chủ nhật</span>
                <span class="font-semibold text-gray-900 dark:text-white">10:00 - 20:00</span>
              </div>
            </div>
          </Card>
        </div>
      </div>

      <!-- Additional Contact Info -->
      <div class="bg-slate-100 dark:bg-slate-800 rounded-2xl p-8">
        <h2 class="text-2xl font-bold text-center text-gray-900 dark:text-white mb-8">Thông tin bổ sung</h2>
        <div class="grid md:grid-cols-3 gap-8">
          <div class="text-center">
            <div class="w-12 h-12 bg-blue-100 dark:bg-blue-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Hỗ trợ kỹ thuật</h3>
            <p class="text-gray-600 dark:text-gray-300 mb-2">tech@lapzone.vn</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">Chuyên viên kỹ thuật</p>
          </div>
          
          <div class="text-center">
            <div class="w-12 h-12 bg-green-100 dark:bg-green-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Bán hàng</h3>
            <p class="text-gray-600 dark:text-gray-300 mb-2">sales@lapzone.vn</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">Tư vấn mua hàng</p>
          </div>
          
          <div class="text-center">
            <div class="w-12 h-12 bg-purple-100 dark:bg-purple-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Hợp tác</h3>
            <p class="text-gray-600 dark:text-gray-300 mb-2">partnership@lapzone.vn</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">Đối tác kinh doanh</p>
          </div>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import Input from '@/components/app/Input.vue'
import { useTheme, useToast, useRecaptcha } from '@/composables'
import { contactService } from '@/services'

const { initTheme } = useTheme()
const toast = useToast()
const { isReady: recaptchaReady, executeRecaptcha } = useRecaptcha()

const contactForm = ref({
  name: '',
  email: '',
  phone: '',
  subject: '',
  message: '',
  agree: false
})

const isSubmitting = ref(false)

const submitContactForm = async () => {
  if (isSubmitting.value) return

  try {
    isSubmitting.value = true

    // Execute reCAPTCHA
    const recaptchaToken = await executeRecaptcha('contact')

    // Submit form
    await contactService.submitContact({
      name: contactForm.value.name,
      email: contactForm.value.email,
      phone: contactForm.value.phone,
      subject: contactForm.value.subject,
      message: contactForm.value.message,
      recaptchaToken
    })

    toast.success('Tin nhắn đã được gửi thành công! Chúng tôi sẽ liên hệ lại với bạn trong thời gian sớm nhất.')
    
    // Reset form
    contactForm.value = {
      name: '',
      email: '',
      phone: '',
      subject: '',
      message: '',
      agree: false
    }
  } catch (error: any) {
    console.error('Error submitting contact form:', error)
    toast.error(error.message || 'Có lỗi xảy ra khi gửi tin nhắn. Vui lòng thử lại sau.')
  } finally {
    isSubmitting.value = false
  }
}

onMounted(() => {
  initTheme()
})
</script>

