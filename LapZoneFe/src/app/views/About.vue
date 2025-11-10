<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <!-- Hero Section -->
      <div class="text-center mb-16">
        <h1 class="text-4xl font-bold text-gray-900 dark:text-white mb-4">
          Giới thiệu về LapZone
        </h1>
        <p class="text-xl text-gray-600 dark:text-gray-300 max-w-3xl mx-auto">
          Chúng tôi là cửa hàng laptop hàng đầu Việt Nam với hơn 10 năm kinh nghiệm trong việc cung cấp các sản phẩm công nghệ chất lượng cao.
        </p>
      </div>

      <!-- Company Story -->
      <div class="grid lg:grid-cols-2 gap-12 mb-16">
        <div>
          <h2 class="text-3xl font-bold text-gray-900 dark:text-white mb-6">Câu chuyện của chúng tôi</h2>
          <div class="space-y-4 text-gray-600 dark:text-gray-300">
            <p>
              LapZone được thành lập vào năm 2014 với sứ mệnh mang đến cho người dùng Việt Nam những sản phẩm laptop chất lượng cao nhất từ các thương hiệu hàng đầu thế giới.
            </p>
            <p>
              Từ một cửa hàng nhỏ tại Hà Nội, chúng tôi đã phát triển thành một hệ thống phân phối rộng khắp cả nước với hơn 50 cửa hàng và hàng nghìn khách hàng tin tưởng.
            </p>
            <p>
              Chúng tôi cam kết mang đến trải nghiệm mua sắm tốt nhất với giá cả cạnh tranh, dịch vụ chuyên nghiệp và chế độ bảo hành tận tâm.
            </p>
          </div>
        </div>
        <div class="bg-gradient-to-br from-slate-100 to-slate-200 dark:from-slate-800 dark:to-slate-700 rounded-2xl p-8 flex items-center justify-center">
          <div class="text-center">
            <div class="w-24 h-24 bg-slate-800 dark:bg-slate-600 rounded-full flex items-center justify-center mx-auto mb-4">
              <svg class="w-12 h-12 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
              </svg>
            </div>
            <h3 class="text-xl font-semibold text-slate-900 dark:text-white">LapZone</h3>
            <p class="text-slate-600 dark:text-slate-300">Premium Laptop Store</p>
          </div>
        </div>
      </div>

      <!-- Values -->
      <div class="mb-16">
        <h2 class="text-3xl font-bold text-center text-gray-900 dark:text-white mb-12">Giá trị cốt lõi</h2>
        <div class="grid md:grid-cols-3 gap-8">
          <Card class="text-center p-6">
            <div class="w-16 h-16 bg-blue-100 dark:bg-blue-900 rounded-full flex items-center justify-center mx-auto mb-4">
              <svg class="w-8 h-8 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-3">Chất lượng</h3>
            <p class="text-gray-600 dark:text-gray-300">
              Chúng tôi chỉ cung cấp những sản phẩm chính hãng với chất lượng tốt nhất từ các thương hiệu uy tín.
            </p>
          </Card>
          
          <Card class="text-center p-6">
            <div class="w-16 h-16 bg-green-100 dark:bg-green-900 rounded-full flex items-center justify-center mx-auto mb-4">
              <svg class="w-8 h-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"></path>
              </svg>
            </div>
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-3">Tin cậy</h3>
            <p class="text-gray-600 dark:text-gray-300">
              Khách hàng là trung tâm của mọi hoạt động. Chúng tôi cam kết mang đến dịch vụ tận tâm và đáng tin cậy.
            </p>
          </Card>
          
          <Card class="text-center p-6">
            <div class="w-16 h-16 bg-purple-100 dark:bg-purple-900 rounded-full flex items-center justify-center mx-auto mb-4">
              <svg class="w-8 h-8 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
              </svg>
            </div>
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-3">Đổi mới</h3>
            <p class="text-gray-600 dark:text-gray-300">
              Luôn cập nhật những công nghệ mới nhất và mang đến trải nghiệm mua sắm hiện đại nhất.
            </p>
          </Card>
        </div>
      </div>

      <!-- Team -->
      <div class="mb-16">
        <h2 class="text-3xl font-bold text-center text-gray-900 dark:text-white mb-12">Đội ngũ của chúng tôi</h2>
        <div class="grid md:grid-cols-4 gap-6">
          <Card class="text-center p-6">
            <div class="w-20 h-20 bg-gradient-to-br from-blue-400 to-blue-600 rounded-full mx-auto mb-4 flex items-center justify-center">
              <span class="text-white font-bold text-xl">CEO</span>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-1">Nguyễn Văn A</h3>
            <p class="text-sm text-gray-600 dark:text-gray-400">Giám đốc điều hành</p>
          </Card>
          
          <Card class="text-center p-6">
            <div class="w-20 h-20 bg-gradient-to-br from-green-400 to-green-600 rounded-full mx-auto mb-4 flex items-center justify-center">
              <span class="text-white font-bold text-xl">CTO</span>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-1">Trần Thị B</h3>
            <p class="text-sm text-gray-600 dark:text-gray-400">Giám đốc công nghệ</p>
          </Card>
          
          <Card class="text-center p-6">
            <div class="w-20 h-20 bg-gradient-to-br from-purple-400 to-purple-600 rounded-full mx-auto mb-4 flex items-center justify-center">
              <span class="text-white font-bold text-xl">CMO</span>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-1">Lê Văn C</h3>
            <p class="text-sm text-gray-600 dark:text-gray-400">Giám đốc marketing</p>
          </Card>
          
          <Card class="text-center p-6">
            <div class="w-20 h-20 bg-gradient-to-br from-orange-400 to-orange-600 rounded-full mx-auto mb-4 flex items-center justify-center">
              <span class="text-white font-bold text-xl">CFO</span>
            </div>
            <h3 class="font-semibold text-gray-900 dark:text-white mb-1">Phạm Thị D</h3>
            <p class="text-sm text-gray-600 dark:text-gray-400">Giám đốc tài chính</p>
          </Card>
        </div>
      </div>

      <!-- Stats -->
      <div class="bg-slate-800 dark:bg-slate-900 rounded-2xl p-8 mb-16">
        <h2 class="text-3xl font-bold text-center text-white mb-12">Thành tựu của chúng tôi</h2>
        <div class="grid md:grid-cols-4 gap-8">
          <div class="text-center">
            <div class="text-4xl font-bold text-blue-400 mb-2">50+</div>
            <div class="text-slate-300">Cửa hàng</div>
          </div>
          <div class="text-center">
            <div class="text-4xl font-bold text-green-400 mb-2">100K+</div>
            <div class="text-slate-300">Khách hàng</div>
          </div>
          <div class="text-center">
            <div class="text-4xl font-bold text-purple-400 mb-2">10+</div>
            <div class="text-slate-300">Năm kinh nghiệm</div>
          </div>
          <div class="text-center">
            <div class="text-4xl font-bold text-orange-400 mb-2">99%</div>
            <div class="text-slate-300">Hài lòng</div>
          </div>
        </div>
      </div>

      <!-- CTA -->
      <div class="text-center">
        <h2 class="text-3xl font-bold text-gray-900 dark:text-white mb-4">
          Sẵn sàng trải nghiệm dịch vụ của chúng tôi?
        </h2>
        <p class="text-xl text-gray-600 dark:text-gray-300 mb-8">
          Khám phá ngay những sản phẩm laptop chất lượng cao với giá cả hợp lý.
        </p>
        <div class="flex flex-col sm:flex-row gap-4 justify-center">
          <Button @click="$router.push('/app/products')" size="lg">
            Xem sản phẩm
          </Button>
          <Button @click="$router.push('/app/contact')" variant="outline" size="lg">
            Liên hệ ngay
          </Button>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import Card from '../components/Card.vue'
import Button from '../components/Button.vue'

// Initialize dark mode on mount
onMounted(() => {
  const savedTheme = localStorage.getItem('theme')
  const htmlElement = document.documentElement
  
  if (savedTheme === 'dark') {
    htmlElement.classList.add('dark')
    htmlElement.style.colorScheme = 'dark'
    htmlElement.style.backgroundColor = '#111827'
  }
})
</script>


