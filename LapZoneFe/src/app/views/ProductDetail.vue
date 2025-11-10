<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- Breadcrumb -->
      <nav class="flex mb-8" aria-label="Breadcrumb">
        <ol class="inline-flex items-center space-x-2">
          <li>
            <router-link to="/app" class="text-gray-500 dark:text-gray-400 hover:text-blue-600 dark:hover:text-blue-400 transition-colors">Trang chủ</router-link>
          </li>
          <li class="flex items-center">
            <svg class="w-4 h-4 text-gray-400 dark:text-gray-500 mx-2" fill="currentColor" viewBox="0 0 20 20">
              <path fill-rule="evenodd" d="M7.293 14.707a1 1 0 010-1.414L10.586 10 7.293 6.707a1 1 0 011.414-1.414l4 4a1 1 0 010 1.414l-4 4a1 1 0 01-1.414 0z" clip-rule="evenodd"></path>
            </svg>
            <router-link to="/app/products" class="text-gray-500 dark:text-gray-400 hover:text-blue-600 dark:hover:text-blue-400 transition-colors">Sản phẩm</router-link>
          </li>
          <li class="flex items-center">
            <svg class="w-4 h-4 text-gray-400 dark:text-gray-500 mx-2" fill="currentColor" viewBox="0 0 20 20">
              <path fill-rule="evenodd" d="M7.293 14.707a1 1 0 010-1.414L10.586 10 7.293 6.707a1 1 0 011.414-1.414l4 4a1 1 0 010 1.414l-4 4a1 1 0 01-1.414 0z" clip-rule="evenodd"></path>
            </svg>
            <span class="text-gray-700 dark:text-gray-300 font-medium">{{ product.name }}</span>
          </li>
        </ol>
      </nav>

      <div class="grid grid-cols-1 lg:grid-cols-2 gap-12 mb-16">
        <!-- Product Images -->
        <div class="space-y-4">
          <Card class="overflow-hidden">
            <!-- Main Image -->
            <div class="aspect-w-16 aspect-h-12 bg-gray-100 dark:bg-gray-800 rounded-xl mb-4 overflow-hidden">
              <div class="w-full h-96 bg-gradient-to-br from-gray-100 to-gray-200 dark:from-gray-700 dark:to-gray-800 flex items-center justify-center hover:scale-105 transition-transform duration-500">
                <svg class="w-32 h-32 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                </svg>
              </div>
            </div>
            
            <!-- Thumbnail Gallery -->
            <div class="grid grid-cols-5 gap-3">
              <button v-for="i in 5" :key="i" 
                @click="selectedImage = i"
                :class="[
                  'aspect-w-1 aspect-h-1 bg-gray-100 dark:bg-gray-800 rounded-lg cursor-pointer border-2 transition-all duration-300 hover:shadow-lg',
                  selectedImage === i ? 'border-blue-600 dark:border-blue-500 ring-2 ring-blue-200 dark:ring-blue-800 shadow-lg' : 'border-gray-200 dark:border-gray-700 hover:border-blue-400 dark:hover:border-blue-600'
                ]"
              >
                <div class="w-full h-20 bg-gradient-to-br from-gray-100 to-gray-200 dark:from-gray-700 dark:to-gray-800 flex items-center justify-center rounded-lg">
                  <svg class="w-6 h-6 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"></path>
                  </svg>
                </div>
              </button>
            </div>
          </Card>
        </div>

        <!-- Product Info -->
        <div class="space-y-6">
          <!-- Product Name & Brand -->
          <div>
            <div class="flex items-center space-x-3 mb-2">
              <span class="text-sm font-medium text-gray-600 dark:text-gray-400 px-3 py-1 bg-gray-100 dark:bg-gray-800 rounded-full">{{ product.brand }}</span>
              <span v-if="product.inStock" class="px-3 py-1 bg-green-100 dark:bg-green-900/30 text-green-700 dark:text-green-400 text-xs font-bold rounded-full">Còn hàng</span>
              <span v-else class="px-3 py-1 bg-red-100 dark:bg-red-900/30 text-red-700 dark:text-red-400 text-xs font-bold rounded-full">Hết hàng</span>
            </div>
            <h1 class="text-3xl md:text-4xl font-bold text-gray-900 dark:text-white mb-4">{{ product.name }}</h1>
            
            <!-- Rating & Reviews -->
            <div class="flex items-center space-x-4">
              <div class="flex items-center">
                <svg v-for="i in 5" :key="i" class="w-5 h-5 text-yellow-400" fill="currentColor" viewBox="0 0 20 20">
                  <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                </svg>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ product.rating }}</span>
              </div>
              <span class="text-sm text-gray-400 dark:text-gray-500">•</span>
              <a href="#reviews" class="text-sm text-blue-600 dark:text-blue-400 hover:underline font-medium">{{ product.reviewCount }} đánh giá</a>
              <span class="text-sm text-gray-400 dark:text-gray-500">•</span>
              <span class="text-sm text-gray-600 dark:text-gray-400">{{ product.soldCount }} đã bán</span>
            </div>
          </div>

          <!-- Price -->
          <Card class="bg-gradient-to-br from-blue-50 to-purple-50 dark:from-blue-900/30 dark:to-purple-900/30 border-blue-200 dark:border-blue-800">
            <div class="flex items-center justify-between">
              <div>
                <div class="text-4xl font-bold text-gray-900 dark:text-white">{{ formatPrice(product.price) }}</div>
                <div v-if="product.originalPrice" class="flex items-center space-x-3 mt-2">
                  <span class="text-lg text-gray-500 dark:text-gray-400 line-through">{{ formatPrice(product.originalPrice) }}</span>
                  <span class="text-sm text-green-600 dark:text-green-400 font-semibold">Tiết kiệm {{ formatPrice(product.originalPrice - product.price) }}</span>
                </div>
              </div>
              <div v-if="product.discount" class="bg-red-500 text-white px-6 py-3 rounded-full shadow-lg font-bold text-xl animate-pulse">
                -{{ product.discount }}%
              </div>
            </div>
          </Card>

          <!-- Variants -->
          <div class="space-y-6">
            <!-- Color -->
            <div>
              <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">Màu sắc: <span class="text-blue-600 dark:text-blue-400">{{ selectedColor }}</span></h3>
              <div class="flex space-x-3">
                <button v-for="color in product.colors" :key="color.name"
                  @click="selectedColor = color.name"
                  :class="[
                    'w-14 h-14 rounded-xl border-2 transition-all duration-300 hover:shadow-lg relative',
                    selectedColor === color.name ? 'border-blue-600 dark:border-blue-500 ring-4 ring-blue-200 dark:ring-blue-800 shadow-xl scale-110' : 'border-gray-300 dark:border-gray-600 hover:border-blue-400 dark:hover:border-blue-500 hover:scale-105'
                  ]"
                  :style="{ backgroundColor: color.hex }"
                  :title="color.name"
                >
                  <svg v-if="selectedColor === color.name" class="absolute inset-0 m-auto w-6 h-6 text-white drop-shadow-lg" fill="currentColor" viewBox="0 0 20 20">
                    <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path>
                  </svg>
                </button>
              </div>
            </div>

            <!-- Storage -->
            <div>
              <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">Dung lượng lưu trữ</h3>
              <div class="grid grid-cols-3 gap-3">
                <button v-for="storage in product.storage" :key="storage"
                  @click="selectedStorage = storage"
                  :class="[
                    'px-4 py-3 text-sm font-bold rounded-xl border-2 transition-all duration-300 hover:shadow-lg',
                    selectedStorage === storage 
                      ? 'border-blue-600 dark:border-blue-500 bg-blue-600 dark:bg-blue-600 text-white shadow-xl scale-105' 
                      : 'border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 text-gray-700 dark:text-gray-300 hover:border-blue-400 dark:hover:border-blue-500 hover:scale-105'
                  ]"
                >
                  {{ storage }}
                </button>
              </div>
            </div>

            <!-- RAM -->
            <div>
              <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">RAM</h3>
              <div class="grid grid-cols-3 gap-3">
                <button v-for="ram in product.ram" :key="ram"
                  @click="selectedRam = ram"
                  :class="[
                    'px-4 py-3 text-sm font-bold rounded-xl border-2 transition-all duration-300 hover:shadow-lg',
                    selectedRam === ram 
                      ? 'border-blue-600 dark:border-blue-500 bg-blue-600 dark:bg-blue-600 text-white shadow-xl scale-105' 
                      : 'border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 text-gray-700 dark:text-gray-300 hover:border-blue-400 dark:hover:border-blue-500 hover:scale-105'
                  ]"
                >
                  {{ ram }}
                </button>
              </div>
            </div>
          </div>

          <!-- Quantity -->
          <div>
            <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">Số lượng</h3>
            <div class="flex items-center space-x-4">
              <div class="flex items-center border-2 border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 rounded-xl overflow-hidden shadow-md">
                <button 
                  @click="decreaseQuantity"
                  :disabled="quantity <= 1"
                  class="p-4 text-gray-600 dark:text-gray-400 hover:text-white hover:bg-blue-600 dark:hover:bg-blue-600 disabled:opacity-50 disabled:cursor-not-allowed transition-all duration-300"
                >
                  <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M20 12H4"></path>
                  </svg>
                </button>
                <span class="px-8 py-4 text-xl font-bold text-gray-900 dark:text-white">{{ quantity }}</span>
                <button 
                  @click="increaseQuantity"
                  class="p-4 text-gray-600 dark:text-gray-400 hover:text-white hover:bg-blue-600 dark:hover:bg-blue-600 transition-all duration-300"
                >
                  <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M12 6v6m0 0v6m0-6h6m-6 0H6"></path>
                  </svg>
                </button>
              </div>
              <span class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ product.stockCount }} sản phẩm có sẵn</span>
            </div>
          </div>

          <!-- Action Buttons -->
          <div class="flex flex-col sm:flex-row space-y-3 sm:space-y-0 sm:space-x-4">
            <Button @click="addToCart" size="xl" class="flex-1 shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300">
              <svg class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4m0 0L7 13m0 0l-2.5 5M7 13l2.5 5m6-5v6a2 2 0 01-2 2H9a2 2 0 01-2-2v-6m8 0V9a2 2 0 00-2-2H9a2 2 0 00-2 2v4.01"></path>
              </svg>
              Thêm vào giỏ hàng
            </Button>
            <Button @click="buyNow" variant="success" size="xl" class="flex-1 shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300">
              <svg class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
              </svg>
              Mua ngay
            </Button>
          </div>

          <!-- Product Highlights -->
          <Card class="bg-gradient-to-br from-green-50 to-emerald-50 dark:from-green-900/20 dark:to-emerald-900/20 border-green-200 dark:border-green-800">
            <h3 class="text-lg font-bold text-gray-900 dark:text-white mb-4 flex items-center">
              <svg class="w-6 h-6 mr-2 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
              Điểm nổi bật
            </h3>
            <ul class="space-y-3">
              <li v-for="(highlight, index) in product.highlights" :key="index" class="flex items-start group">
                <svg class="w-6 h-6 text-green-600 dark:text-green-400 mr-3 mt-0.5 flex-shrink-0 group-hover:scale-110 transition-transform duration-300" fill="currentColor" viewBox="0 0 20 20">
                  <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path>
                </svg>
                <span class="text-gray-700 dark:text-gray-300 font-medium">{{ highlight }}</span>
              </li>
            </ul>
          </Card>
        </div>
      </div>

      <!-- Tabs Section -->
      <div class="mb-16">
        <div class="border-b border-gray-200 dark:border-gray-800 mb-8">
          <nav class="flex space-x-8 overflow-x-auto">
            <button v-for="tab in tabs" :key="tab.id"
              @click="activeTab = tab.id"
              :class="[
                'pb-4 px-2 text-base font-semibold border-b-2 transition-all duration-300 whitespace-nowrap',
                activeTab === tab.id 
                  ? 'border-blue-600 dark:border-blue-500 text-blue-600 dark:text-blue-400' 
                  : 'border-transparent text-gray-600 dark:text-gray-400 hover:text-gray-900 dark:hover:text-gray-300 hover:border-gray-300 dark:hover:border-gray-600'
              ]"
            >
              {{ tab.name }}
            </button>
          </nav>
        </div>

        <!-- Tab Content -->
        <div class="animate-fade-in">
          <!-- Specifications -->
          <div v-if="activeTab === 'specs'">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Thông số kỹ thuật</h2>
              </div>
              <div class="p-6">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-8">
                  <div v-for="(spec, category) in product.specs" :key="category" class="space-y-4">
                    <h3 class="text-lg font-bold text-gray-900 dark:text-white bg-gradient-to-r from-blue-600 to-purple-600 bg-clip-text text-transparent border-b-2 border-blue-200 dark:border-blue-800 pb-2">{{ category }}</h3>
                    <div v-for="(value, key) in spec" :key="key" class="flex justify-between py-3 border-b border-gray-100 dark:border-gray-800 hover:bg-gray-50 dark:hover:bg-gray-800/50 px-2 rounded transition-colors">
                      <span class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ key }}</span>
                      <span class="text-sm font-bold text-gray-900 dark:text-white text-right">{{ value }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </Card>
          </div>

          <!-- Description -->
          <div v-if="activeTab === 'description'">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Mô tả sản phẩm</h2>
              </div>
              <div class="p-6 prose dark:prose-invert max-w-none">
                <p class="text-gray-700 dark:text-gray-300 leading-relaxed text-lg mb-6">{{ product.description }}</p>
                
                <h3 class="text-2xl font-bold text-gray-900 dark:text-white mt-8 mb-6">Tính năng nổi bật</h3>
                <ul class="space-y-4">
                  <li v-for="(feature, index) in product.features" :key="index" class="flex items-start group">
                    <svg class="w-6 h-6 text-blue-600 dark:text-blue-400 mr-4 mt-1 flex-shrink-0 group-hover:scale-110 transition-transform duration-300" fill="currentColor" viewBox="0 0 20 20">
                      <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path>
                    </svg>
                    <span class="text-gray-700 dark:text-gray-300 text-lg">{{ feature }}</span>
                  </li>
                </ul>
              </div>
            </Card>
          </div>

          <!-- Reviews -->
          <div v-if="activeTab === 'reviews'" id="reviews">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <div class="flex items-center justify-between">
                  <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Đánh giá sản phẩm</h2>
                  <Button @click="showReviewForm = !showReviewForm" variant="outline">
                    <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path>
                    </svg>
                    Viết đánh giá
                  </Button>
                </div>
              </div>
              
              <div class="p-6">
                <!-- Rating Summary -->
                <div class="grid grid-cols-1 md:grid-cols-3 gap-8 mb-8 pb-8 border-b border-gray-200 dark:border-gray-800">
                  <div class="text-center">
                    <div class="text-6xl font-bold text-gray-900 dark:text-white mb-2">{{ product.rating }}</div>
                    <div class="flex items-center justify-center mb-2">
                      <svg v-for="i in 5" :key="i" class="w-6 h-6 text-yellow-400" fill="currentColor" viewBox="0 0 20 20">
                        <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                      </svg>
                    </div>
                    <p class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ product.reviewCount }} đánh giá</p>
                  </div>
                  
                  <div class="col-span-2 space-y-3">
                    <div v-for="star in [5, 4, 3, 2, 1]" :key="star" class="flex items-center space-x-4">
                      <span class="text-sm text-gray-600 dark:text-gray-400 font-medium w-12">{{ star }} sao</span>
                      <div class="flex-1 bg-gray-200 dark:bg-gray-700 rounded-full h-3">
                        <div class="bg-gradient-to-r from-yellow-400 to-orange-400 h-3 rounded-full transition-all duration-500" :style="{ width: getRatingPercentage(star) + '%' }"></div>
                      </div>
                      <span class="text-sm text-gray-600 dark:text-gray-400 font-bold w-12 text-right">{{ getRatingCount(star) }}</span>
                    </div>
                  </div>
                </div>

                <!-- Review Form -->
                <div v-if="showReviewForm" class="mb-8 pb-8 border-b border-gray-200 dark:border-gray-800 animate-slide-down">
                  <h3 class="text-lg font-bold text-gray-900 dark:text-white mb-4">Viết đánh giá của bạn</h3>
                  <div class="space-y-4">
                    <div>
                      <label class="block text-sm font-semibold text-gray-700 dark:text-gray-300 mb-2">Đánh giá của bạn</label>
                      <div class="flex space-x-2">
                        <button v-for="star in 5" :key="star"
                          @click="newReview.rating = star"
                          class="transition-transform duration-300 hover:scale-125"
                        >
                          <svg class="w-10 h-10" :class="star <= newReview.rating ? 'text-yellow-400' : 'text-gray-300 dark:text-gray-600'" fill="currentColor" viewBox="0 0 20 20">
                            <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                          </svg>
                        </button>
                      </div>
                    </div>
                    <div>
                      <label class="block text-sm font-semibold text-gray-700 dark:text-gray-300 mb-2">Nhận xét</label>
                      <textarea 
                        v-model="newReview.comment"
                        rows="4"
                        class="w-full px-4 py-3 border-2 border-gray-300 dark:border-gray-600 rounded-xl bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500 focus:border-blue-500 transition-all duration-300"
                        placeholder="Chia sẻ trải nghiệm của bạn về sản phẩm..."
                      ></textarea>
                    </div>
                    <div class="flex space-x-3">
                      <Button @click="submitReview">Gửi đánh giá</Button>
                      <Button @click="showReviewForm = false" variant="outline">Hủy</Button>
                    </div>
                  </div>
                </div>

                <!-- Reviews List -->
                <div class="space-y-6 mb-8">
                  <div v-for="review in reviews" :key="review.id" class="pb-6 border-b border-gray-200 dark:border-gray-800 last:border-0 hover:bg-gray-50 dark:hover:bg-gray-800/50 p-4 rounded-xl transition-all duration-300">
                    <div class="flex items-start space-x-4">
                      <div class="w-14 h-14 bg-gradient-to-br from-blue-500 to-purple-500 rounded-full flex items-center justify-center flex-shrink-0 shadow-lg">
                        <span class="text-white font-bold text-lg">{{ review.user.charAt(0) }}</span>
                      </div>
                      <div class="flex-1">
                        <div class="flex items-center justify-between mb-2">
                          <div>
                            <h4 class="font-bold text-gray-900 dark:text-white">{{ review.user }}</h4>
                            <div class="flex items-center space-x-3 mt-1">
                              <div class="flex items-center">
                                <svg v-for="i in 5" :key="i" :class="i <= review.rating ? 'text-yellow-400' : 'text-gray-300 dark:text-gray-600'" class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
                                  <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                                </svg>
                              </div>
                              <span class="text-sm text-gray-500 dark:text-gray-400">{{ formatDate(review.date) }}</span>
                            </div>
                          </div>
                          <div v-if="review.verified" class="flex items-center space-x-1 text-green-600 dark:text-green-400 text-xs font-bold bg-green-50 dark:bg-green-900/30 px-3 py-1 rounded-full">
                            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
                              <path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path>
                            </svg>
                            <span>Đã mua hàng</span>
                          </div>
                        </div>
                        <p class="text-gray-700 dark:text-gray-300 mt-3 leading-relaxed">{{ review.comment }}</p>
                        
                        <!-- Helpful -->
                        <div class="flex items-center space-x-4 mt-4">
                          <button class="flex items-center space-x-2 text-sm text-gray-600 dark:text-gray-400 hover:text-blue-600 dark:hover:text-blue-400 transition-colors font-medium">
                            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10h4.764a2 2 0 011.789 2.894l-3.5 7A2 2 0 0115.263 21h-4.017c-.163 0-.326-.02-.485-.06L7 20m7-10V5a2 2 0 00-2-2h-.095c-.5 0-.905.405-.905.905 0 .714-.211 1.412-.608 2.006L7 11v9m7-10h-2M7 20H5a2 2 0 01-2-2v-6a2 2 0 012-2h2.5"></path>
                            </svg>
                            <span>Hữu ích ({{ review.helpful }})</span>
                          </button>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- Pagination for Reviews -->
                <div v-if="totalReviewsPages > 1">
                  <Pagination
                    :current-page="reviewsPage"
                    :total-pages="totalReviewsPages"
                    :total="allReviews.length"
                    :per-page="reviewsPerPage"
                    item-name="đánh giá"
                    @update:current-page="reviewsPage = $event"
                  />
                </div>
              </div>
            </Card>
          </div>

          <!-- Q&A -->
          <div v-if="activeTab === 'qa'">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <div class="flex items-center justify-between">
                  <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Câu hỏi về sản phẩm</h2>
                  <Button @click="showQuestionForm = !showQuestionForm" variant="outline">
                    <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8.228 9c.549-1.165 2.03-2 3.772-2 2.21 0 4 1.343 4 3 0 1.4-1.278 2.575-3.006 2.907-.542.104-.994.54-.994 1.093m0 3h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
                    </svg>
                    Đặt câu hỏi
                  </Button>
                </div>
              </div>
              
              <div class="p-6">
                <!-- Question Form -->
                <div v-if="showQuestionForm" class="mb-8 pb-8 border-b border-gray-200 dark:border-gray-800 animate-slide-down">
                  <h3 class="text-lg font-bold text-gray-900 dark:text-white mb-4">Đặt câu hỏi của bạn</h3>
                  <div class="space-y-4">
                    <textarea 
                      v-model="newQuestion"
                      rows="3"
                      class="w-full px-4 py-3 border-2 border-gray-300 dark:border-gray-600 rounded-xl bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500 focus:border-blue-500 transition-all duration-300"
                      placeholder="Nhập câu hỏi của bạn về sản phẩm..."
                    ></textarea>
                    <div class="flex space-x-3">
                      <Button @click="submitQuestion">Gửi câu hỏi</Button>
                      <Button @click="showQuestionForm = false" variant="outline">Hủy</Button>
                    </div>
                  </div>
                </div>

                <!-- Questions List -->
                <div class="space-y-6 mb-8">
                  <div v-for="qa in productQA" :key="qa.id" class="pb-6 border-b border-gray-200 dark:border-gray-800 last:border-0 hover:bg-gray-50 dark:hover:bg-gray-800/50 p-4 rounded-xl transition-all duration-300">
                    <div class="flex items-start space-x-4">
                      <div class="w-12 h-12 bg-blue-100 dark:bg-blue-900/30 rounded-full flex items-center justify-center flex-shrink-0 shadow-md">
                        <svg class="w-6 h-6 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8.228 9c.549-1.165 2.03-2 3.772-2 2.21 0 4 1.343 4 3 0 1.4-1.278 2.575-3.006 2.907-.542.104-.994.54-.994 1.093m0 3h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
                        </svg>
                      </div>
                      <div class="flex-1">
                        <div class="flex items-center justify-between mb-2">
                          <h4 class="font-bold text-gray-900 dark:text-white">{{ qa.user }}</h4>
                          <span class="text-sm text-gray-500 dark:text-gray-400">{{ formatDate(qa.date) }}</span>
                        </div>
                        <p class="text-gray-700 dark:text-gray-300 mb-4 font-medium">{{ qa.question }}</p>
                        
                        <!-- Answer -->
                        <div v-if="qa.answer" class="mt-4 pl-6 border-l-4 border-green-500 dark:border-green-600 bg-green-50 dark:bg-green-900/20 p-4 rounded-r-xl">
                          <div class="flex items-center space-x-2 mb-2">
                            <div class="w-6 h-6 bg-green-500 dark:bg-green-600 rounded-full flex items-center justify-center shadow-md">
                              <svg class="w-4 h-4 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                              </svg>
                            </div>
                            <span class="text-sm font-bold text-green-700 dark:text-green-400">Trả lời từ LapZone</span>
                          </div>
                          <p class="text-gray-700 dark:text-gray-300 font-medium">{{ qa.answer }}</p>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- Pagination for Q&A -->
                <div v-if="totalQAPages > 1">
                  <Pagination
                    :current-page="qaPage"
                    :total-pages="totalQAPages"
                    :total="allProductQA.length"
                    :per-page="qaPerPage"
                    item-name="câu hỏi"
                    @update:current-page="qaPage = $event"
                  />
                </div>
              </div>
            </Card>
          </div>
        </div>
      </div>

      <!-- Related Products -->
      <section>
        <div class="flex items-center justify-between mb-8">
          <h2 class="text-3xl font-bold text-gray-900 dark:text-white">Sản phẩm liên quan</h2>
          <router-link to="/app/products" class="text-blue-600 dark:text-blue-400 hover:text-blue-700 dark:hover:text-blue-300 font-bold flex items-center group">
            Xem tất cả
            <svg class="w-5 h-5 ml-2 group-hover:translate-x-1 transition-transform duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path>
            </svg>
          </router-link>
        </div>
        
        <div class="grid grid-cols-2 md:grid-cols-4 gap-6">
          <Card v-for="relatedProduct in relatedProducts" :key="relatedProduct.id" hover class="group relative cursor-pointer">
            <router-link :to="`/app/products/${relatedProduct.id}`">
              <div v-if="relatedProduct.discount" class="absolute top-4 left-4 z-10">
                <div class="bg-red-500 text-white px-3 py-1.5 rounded-full shadow-lg font-bold text-sm">
                  -{{ relatedProduct.discount }}%
                </div>
              </div>
              
              <div class="aspect-w-1 aspect-h-1 bg-gray-200 dark:bg-gray-700 rounded-lg mb-4 overflow-hidden">
                <div class="w-full h-40 bg-gradient-to-br from-gray-100 to-gray-200 dark:from-gray-700 dark:to-gray-800 flex items-center justify-center group-hover:scale-110 transition-transform duration-300">
                  <svg class="w-12 h-12 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                  </svg>
                </div>
              </div>
              
              <h3 class="text-sm font-semibold text-gray-900 dark:text-white line-clamp-2 mb-2 group-hover:text-blue-600 dark:group-hover:text-blue-400 transition-colors">{{ relatedProduct.name }}</h3>
              <div class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(relatedProduct.price) }}</div>
            </router-link>
          </Card>
        </div>
      </section>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute } from 'vue-router'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import Card from '../components/Card.vue'
import Button from '../components/Button.vue'
import Pagination from '../components/Pagination.vue'
import { useFormatPrice } from '../composables'

const route = useRoute()
const formatPrice = useFormatPrice()

// Pagination
const reviewsPage = ref(1)
const reviewsPerPage = ref(5)
const qaPage = ref(1)
const qaPerPage = ref(5)

// Initialize dark mode
onMounted(() => {
  const savedTheme = localStorage.getItem('theme')
  const htmlElement = document.documentElement
  
  if (savedTheme === 'dark') {
    htmlElement.classList.add('dark')
    htmlElement.style.colorScheme = 'dark'
    htmlElement.style.backgroundColor = '#111827'
  }
})

// Product Data
const product = ref({
  id: 1,
  name: 'MacBook Pro 14" M3 Pro',
  brand: 'Apple',
  price: 42990000,
  originalPrice: 45990000,
  discount: 7,
  rating: 4.8,
  reviewCount: 124,
  soldCount: 89,
  stockCount: 15,
  inStock: true,
  colors: [
    { name: 'Space Gray', hex: '#5e5e5e' },
    { name: 'Silver', hex: '#e0e0e0' },
    { name: 'Space Black', hex: '#1a1a1a' }
  ],
  storage: ['256GB', '512GB', '1TB'],
  ram: ['16GB', '32GB', '64GB'],
  highlights: [
    'Chip Apple M3 Pro mạnh mẽ với 11-core CPU và 14-core GPU',
    'Màn hình Liquid Retina XDR 14.2 inch với ProMotion 120Hz',
    'Thời lượng pin lên đến 18 giờ',
    'Camera FaceTime HD 1080p với chế độ Spotlight',
    'Hệ thống âm thanh 6 loa với Spatial Audio',
    'Touch ID và Magic Keyboard có đèn nền'
  ],
  specs: {
    'Bộ xử lý': {
      'CPU': 'Apple M3 Pro - 11 Core',
      'GPU': '14 Core',
      'Neural Engine': '16 Core',
      'Bộ nhớ đệm': '24MB'
    },
    'Bộ nhớ & Lưu trữ': {
      'RAM': '16GB Unified Memory',
      'Loại RAM': 'LPDDR5',
      'Ổ cứng': '512GB SSD',
      'Tốc độ': 'Up to 7.4GB/s'
    },
    'Màn hình': {
      'Kích thước': '14.2 inch',
      'Độ phân giải': '3024 x 1964 pixels',
      'Công nghệ': 'Liquid Retina XDR',
      'Tần số quét': '120Hz ProMotion',
      'Độ sáng': '1000 nits (SDR), 1600 nits (HDR)',
      'Dải màu': 'P3 Wide Color'
    },
    'Card đồ họa': {
      'GPU': 'Apple M3 Pro 14-Core GPU',
      'Bộ nhớ GPU': 'Shared with System',
      'Hỗ trợ': 'Metal 3, Ray Tracing'
    },
    'Âm thanh': {
      'Loa': '6 loa stereo',
      'Công nghệ': 'Spatial Audio, Dolby Atmos',
      'Microphone': '3-mic array với beamforming'
    },
    'Kết nối': {
      'WiFi': 'WiFi 6E (802.11ax)',
      'Bluetooth': 'Bluetooth 5.3',
      'Cổng': '3x Thunderbolt 4, HDMI, SDXC, MagSafe 3',
      'Jack tai nghe': '3.5mm'
    },
    'Pin & Sạc': {
      'Dung lượng': '70Wh',
      'Thời gian': 'Lên đến 18 giờ',
      'Sạc': '67W USB-C Power Adapter',
      'Sạc nhanh': 'Có'
    },
    'Thiết kế': {
      'Chất liệu': 'Aluminum nguyên khối',
      'Trọng lượng': '1.6 kg',
      'Kích thước': '31.26 x 22.12 x 1.55 cm',
      'Màu sắc': 'Space Gray, Silver, Space Black'
    },
    'Hệ điều hành': {
      'OS': 'macOS Sonoma',
      'Bảo mật': 'Touch ID, Secure Enclave',
      'Webcam': 'FaceTime HD 1080p'
    },
    'Bảo hành': {
      'Thời gian': '12 tháng',
      'Bảo hành': 'Chính hãng Apple Việt Nam',
      'Hỗ trợ': '24/7 Support'
    }
  },
  description: 'MacBook Pro 14 inch với chip M3 Pro mang đến hiệu năng vượt trội cho công việc chuyên nghiệp. Với thiết kế nhỏ gọn, màn hình Liquid Retina XDR tuyệt đẹp và thời lượng pin ấn tượng, đây là chiếc laptop hoàn hảo cho các nhà sáng tạo nội dung, lập trình viên và những người yêu cầu hiệu năng cao.',
  features: [
    'Hiệu năng vượt trội với chip Apple M3 Pro thế hệ mới nhất',
    'Màn hình mini-LED với độ sáng cao, màu sắc chính xác',
    'Bàn phím Magic Keyboard êm ái, Touch ID bảo mật',
    'Hệ thống tản nhiệt thông minh, hoạt động êm ái',
    'Cổng kết nối đa dạng với Thunderbolt 4',
    'Thiết kế cao cấp từ nhôm nguyên khối'
  ]
})

const selectedImage = ref(1)
const selectedColor = ref(product.value.colors[0].name)
const selectedStorage = ref(product.value.storage[1])
const selectedRam = ref(product.value.ram[0])
const quantity = ref(1)
const activeTab = ref('specs')
const showReviewForm = ref(false)
const showQuestionForm = ref(false)
const newReview = ref({ rating: 5, comment: '' })
const newQuestion = ref('')

const tabs = [
  { id: 'specs', name: 'Thông số kỹ thuật' },
  { id: 'description', name: 'Mô tả chi tiết' },
  { id: 'reviews', name: 'Đánh giá' },
  { id: 'qa', name: 'Hỏi & Đáp' }
]

const allReviews = ref([
  {
    id: 1,
    user: 'Nguyễn Văn A',
    rating: 5,
    date: '2024-01-15',
    comment: 'Sản phẩm rất tuyệt vời! Hiệu năng mạnh mẽ, màn hình đẹp, pin trâu. Rất hài lòng với sản phẩm.',
    verified: true,
    helpful: 24,
    images: []
  },
  {
    id: 2,
    user: 'Trần Thị B',
    rating: 4,
    date: '2024-01-10',
    comment: 'Máy rất đẹp, hiệu năng tốt. Chỉ hơi nặng một chút nhưng chấp nhận được. Giá hơi cao nhưng xứng đáng.',
    verified: true,
    helpful: 18,
    images: []
  },
  {
    id: 3,
    user: 'Lê Văn C',
    rating: 5,
    date: '2024-01-05',
    comment: 'Tuyệt vời cho công việc lập trình và design. Màn hình cực đẹp, bàn phím gõ rất êm. Recommend!',
    verified: true,
    helpful: 32,
    images: []
  },
  {
    id: 4,
    user: 'Phạm Thị D',
    rating: 5,
    date: '2024-01-03',
    comment: 'Chất lượng tuyệt vời, giao hàng nhanh. Laptop chạy mượt mà, không lag. Đáng tiền!',
    verified: true,
    helpful: 15,
    images: []
  },
  {
    id: 5,
    user: 'Hoàng Văn E',
    rating: 4,
    date: '2024-01-02',
    comment: 'Máy tốt, nhưng giá hơi cao. Tuy nhiên chất lượng xứng đáng. Hỗ trợ tốt.',
    verified: false,
    helpful: 8,
    images: []
  },
  {
    id: 6,
    user: 'Vũ Thị F',
    rating: 5,
    date: '2024-01-01',
    comment: 'Màn hình đẹp xuất sắc! Âm thanh cũng rất hay. Pin sử dụng cả ngày không lo.',
    verified: true,
    helpful: 21,
    images: []
  }
])

const reviews = computed(() => {
  const start = (reviewsPage.value - 1) * reviewsPerPage.value
  const end = start + reviewsPerPage.value
  return allReviews.value.slice(start, end)
})

const totalReviewsPages = computed(() => {
  return Math.ceil(allReviews.value.length / reviewsPerPage.value)
})

const allProductQA = ref([
  {
    id: 1,
    user: 'Phạm Văn D',
    date: '2024-01-20',
    question: 'Máy này có hỗ trợ nâng cấp RAM sau này không ạ?',
    answer: 'Chào bạn, MacBook Pro với chip M3 Pro có RAM được tích hợp trên chip nên không thể nâng cấp sau này. Bạn nên chọn cấu hình RAM phù hợp ngay từ đầu.'
  },
  {
    id: 2,
    user: 'Hoàng Thị E',
    date: '2024-01-18',
    question: 'Pin thực tế sử dụng được bao lâu ạ?',
    answer: 'Tùy vào mục đích sử dụng, pin có thể kéo dài 12-18 giờ. Với công việc văn phòng, lướt web thì có thể dùng cả ngày không cần sạc.'
  },
  {
    id: 3,
    user: 'Vũ Văn F',
    date: '2024-01-15',
    question: 'Bảo hành như thế nào? Có bảo hành quốc tế không?',
    answer: 'Sản phẩm được bảo hành chính hãng Apple Việt Nam 12 tháng. Có hỗ trợ bảo hành quốc tế tại các trung tâm Apple Store trên toàn cầu.'
  },
  {
    id: 4,
    user: 'Ngô Văn G',
    date: '2024-01-12',
    question: 'Máy có thể chạy game nặng được không?',
    answer: 'MacBook Pro M3 Pro có GPU mạnh mẽ, có thể chạy các game nhẹ và trung bình tốt. Tuy nhiên, nếu bạn chuyên game nặng thì nên xem xét các dòng gaming laptop.'
  },
  {
    id: 5,
    user: 'Đặng Thị H',
    date: '2024-01-10',
    question: 'Màn hình có chống chói không?',
    answer: 'Màn hình Liquid Retina XDR có lớp phủ chống chói tốt, tuy nhiên trong điều kiện nắng gắt ngoài trời vẫn có thể bị ảnh hưởng một phần.'
  },
  {
    id: 6,
    user: 'Bùi Văn I',
    date: '2024-01-08',
    question: 'Có hỗ trợ Windows không?',
    answer: 'MacBook Pro M3 Pro chạy macOS và không hỗ trợ cài Windows do sử dụng chip ARM. Bạn có thể sử dụng Parallels Desktop để chạy Windows ảo hóa.'
  }
])

const productQA = computed(() => {
  const start = (qaPage.value - 1) * qaPerPage.value
  const end = start + qaPerPage.value
  return allProductQA.value.slice(start, end)
})

const totalQAPages = computed(() => {
  return Math.ceil(allProductQA.value.length / qaPerPage.value)
})

const relatedProducts = ref([
  { id: 2, name: 'MacBook Air M2', price: 28990000, discount: null },
  { id: 3, name: 'MacBook Pro 16" M3 Max', price: 65990000, discount: 5 },
  { id: 4, name: 'Dell XPS 15', price: 35990000, discount: null },
  { id: 5, name: 'HP Spectre x360', price: 32990000, discount: 8 }
])

const increaseQuantity = () => {
  if (quantity.value < product.value.stockCount) {
    quantity.value++
  }
}

const decreaseQuantity = () => {
  if (quantity.value > 1) {
    quantity.value--
  }
}

const addToCart = () => {
  console.log('Add to cart:', {
    product: product.value.name,
    color: selectedColor.value,
    storage: selectedStorage.value,
    ram: selectedRam.value,
    quantity: quantity.value
  })
}

const buyNow = () => {
  console.log('Buy now')
}

const submitReview = () => {
  console.log('Submit review:', newReview.value)
  showReviewForm.value = false
}

const submitQuestion = () => {
  console.log('Submit question:', newQuestion.value)
  showQuestionForm.value = false
  newQuestion.value = ''
}

const formatDate = (dateString: string) => {
  return new Date(dateString).toLocaleDateString('vi-VN')
}

const getRatingPercentage = (star: number) => {
  const counts = { 5: 80, 4: 15, 3: 3, 2: 1, 1: 1 }
  return counts[star as keyof typeof counts] || 0
}

const getRatingCount = (star: number) => {
  const counts = { 5: 99, 4: 18, 3: 4, 2: 2, 1: 1 }
  return counts[star as keyof typeof counts] || 0
}
</script>

<style scoped>
@keyframes slide-down {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.animate-slide-down {
  animation: slide-down 0.3s ease-out;
}

@keyframes fade-in {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

.animate-fade-in {
  animation: fade-in 0.3s ease-out;
}
</style>