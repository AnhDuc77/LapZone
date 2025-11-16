<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <!-- Hero Banner Carousel -->
    <section class="relative overflow-hidden">
      <!-- Carousel Container -->
      <div class="relative h-[80vh] min-h-[600px]">
        <!-- Carousel Slides -->
        <div 
          class="absolute inset-0 transition-transform duration-1000 ease-in-out"
          :style="{ transform: `translateX(-${currentSlide * 100}%)` }"
        >
          <div 
            v-for="(slide, index) in carouselSlides" 
            :key="index"
            class="absolute inset-0 w-full h-full"
            :style="{ left: `${index * 100}%` }"
          >
            <!-- Background Image -->
            <div 
              class="absolute inset-0 bg-cover bg-center bg-no-repeat"
              :style="{ backgroundImage: `url(${slide.image})` }"
            >
              <div class="absolute inset-0 bg-black/40"></div>
            </div>
            
            <!-- Content Overlay -->
            <div class="absolute inset-0 flex items-center">
              <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 w-full">
                <div class="text-center text-white">
                  <!-- Badge -->
                  <div class="inline-flex items-center px-6 py-3 rounded-full bg-white/20 backdrop-blur-md text-white text-sm font-medium mb-8 shadow-lg fade-in-up">
                    <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
                    </svg>
                    {{ slide.badge }}
                  </div>
                  
                  <!-- Title -->
                  <h1 class="text-5xl md:text-7xl font-bold mb-8 leading-tight fade-in-up" style="animation-delay: 0.2s">
                    {{ slide.title }}
                  </h1>
                  
                  <!-- Subtitle -->
                  <p class="text-xl md:text-2xl text-blue-100 max-w-4xl mx-auto leading-relaxed mb-10 fade-in-up" style="animation-delay: 0.4s">
                    {{ slide.subtitle }}
                  </p>
                  
                  <!-- CTA Buttons -->
                  <div class="flex flex-col sm:flex-row gap-6 justify-center fade-in-up" style="animation-delay: 0.6s">
                    <button 
                      @click="$router.push(slide.primaryAction.route)" 
                      class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold bg-white text-blue-600 hover:bg-gray-100 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl"
                    >
                      <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                      </svg>
                      {{ slide.primaryAction.text }}
                    </button>
                    <button 
                      @click="$router.push(slide.secondaryAction.route)" 
                      class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold border-2 border-white text-white hover:bg-white hover:text-blue-600 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl"
                    >
                      <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                      </svg>
                      {{ slide.secondaryAction.text }}
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- Navigation Arrows -->
        <button 
          @click="previousSlide"
          class="absolute left-4 top-1/2 -translate-y-1/2 z-10 p-3 rounded-full bg-white/20 backdrop-blur-md text-white hover:bg-white/30 transition-all duration-300 group"
        >
          <svg class="w-6 h-6 group-hover:scale-110 transition-transform duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"></path>
          </svg>
        </button>
        
        <button 
          @click="nextSlide"
          class="absolute right-4 top-1/2 -translate-y-1/2 z-10 p-3 rounded-full bg-white/20 backdrop-blur-md text-white hover:bg-white/30 transition-all duration-300 group"
        >
          <svg class="w-6 h-6 group-hover:scale-110 transition-transform duration-200" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path>
          </svg>
        </button>
        
        <!-- Slide Indicators -->
        <div class="absolute bottom-8 left-1/2 -translate-x-1/2 z-10 flex space-x-3">
          <button 
            v-for="(slide, index) in carouselSlides" 
            :key="index"
            @click="goToSlide(index)"
            class="w-3 h-3 rounded-full transition-all duration-300"
            :class="currentSlide === index ? 'bg-white scale-125' : 'bg-white/50 hover:bg-white/75'"
          ></button>
        </div>
        
        <!-- Floating decorative elements -->
        <div class="absolute inset-0 overflow-hidden pointer-events-none">
          <div class="absolute top-20 left-10 w-20 h-20 bg-white/10 rounded-full animate-pulse"></div>
          <div class="absolute top-40 right-20 w-16 h-16 bg-yellow-400/20 rounded-full animate-bounce"></div>
          <div class="absolute bottom-20 left-20 w-12 h-12 bg-orange-400/20 rounded-full animate-pulse"></div>
          <div class="absolute top-60 left-1/3 w-8 h-8 bg-pink-400/20 rounded-full animate-ping"></div>
          <div class="absolute bottom-40 right-1/3 w-14 h-14 bg-green-400/20 rounded-full animate-pulse"></div>
        </div>
      </div>
    </section>

    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-20">
      <!-- Featured Brands Banner -->
      <section class="mb-24">
        <div class="text-center mb-16">
          <h2 class="text-4xl md:text-5xl font-bold text-gray-900 dark:text-white mb-6 scroll-fade-in">Thương hiệu đối tác</h2>
          <p class="text-xl text-gray-600 dark:text-gray-300 scroll-fade-in" style="animation-delay: 0.2s">Những thương hiệu laptop hàng đầu thế giới</p>
        </div>
        
        <div class="grid grid-cols-2 md:grid-cols-6 gap-8 items-center">
          <div 
            v-for="(brand, index) in brands" 
            :key="brand.id || index" 
            @click="handleBrandClick(brand.id!)"
            class="flex items-center justify-center p-8 bg-white dark:bg-gray-800 rounded-2xl shadow-lg hover:shadow-2xl transition-all duration-300 hover:scale-105 group scroll-fade-in cursor-pointer" 
            :style="`animation-delay: ${index * 0.1}s`"
          >
            <div v-if="brand.logo" class="w-20 h-20 rounded-2xl flex items-center justify-center">
              <img :src="brand.logo" :alt="brand.name" class="w-full h-full object-contain" />
            </div>
            <div v-else class="w-20 h-20 rounded-2xl flex items-center justify-center shadow-lg group-hover:shadow-xl transition-all duration-300 bg-gradient-to-br from-blue-600 to-blue-700">
              <span class="text-white font-bold text-2xl">{{ brand.name?.charAt(0).toUpperCase() || '?' }}</span>
            </div>
          </div>
        </div>
      </section>

      <!-- Stats Section -->
      <section class="mb-24">
        <div class="grid grid-cols-2 md:grid-cols-4 gap-8">
          <Card v-for="(stat, index) in stats" :key="index" hover class="text-center group scroll-fade-in" :style="`animation-delay: ${index * 0.1}s`">
            <div class="flex flex-col items-center p-6">
              <div class="w-20 h-20 rounded-3xl flex items-center justify-center mb-6 shadow-xl group-hover:shadow-2xl transition-all duration-300 group-hover:scale-110" :class="stat.iconBg">
                <svg class="w-10 h-10 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" :d="stat.iconPath"></path>
                </svg>
              </div>
              <p class="text-sm font-medium text-gray-600 dark:text-gray-400 mb-2">{{ stat.label }}</p>
              <p class="text-4xl font-bold text-gray-900 dark:text-white mb-2">{{ stat.value }}</p>
              <div class="flex items-center text-green-600 dark:text-green-400 text-sm">
                <svg class="w-4 h-4 mr-1" fill="currentColor" viewBox="0 0 20 20">
                  <path fill-rule="evenodd" d="M5.293 7.293a1 1 0 011.414 0L10 10.586l3.293-3.293a1 1 0 111.414 1.414l-4 4a1 1 0 01-1.414 0l-4-4a1 1 0 010-1.414z" clip-rule="evenodd"></path>
                </svg>
                {{ stat.trend }}
              </div>
            </div>
          </Card>
        </div>
      </section>

      <!-- Features Section -->
      <section class="mb-24">
        <div class="text-center mb-16">
          <h2 class="text-4xl md:text-5xl font-bold text-gray-900 dark:text-white mb-6 scroll-fade-in">Tại sao chọn LapZone?</h2>
          <p class="text-xl text-gray-600 dark:text-gray-300 max-w-3xl mx-auto scroll-fade-in" style="animation-delay: 0.2s">Những lý do khiến khách hàng tin tưởng và lựa chọn chúng tôi</p>
        </div>
        
        <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
          <Card v-for="(feature, index) in features" :key="index" hover class="text-center group scroll-fade-in" :style="`animation-delay: ${index * 0.2}s`">
            <div class="flex flex-col items-center p-8">
              <div class="w-24 h-24 rounded-3xl flex items-center justify-center mb-8 shadow-xl group-hover:shadow-2xl transition-all duration-300 group-hover:scale-110" :class="feature.iconBg">
                <svg class="w-12 h-12 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" :d="feature.iconPath"></path>
                </svg>
              </div>
              <h3 class="text-2xl font-bold mb-4 text-gray-900 dark:text-white">{{ feature.title }}</h3>
              <p class="text-gray-600 dark:text-gray-300 leading-relaxed text-lg">{{ feature.description }}</p>
            </div>
          </Card>
        </div>
      </section>

      <!-- Promotional Banner -->
      <section class="mb-24">
        <Card class="bg-gradient-to-r from-orange-500 via-red-500 to-pink-500 text-white overflow-hidden relative scroll-fade-in">
          <div class="absolute inset-0 bg-black/20"></div>
          <div class="relative p-16 text-center">
            <div class="inline-flex items-center px-6 py-3 rounded-full bg-white/20 backdrop-blur-sm text-white text-sm font-medium mb-8">
              <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
              Khuyến mãi đặc biệt
            </div>
            <h2 class="text-5xl font-bold mb-6">Giảm giá lên đến 30%</h2>
            <p class="text-2xl text-orange-100 mb-10 max-w-3xl mx-auto">
              Cơ hội vàng để sở hữu laptop cao cấp với mức giá tốt nhất trong năm
            </p>
            <div class="flex flex-col sm:flex-row gap-6 justify-center">
              <button @click="$router.push('/app/products')" class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold bg-white text-orange-600 hover:bg-gray-100 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl">
                <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                </svg>
                Mua ngay
              </button>
              <button @click="$router.push('/app/profile')" class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold border-2 border-white text-white hover:bg-white hover:text-orange-600 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl">
                <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"></path>
                </svg>
                Đăng ký nhận ưu đãi
              </button>
            </div>
          </div>
        </Card>
      </section>

      <!-- CTA Section -->
      <section>
        <Card class="bg-gradient-to-r from-blue-600 to-purple-600 text-white scroll-fade-in">
          <div class="text-center py-20">
            <h2 class="text-5xl font-bold mb-8">
              Sẵn sàng tìm laptop phù hợp?
            </h2>
            <p class="text-blue-100 mb-10 text-2xl max-w-4xl mx-auto">
              Khám phá bộ sưu tập laptop đa dạng với giá cả hợp lý và chất lượng đảm bảo
            </p>
            <div class="flex flex-col sm:flex-row gap-6 justify-center">
              <button @click="$router.push('/app/products')" class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold bg-white text-blue-600 hover:bg-gray-100 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl">
                <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                </svg>
                Xem sản phẩm ngay
              </button>
              <button @click="$router.push('/app/profile')" class="inline-flex items-center justify-center px-8 py-4 text-lg font-semibold border-2 border-white text-white hover:bg-white hover:text-blue-600 shadow-2xl hover:shadow-3xl transform hover:scale-105 transition-all duration-300 rounded-xl">
                <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"></path>
                </svg>
                Tạo tài khoản
              </button>
            </div>
          </div>
        </Card>
      </section>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import { useTheme } from '@/composables'
import { brandService } from '@/services'

const router = useRouter()

const { initTheme } = useTheme()

// Carousel data
const currentSlide = ref(0)
const autoSlideInterval = ref<NodeJS.Timeout | null>(null)

const carouselSlides = ref([
  {
    image: 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?ixlib=rb-4.0.3&auto=format&fit=crop&w=2071&q=80',
    badge: 'Cửa hàng laptop hàng đầu Việt Nam',
    title: 'Chào mừng đến với LapZone',
    subtitle: 'Khám phá thế giới công nghệ với những chiếc laptop cao cấp từ các thương hiệu hàng đầu thế giới. Chất lượng vượt trội, giá cả hợp lý, dịch vụ tận tâm.',
    primaryAction: {
      text: 'Khám phá sản phẩm',
      route: '/app/products'
    },
    secondaryAction: {
      text: 'Tìm hiểu thêm',
      route: '/app/about'
    }
  },
  {
    image: 'https://images.unsplash.com/photo-1517336714731-489689fd1ca8?ixlib=rb-4.0.3&auto=format&fit=crop&w=2026&q=80',
    badge: 'Sản phẩm mới nhất 2024',
    title: 'MacBook Pro M3 Series',
    subtitle: 'Trải nghiệm hiệu năng vượt trội với chip M3 mới nhất. Thiết kế sang trọng, màn hình Liquid Retina XDR tuyệt đẹp và thời lượng pin lên đến 22 giờ.',
    primaryAction: {
      text: 'Xem MacBook Pro',
      route: '/app/products'
    },
    secondaryAction: {
      text: 'So sánh sản phẩm',
      route: '/app/products'
    }
  },
  {
    image: 'https://images.unsplash.com/photo-1587831990711-23ca6441447b?ixlib=rb-4.0.3&auto=format&fit=crop&w=2026&q=80',
    badge: 'Gaming Laptop Collection',
    title: 'ASUS ROG Gaming Series',
    subtitle: 'Chinh phục mọi tựa game với hiệu năng RTX 40 Series và màn hình 240Hz. Thiết kế RGB đầy cá tính, tản nhiệt hiệu quả và âm thanh Dolby Atmos.',
    primaryAction: {
      text: 'Xem Gaming Laptop',
      route: '/app/products'
    },
    secondaryAction: {
      text: 'Tư vấn cấu hình',
      route: '/app/profile'
    }
  },
  {
    image: 'https://images.unsplash.com/photo-1593640408182-31c70c8268f5?ixlib=rb-4.0.3&auto=format&fit=crop&w=2026&q=80',
    badge: 'Business & Productivity',
    title: 'ThinkPad X1 Carbon',
    subtitle: 'Lựa chọn hoàn hảo cho doanh nhân và chuyên gia. Bàn phím ThinkPad huyền thoại, bảo mật cao cấp và độ bền quân đội. Hiệu năng ổn định, pin lâu.',
    primaryAction: {
      text: 'Xem ThinkPad',
      route: '/app/products'
    },
    secondaryAction: {
      text: 'Đăng ký nhận tư vấn',
      route: '/app/profile'
    }
  }
])

// Carousel functions
const nextSlide = () => {
  currentSlide.value = (currentSlide.value + 1) % carouselSlides.value.length
}

const previousSlide = () => {
  currentSlide.value = currentSlide.value === 0 ? carouselSlides.value.length - 1 : currentSlide.value - 1
}

const goToSlide = (index: number) => {
  currentSlide.value = index
}

const startAutoSlide = () => {
  autoSlideInterval.value = setInterval(nextSlide, 5000) // Change slide every 5 seconds
}

const stopAutoSlide = () => {
  if (autoSlideInterval.value) {
    clearInterval(autoSlideInterval.value)
    autoSlideInterval.value = null
  }
}

// Brand data
const brands = ref<Array<{ id?: number, name?: string, logo?: string }>>([])

// Stats data
const stats = ref([
  {
    label: 'Khách hàng',
    value: '1,234',
    trend: '+12% tháng này',
    iconBg: 'bg-gradient-to-br from-blue-500 to-blue-600',
    iconPath: 'M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z'
  },
  {
    label: 'Sản phẩm',
    value: '156',
    trend: '+8% tháng này',
    iconBg: 'bg-gradient-to-br from-green-500 to-green-600',
    iconPath: 'M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z'
  },
  {
    label: 'Doanh thu',
    value: '2.5B',
    trend: '+15% tháng này',
    iconBg: 'bg-gradient-to-br from-yellow-500 to-yellow-600',
    iconPath: 'M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z'
  },
  {
    label: 'Đơn hàng',
    value: '89',
    trend: '+22% tháng này',
    iconBg: 'bg-gradient-to-br from-purple-500 to-purple-600',
    iconPath: 'M9 5H7a2 2 0 00-2 2v10a2 2 0 002 2h8a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2'
  }
])

// Features data
const features = ref([
  {
    title: 'Sản phẩm đa dạng',
    description: 'Nhiều loại laptop từ các thương hiệu nổi tiếng như Apple, Dell, HP, Lenovo, ASUS với đầy đủ các dòng sản phẩm từ phổ thông đến cao cấp',
    iconBg: 'bg-gradient-to-br from-blue-500 to-blue-600',
    iconPath: 'M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z'
  },
  {
    title: 'Giá cả hợp lý',
    description: 'Giá cả cạnh tranh và nhiều chương trình khuyến mãi hấp dẫn, đảm bảo khách hàng luôn có được sản phẩm tốt nhất với mức giá phù hợp',
    iconBg: 'bg-gradient-to-br from-green-500 to-green-600',
    iconPath: 'M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z'
  },
  {
    title: 'Bảo hành tốt',
    description: 'Chế độ bảo hành và hỗ trợ khách hàng tận tình, chuyên nghiệp với đội ngũ kỹ thuật viên giàu kinh nghiệm',
    iconBg: 'bg-gradient-to-br from-purple-500 to-purple-600',
    iconPath: 'M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z'
  }
])

// Load brands from API
const loadBrands = async () => {
  try {
    const brandsList = await brandService.getAllBrands(6) // Limit to 6 brands
    brands.value = brandsList.slice(0, 6) // Ensure max 6 brands
  } catch (error) {
    console.error('Error loading brands:', error)
    // Fallback to empty array if API fails
    brands.value = []
  }
}

// Handle brand click - navigate to products with brand filter
const handleBrandClick = (brandId: number) => {
  router.push(`/app/products?brand=${brandId}`)
}

// Initialize dark mode and carousel setup
onMounted(() => {
  initTheme()
  startAutoSlide()
  loadBrands()
})

onUnmounted(() => {
  stopAutoSlide()
})
</script>

<style scoped>
/* Fade in animations */
.fade-in-up {
  opacity: 0;
  transform: translateY(30px);
  animation: fadeInUp 0.8s ease-out forwards;
}

@keyframes fadeInUp {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
