<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <!-- Hero Section -->
      <div class="text-center mb-16">
        <h1 class="text-4xl font-bold text-gray-900 dark:text-white mb-4">
          Hỗ trợ khách hàng
        </h1>
        <p class="text-xl text-gray-600 dark:text-gray-300 max-w-3xl mx-auto">
          Chúng tôi luôn sẵn sàng hỗ trợ bạn 24/7 với đội ngũ chuyên nghiệp và tận tâm.
        </p>
      </div>

      <!-- Support Options -->
      <div class="grid md:grid-cols-2 lg:grid-cols-4 gap-6 mb-16">
        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200 cursor-pointer">
          <div class="w-16 h-16 bg-blue-100 dark:bg-blue-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Hotline</h3>
          <p class="text-gray-600 dark:text-gray-300 mb-3">Gọi ngay để được hỗ trợ</p>
          <p class="text-blue-600 dark:text-blue-400 font-bold">1900 1234</p>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200 cursor-pointer">
          <div class="w-16 h-16 bg-green-100 dark:bg-green-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Chat trực tuyến</h3>
          <p class="text-gray-600 dark:text-gray-300 mb-3">Chat với chuyên viên</p>
          <Button size="sm" variant="outline">Bắt đầu chat</Button>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200 cursor-pointer">
          <div class="w-16 h-16 bg-purple-100 dark:bg-purple-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Email hỗ trợ</h3>
          <p class="text-gray-600 dark:text-gray-300 mb-3">Gửi email cho chúng tôi</p>
          <p class="text-purple-600 dark:text-purple-400 font-bold">support@lapzone.vn</p>
        </Card>

        <Card class="text-center p-6 hover:shadow-lg transition-shadow duration-200 cursor-pointer">
          <div class="w-16 h-16 bg-orange-100 dark:bg-orange-900 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-8 h-8 text-orange-600 dark:text-orange-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
            </svg>
          </div>
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Đến cửa hàng</h3>
          <p class="text-gray-600 dark:text-gray-300 mb-3">Hỗ trợ trực tiếp</p>
          <Button size="sm" variant="outline">Tìm cửa hàng</Button>
        </Card>
      </div>

      <!-- FAQ Section -->
      <div class="mb-16">
        <h2 class="text-3xl font-bold text-center text-gray-900 dark:text-white mb-12">Câu hỏi thường gặp</h2>
        <div class="space-y-4">
          <Card v-for="(faq, index) in faqs" :key="index" class="p-6">
            <button 
              @click="toggleFaq(index)"
              class="w-full text-left flex justify-between items-center"
            >
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white">{{ faq.question }}</h3>
              <svg 
                class="w-5 h-5 text-gray-500 dark:text-gray-400 transition-transform duration-200"
                :class="{ 'rotate-180': faq.isOpen }"
                fill="none" 
                stroke="currentColor" 
                viewBox="0 0 24 24"
              >
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
              </svg>
            </button>
            <div 
              v-if="faq.isOpen" 
              class="mt-4 text-gray-600 dark:text-gray-300 leading-relaxed"
            >
              {{ faq.answer }}
            </div>
          </Card>
        </div>
      </div>

      <!-- Support Form -->
      <Card class="p-8 mb-16">
        <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-6">Gửi yêu cầu hỗ trợ</h2>
        <form @submit.prevent="submitSupportRequest" class="space-y-6">
          <div class="grid md:grid-cols-2 gap-6">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ và tên</label>
              <Input v-model="supportForm.name" placeholder="Nhập họ và tên" required />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Email</label>
              <Input v-model="supportForm.email" type="email" placeholder="Nhập email" required />
            </div>
          </div>
          
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Loại hỗ trợ</label>
            <select 
              v-model="supportForm.type"
              class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
              required
            >
              <option value="">Chọn loại hỗ trợ</option>
              <option value="technical">Hỗ trợ kỹ thuật</option>
              <option value="warranty">Bảo hành</option>
              <option value="shipping">Giao hàng</option>
              <option value="payment">Thanh toán</option>
              <option value="other">Khác</option>
            </select>
          </div>
          
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Tiêu đề</label>
            <Input v-model="supportForm.subject" placeholder="Nhập tiêu đề" required />
          </div>
          
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Nội dung</label>
            <textarea 
              v-model="supportForm.message"
              rows="6"
              class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
              placeholder="Mô tả chi tiết vấn đề của bạn..."
              required
            ></textarea>
          </div>
          
          <div class="flex justify-end">
            <Button type="submit" size="lg" :disabled="isSubmitting || !recaptchaReady">
              {{ isSubmitting ? 'Đang gửi...' : 'Gửi yêu cầu' }}
            </Button>
          </div>
        </form>
      </Card>

      <!-- Contact Info -->
      <div class="bg-slate-100 dark:bg-slate-800 rounded-2xl p-8">
        <h2 class="text-2xl font-bold text-center text-gray-900 dark:text-white mb-8">Thông tin liên hệ</h2>
        <div class="grid md:grid-cols-3 gap-8">
          <div class="text-center">
            <div class="w-12 h-12 bg-blue-100 dark:bg-blue-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Hotline</h3>
            <p class="text-gray-600 dark:text-gray-300">1900 1234</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">24/7</p>
          </div>
          
          <div class="text-center">
            <div class="w-12 h-12 bg-green-100 dark:bg-green-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Email</h3>
            <p class="text-gray-600 dark:text-gray-300">support@lapzone.vn</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">Phản hồi trong 24h</p>
          </div>
          
          <div class="text-center">
            <div class="w-12 h-12 bg-purple-100 dark:bg-purple-900 rounded-lg flex items-center justify-center mx-auto mb-4">
              <svg class="w-6 h-6 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path>
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path>
              </svg>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-2">Địa chỉ</h3>
            <p class="text-gray-600 dark:text-gray-300">123 Nguyễn Huệ, Q1</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">TP. Hồ Chí Minh</p>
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
import { supportService } from '@/services'

const { initTheme } = useTheme()
const toast = useToast()
const { isReady: recaptchaReady, executeRecaptcha } = useRecaptcha()

const faqs = ref([
  {
    question: "Làm thế nào để đổi trả sản phẩm?",
    answer: "Bạn có thể đổi trả sản phẩm trong vòng 30 ngày kể từ ngày mua hàng. Sản phẩm phải còn nguyên vẹn, có đầy đủ phụ kiện và hóa đơn. Liên hệ hotline 1900 1234 để được hướng dẫn chi tiết.",
    isOpen: false
  },
  {
    question: "Thời gian bảo hành là bao lâu?",
    answer: "Thời gian bảo hành từ 12-24 tháng tùy theo sản phẩm. Bảo hành bao gồm các lỗi phần cứng từ nhà sản xuất. Bạn có thể mang sản phẩm đến bất kỳ cửa hàng LapZone nào để được hỗ trợ.",
    isOpen: false
  },
  {
    question: "Phí giao hàng là bao nhiêu?",
    answer: "Chúng tôi miễn phí giao hàng cho đơn hàng từ 2 triệu đồng. Đơn hàng dưới 2 triệu sẽ có phí giao hàng từ 30.000 - 50.000 VNĐ tùy theo khu vực.",
    isOpen: false
  },
  {
    question: "Có thể kiểm tra sản phẩm trước khi thanh toán không?",
    answer: "Có, bạn hoàn toàn có thể kiểm tra sản phẩm trước khi thanh toán. Nhân viên giao hàng sẽ hỗ trợ bạn kiểm tra sản phẩm và các phụ kiện đi kèm.",
    isOpen: false
  },
  {
    question: "Làm sao để theo dõi đơn hàng?",
    answer: "Sau khi đặt hàng thành công, bạn sẽ nhận được mã đơn hàng qua SMS và email. Bạn có thể sử dụng mã này để theo dõi trạng thái đơn hàng trên website hoặc gọi hotline.",
    isOpen: false
  }
])

const supportForm = ref({
  name: '',
  email: '',
  type: '',
  subject: '',
  message: ''
})

const toggleFaq = (index: number) => {
  faqs.value[index].isOpen = !faqs.value[index].isOpen
}

const isSubmitting = ref(false)

const submitSupportRequest = async () => {
  if (isSubmitting.value) return

  try {
    isSubmitting.value = true

    // Execute reCAPTCHA
    const recaptchaToken = await executeRecaptcha('support')

    // Submit form
    await supportService.submitSupport({
      name: supportForm.value.name,
      email: supportForm.value.email,
      type: supportForm.value.type,
      subject: supportForm.value.subject,
      message: supportForm.value.message,
      recaptchaToken
    })

    toast.success('Yêu cầu hỗ trợ đã được gửi thành công! Chúng tôi sẽ liên hệ lại với bạn trong thời gian sớm nhất.')
    
    // Reset form
    supportForm.value = {
      name: '',
      email: '',
      type: '',
      subject: '',
      message: ''
    }
  } catch (error: any) {
    console.error('Error submitting support request:', error)
    toast.error(error.message || 'Có lỗi xảy ra khi gửi yêu cầu hỗ trợ. Vui lòng thử lại sau.')
  } finally {
    isSubmitting.value = false
  }
}

onMounted(() => {
  initTheme()
})
</script>

