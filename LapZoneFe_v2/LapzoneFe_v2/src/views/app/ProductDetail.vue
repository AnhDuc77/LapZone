<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8" v-if="!isLoading">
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
              <div class="w-full h-96 bg-gradient-to-br from-gray-100 to-gray-200 dark:from-gray-700 dark:to-gray-800 flex items-center justify-center transition-all duration-300 relative group">
                <img 
                  v-if="currentMainImage" 
                  :src="currentMainImage" 
                  :alt="product.name" 
                  class="w-full h-full object-contain transition-all duration-500 ease-in-out"
                  :style="{ 
                    maxWidth: '100%', 
                    maxHeight: '100%',
                    objectFit: 'contain'
                  }"
                />
                <svg v-else class="w-32 h-32 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                </svg>
              </div>
            </div>
            
            <!-- Thumbnail Gallery -->
            <div v-if="allImages.length > 1" class="grid grid-cols-5 gap-3">
              <button v-for="(image, index) in allImages" :key="index" 
                @click="selectedImageIndex = index"
                :class="[
                  'aspect-w-1 aspect-h-1 bg-gray-100 dark:bg-gray-800 rounded-lg cursor-pointer border-2 transition-all duration-300 hover:shadow-lg hover:scale-105',
                  selectedImageIndex === index 
                    ? 'border-blue-600 dark:border-blue-500 ring-2 ring-blue-200 dark:ring-blue-800 shadow-lg scale-105' 
                    : 'border-gray-200 dark:border-gray-700 hover:border-blue-400 dark:hover:border-blue-600'
                ]"
              >
                <img 
                  :src="image" 
                  :alt="`${product.name} ${index + 1}`" 
                  class="w-full h-full object-cover rounded-lg"
                />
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
              <span v-if="selectedVariant?.stockQuantity && selectedVariant.stockQuantity > 0" class="px-3 py-1 bg-green-100 dark:bg-green-900/30 text-green-700 dark:text-green-400 text-xs font-bold rounded-full">Còn hàng</span>
              <span v-else-if="product.stockQuantity && product.stockQuantity > 0" class="px-3 py-1 bg-green-100 dark:bg-green-900/30 text-green-700 dark:text-green-400 text-xs font-bold rounded-full">Còn hàng</span>
              <span v-else class="px-3 py-1 bg-red-100 dark:bg-red-900/30 text-red-700 dark:text-red-400 text-xs font-bold rounded-full">Hết hàng</span>
            </div>
            <h1 class="text-3xl md:text-4xl font-bold text-gray-900 dark:text-white mb-4">{{ product.name }}</h1>
            
            <!-- Rating & Reviews -->
            <div class="flex items-center space-x-4">
              <div class="flex items-center">
                <svg v-for="i in 5" :key="i" class="w-5 h-5" :class="i <= Math.round(product.rating || 0) ? 'text-yellow-400' : 'text-gray-300 dark:text-gray-600'" fill="currentColor" viewBox="0 0 20 20">
                  <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                </svg>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ product.rating || 0 }}</span>
              </div>
              <span class="text-sm text-gray-400 dark:text-gray-500">•</span>
              <a href="#reviews" class="text-sm text-blue-600 dark:text-blue-400 hover:underline font-medium">{{ product.reviewCount || 0 }} đánh giá</a>
              <span class="text-sm text-gray-400 dark:text-gray-500">•</span>
              <span class="text-sm text-gray-600 dark:text-gray-400">{{ product.soldCount || 0 }} đã bán</span>
            </div>
          </div>

          <!-- Price -->
          <Card class="bg-gradient-to-br from-blue-50 to-purple-50 dark:from-blue-900/30 dark:to-purple-900/30 border-blue-200 dark:border-blue-800">
            <div class="flex items-center justify-between">
              <div>
                <div class="text-4xl font-bold text-gray-900 dark:text-white">{{ formatPrice(currentPrice) }}</div>
                <div v-if="product.originalPrice && product.originalPrice > currentPrice" class="flex items-center space-x-3 mt-2">
                  <span class="text-lg text-gray-500 dark:text-gray-400 line-through">{{ formatPrice(product.originalPrice) }}</span>
                  <span class="text-sm text-green-600 dark:text-green-400 font-semibold">Tiết kiệm {{ formatPrice(product.originalPrice - currentPrice) }}</span>
                </div>
              </div>
              <div v-if="product.discount" class="bg-red-500 text-white px-6 py-3 rounded-full shadow-lg font-bold text-xl animate-pulse">
                -{{ product.discount }}%
              </div>
            </div>
          </Card>

          <!-- Variants -->
          <div v-if="product.variants && product.variants.length > 0" class="space-y-4">
            <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">Chọn cấu hình</h3>
            <div class="grid grid-cols-1 gap-3">
              <button 
                v-for="variant in product.variants" 
                :key="variant.id"
                @click="selectVariant(variant)"
                :disabled="variant.stockQuantity === 0"
                :class="[
                  'px-4 py-4 text-left rounded-xl border-2 transition-all duration-300 hover:shadow-lg',
                  selectedVariant?.id === variant.id
                    ? 'border-blue-600 dark:border-blue-500 bg-blue-50 dark:bg-blue-900/30 shadow-xl ring-2 ring-blue-200 dark:ring-blue-800'
                    : 'border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 hover:border-blue-400 dark:hover:border-blue-500',
                  variant.stockQuantity === 0 
                    ? 'opacity-50 cursor-not-allowed' 
                    : 'cursor-pointer hover:scale-[1.02]'
                ]"
              >
                <div class="flex items-center justify-between">
                  <div class="flex-1">
                    <div class="flex items-center space-x-2 mb-1">
                      <span class="font-bold text-gray-900 dark:text-white text-base">
                        {{ getVariantDisplayName(variant) }}
                      </span>
                      <span v-if="variant.stockQuantity === 0" class="px-2 py-0.5 bg-red-100 dark:bg-red-900/30 text-red-700 dark:text-red-400 text-xs font-bold rounded-full">
                        Hết hàng
                      </span>
                      <span v-else-if="variant.stockQuantity > 0 && variant.stockQuantity <= 5" class="px-2 py-0.5 bg-orange-100 dark:bg-orange-900/30 text-orange-700 dark:text-orange-400 text-xs font-bold rounded-full">
                        Sắp hết
                      </span>
                    </div>
                    <div class="flex items-center space-x-4 text-sm text-gray-600 dark:text-gray-400">
                      <span v-if="variant.color" class="flex items-center">
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 21a4 4 0 01-4-4V5a2 2 0 012-2h4a2 2 0 012 2v12a4 4 0 01-4 4zm0 0h12a2 2 0 002-2v-4a2 2 0 00-2-2h-2.343M11 7.343l1.657-1.657a2 2 0 012.828 0l2.829 2.829a2 2 0 010 2.828l-8.486 8.485M7 17h.01"></path>
                        </svg>
                        {{ variant.color }}
                      </span>
                      <span v-if="variant.ram" class="flex items-center">
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 3v2m6-2v2M9 19v2m6-2v2M5 9H3m2 6H3m18-6h-2m2 6h-2M7 19h10a2 2 0 002-2V7a2 2 0 00-2-2H7a2 2 0 00-2 2v10a2 2 0 002 2zM9 9h6v6H9V9z"></path>
                        </svg>
                        {{ variant.ram }}
                      </span>
                      <span v-if="variant.storage" class="flex items-center">
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 7v10c0 2.21 3.582 4 8 4s8-1.79 8-4V7M4 7c0 2.21 3.582 4 8 4s8-1.79 8-4M4 7c0-2.21 3.582-4 8-4s8 1.79 8 4m0 5c0 2.21-3.582 4-8 4s-8-1.79-8-4"></path>
                        </svg>
                        {{ variant.storage }}
                      </span>
                    </div>
                  </div>
                  <div class="text-right ml-4">
                    <div class="text-lg font-bold text-gray-900 dark:text-white">
                      {{ formatPrice(Number(variant.price)) }}
                    </div>
                    <div v-if="variant.stockQuantity > 0" class="text-xs text-gray-500 dark:text-gray-400 mt-1">
                      Còn {{ variant.stockQuantity }} sản phẩm
                    </div>
                  </div>
                </div>
              </button>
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
                  :disabled="quantity >= maxQuantity"
                  class="p-4 text-gray-600 dark:text-gray-400 hover:text-white hover:bg-blue-600 dark:hover:bg-blue-600 transition-all duration-300 disabled:opacity-50"
                >
                  <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M12 6v6m0 0v6m0-6h6m-6 0H6"></path>
                  </svg>
                </button>
              </div>
              <span class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ maxQuantity }} sản phẩm có sẵn</span>
            </div>
          </div>

          <!-- Action Buttons -->
          <div class="flex flex-col sm:flex-row space-y-3 sm:space-y-0 sm:space-x-4">
            <Button @click="handleAddToCart" size="xl" class="flex-1 shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300" :disabled="isAddingToCart || maxQuantity === 0">
              <svg v-if="!isAddingToCart" class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13h10m-10 0a2 2 0 100 4 2 2 0 000-4zm10 0a2 2 0 100 4 2 2 0 000-4z"></path>
              </svg>
              <svg v-else class="animate-spin -ml-1 mr-3 h-6 w-6 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
              {{ isAddingToCart ? 'Đang thêm...' : 'Thêm vào giỏ hàng' }}
            </Button>
            <Button @click="handleBuyNow" variant="success" size="xl" class="flex-1 shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300" :disabled="isAddingToCart || maxQuantity === 0">
              <svg class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
              </svg>
              Mua ngay
            </Button>
          </div>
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
                <div v-if="specsByCategory && Object.keys(specsByCategory).length > 0" class="grid grid-cols-1 md:grid-cols-2 gap-8">
                  <div v-for="(specs, category) in specsByCategory" :key="category" class="space-y-4">
                    <h3 class="text-lg font-bold text-gray-900 dark:text-white bg-gradient-to-r from-blue-600 to-purple-600 bg-clip-text text-transparent border-b-2 border-blue-200 dark:border-blue-800 pb-2">{{ category }}</h3>
                    <div v-for="spec in specs" :key="spec.name" class="flex justify-between py-3 border-b border-gray-100 dark:border-gray-800 hover:bg-gray-50 dark:hover:bg-gray-800/50 px-2 rounded transition-colors">
                      <span class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ spec.name }}</span>
                      <span class="text-sm font-bold text-gray-900 dark:text-white text-right">{{ spec.value }}</span>
                    </div>
                  </div>
                </div>
                <div v-else class="text-center py-8 text-gray-500 dark:text-gray-400">
                  Chưa có thông số kỹ thuật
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
                <p class="text-gray-700 dark:text-gray-300 leading-relaxed text-lg mb-6">{{ product.description || 'Chưa có mô tả' }}</p>
              </div>
            </Card>
          </div>

          <!-- Reviews -->
          <div v-if="activeTab === 'reviews'" id="reviews">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <div class="flex items-center justify-between">
                  <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Đánh giá sản phẩm</h2>
                  <Button v-if="isAuthenticated" @click="showReviewForm = !showReviewForm" variant="outline">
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
                    <div class="text-6xl font-bold text-gray-900 dark:text-white mb-2">{{ product.rating || 0 }}</div>
                    <div class="flex items-center justify-center mb-2">
                      <svg v-for="i in 5" :key="i" class="w-6 h-6 text-yellow-400" fill="currentColor" viewBox="0 0 20 20">
                        <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                      </svg>
                    </div>
                    <p class="text-sm text-gray-600 dark:text-gray-400 font-medium">{{ product.reviewCount || 0 }} đánh giá</p>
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
                <div v-if="showReviewForm && isAuthenticated" class="mb-8 pb-8 border-b border-gray-200 dark:border-gray-800 animate-slide-down">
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
                      <Button @click="submitReview" :disabled="isSubmittingReview">
                        {{ isSubmittingReview ? 'Đang gửi...' : 'Gửi đánh giá' }}
                      </Button>
                      <Button @click="showReviewForm = false" variant="outline">Hủy</Button>
                    </div>
                  </div>
                </div>

                <!-- Reviews List -->
                <div v-if="reviews.length > 0" class="space-y-6 mb-8">
                  <div v-for="review in reviews" :key="review.id" class="pb-6 border-b border-gray-200 dark:border-gray-800 last:border-0 hover:bg-gray-50 dark:hover:bg-gray-800/50 p-4 rounded-xl transition-all duration-300">
                    <div class="flex items-start space-x-4">
                      <div class="w-14 h-14 bg-gradient-to-br from-blue-500 to-purple-500 rounded-full flex items-center justify-center flex-shrink-0 shadow-lg">
                        <span class="text-white font-bold text-lg">{{ (review.userName || review.user?.name || 'U').charAt(0).toUpperCase() }}</span>
                      </div>
                      <div class="flex-1">
                        <div class="flex items-center justify-between mb-2">
                          <div>
                            <h4 class="font-bold text-gray-900 dark:text-white">{{ review.userName || review.user?.name || 'Người dùng' }}</h4>
                            <div class="flex items-center space-x-3 mt-1">
                              <div class="flex items-center">
                                <svg v-for="i in 5" :key="i" :class="i <= review.rating ? 'text-yellow-400' : 'text-gray-300 dark:text-gray-600'" class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
                                  <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                                </svg>
                              </div>
                              <span class="text-sm text-gray-500 dark:text-gray-400">{{ formatDate(review.createdAt) }}</span>
                            </div>
                          </div>
                          <div v-if="review.verified || review.verifiedPurchase" class="flex items-center space-x-1 text-green-600 dark:text-green-400 text-xs font-bold bg-green-50 dark:bg-green-900/30 px-3 py-1 rounded-full">
                            <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
                              <path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path>
                            </svg>
                            <span>Đã mua hàng</span>
                          </div>
                        </div>
                        <p class="text-gray-700 dark:text-gray-300 mt-3 leading-relaxed">{{ review.comment }}</p>
                        
                        <!-- Helpful -->
                        <div class="flex items-center space-x-4 mt-4">
                          <button @click="markReviewHelpful(review.id)" class="flex items-center space-x-2 text-sm text-gray-600 dark:text-gray-400 hover:text-blue-600 dark:hover:text-blue-400 transition-colors font-medium">
                            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10h4.764a2 2 0 011.789 2.894l-3.5 7A2 2 0 0115.263 21h-4.017c-.163 0-.326-.02-.485-.06L7 20m7-10V5a2 2 0 00-2-2h-.095c-.5 0-.905.405-.905.905 0 .714-.211 1.412-.608 2.006L7 11v9m7-10h-2M7 20H5a2 2 0 01-2-2v-6a2 2 0 012-2h2.5"></path>
                            </svg>
                            <span>Hữu ích ({{ review.helpful || 0 }})</span>
                          </button>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                <div v-else class="text-center py-12 text-gray-500 dark:text-gray-400">
                  Chưa có đánh giá nào
                </div>
                
                <!-- Pagination for Reviews -->
                <div v-if="totalReviewsPages > 1" class="mt-8">
                  <Pagination
                    :current-page="reviewsPage"
                    :total-pages="totalReviewsPages"
                    :total="totalReviews"
                    :per-page="reviewsPerPage"
                    item-name="đánh giá"
                    @update:current-page="reviewsPage = $event"
                  />
                </div>
              </div>
            </Card>
          </div>

          <!-- Q&A -->
          <div v-if="activeTab === 'qa'" id="questions">
            <Card>
              <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800 bg-gradient-to-r from-blue-50 to-purple-50 dark:from-blue-900/20 dark:to-purple-900/20">
                <div class="flex items-center justify-between">
                  <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Câu hỏi về sản phẩm</h2>
                  <Button v-if="isAuthenticated" @click="showQuestionForm = !showQuestionForm" variant="outline">
                    <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8.228 9c.549-1.165 2.03-2 3.772-2 2.21 0 4 1.343 4 3 0 1.4-1.278 2.575-3.006 2.907-.542.104-.994.54-.994 1.093m0 3h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
                    </svg>
                    Đặt câu hỏi
                  </Button>
                </div>
              </div>
              
              <div class="p-6">
                <!-- Question Form -->
                <div v-if="showQuestionForm && isAuthenticated" class="mb-8 pb-8 border-b border-gray-200 dark:border-gray-800 animate-slide-down">
                  <h3 class="text-lg font-bold text-gray-900 dark:text-white mb-4">Đặt câu hỏi của bạn</h3>
                  <div class="space-y-4">
                    <textarea 
                      v-model="newQuestion"
                      rows="3"
                      class="w-full px-4 py-3 border-2 border-gray-300 dark:border-gray-600 rounded-xl bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500 focus:border-blue-500 transition-all duration-300"
                      placeholder="Nhập câu hỏi của bạn về sản phẩm..."
                    ></textarea>
                    <div class="flex space-x-3">
                      <Button @click="submitQuestion" :disabled="isSubmittingQuestion">
                        {{ isSubmittingQuestion ? 'Đang gửi...' : 'Gửi câu hỏi' }}
                      </Button>
                      <Button @click="showQuestionForm = false" variant="outline">Hủy</Button>
                    </div>
                  </div>
                </div>

                <!-- Questions List -->
                <div v-if="questions.length > 0" class="space-y-6 mb-8">
                  <div v-for="qa in questions" :key="qa.id" class="pb-6 border-b border-gray-200 dark:border-gray-800 last:border-0 hover:bg-gray-50 dark:hover:bg-gray-800/50 p-4 rounded-xl transition-all duration-300">
                    <div class="flex items-start space-x-4">
                      <div class="w-12 h-12 rounded-full flex items-center justify-center flex-shrink-0 shadow-md overflow-hidden">
                        <img 
                          v-if="qa.userAvatarUrl || qa.user?.avatarUrl" 
                          :src="qa.userAvatarUrl || qa.user?.avatarUrl" 
                          :alt="qa.userName || qa.user?.name || 'User'"
                          class="w-full h-full object-cover"
                        />
                        <div v-else class="w-full h-full bg-gradient-to-br from-blue-500 to-purple-500 flex items-center justify-center">
                          <span class="text-white font-bold text-sm">{{ (qa.userName || qa.user?.name || 'U').charAt(0).toUpperCase() }}</span>
                        </div>
                      </div>
                      <div class="flex-1">
                        <div class="flex items-center justify-between mb-2">
                          <h4 class="font-bold text-gray-900 dark:text-white">{{ qa.userName || qa.user?.name || 'Người dùng' }}</h4>
                          <span class="text-sm text-gray-500 dark:text-gray-400">{{ formatDate(qa.createdAt) }}</span>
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
                        
                        <!-- Reply Form (for Admin/Employee) -->
                        <div v-else-if="isAdminOrEmployee && !qa.answer" class="mt-4">
                          <button 
                            @click="showReplyForm[qa.id] = !showReplyForm[qa.id]"
                            class="text-sm text-blue-600 dark:text-blue-400 hover:text-blue-700 dark:hover:text-blue-300 font-medium flex items-center space-x-1"
                          >
                            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 10h10a8 8 0 018 8v2M3 10l6 6m-6-6l6-6"></path>
                            </svg>
                            <span>Trả lời câu hỏi</span>
                          </button>
                          
                          <div v-if="showReplyForm[qa.id]" class="mt-3 p-4 bg-gray-50 dark:bg-gray-800 rounded-xl border border-gray-200 dark:border-gray-700">
                            <textarea 
                              v-model="replyAnswers[qa.id]"
                              rows="3"
                              class="w-full px-4 py-3 border-2 border-gray-300 dark:border-gray-600 rounded-xl bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500 focus:border-blue-500 transition-all duration-300"
                              placeholder="Nhập câu trả lời..."
                            ></textarea>
                            <div class="flex space-x-3 mt-3">
                              <Button @click="submitAnswer(qa.id)" :disabled="isSubmittingAnswer" size="sm">
                                {{ isSubmittingAnswer ? 'Đang gửi...' : 'Gửi trả lời' }}
                              </Button>
                              <Button @click="showReplyForm[qa.id] = false; replyAnswers[qa.id] = ''" variant="outline" size="sm">Hủy</Button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                <div v-else class="text-center py-12 text-gray-500 dark:text-gray-400">
                  Chưa có câu hỏi nào
                </div>
                
                <!-- Pagination for Q&A -->
                <div v-if="totalQAPages > 1" class="mt-8">
                  <Pagination
                    :current-page="qaPage"
                    :total-pages="totalQAPages"
                    :total="totalQuestions"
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
                  <img v-if="relatedProduct.images && relatedProduct.images.length > 0" :src="relatedProduct.images[0]" :alt="relatedProduct.name" class="w-full h-full object-cover" />
                  <svg v-else class="w-12 h-12 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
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

    <!-- Loading State -->
    <div v-if="isLoading" class="min-h-screen flex items-center justify-center">
      <div class="text-center">
        <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải sản phẩm...</p>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import Pagination from '@/components/app/Pagination.vue'
import { useFormatPrice, useCart, useTheme, useToast, useConfirm } from '@/composables'
import { productService, reviewService, questionService, authService } from '@/services'
import type { Product, ProductVariant, ProductSpec } from '@/types'

const route = useRoute()
const router = useRouter()
const formatPrice = useFormatPrice()
const { initTheme } = useTheme()
const { addToCart, loadCart } = useCart()
const toast = useToast()
const { confirm } = useConfirm()

// Loading states
const isLoading = ref(true)
const isAddingToCart = ref(false)
const isSubmittingReview = ref(false)
const isSubmittingQuestion = ref(false)

// Product data
const product = ref<Product | null>(null)
const selectedImageIndex = ref(0)
const selectedVariant = ref<ProductVariant | null>(null)
const selectedColor = ref<string | null>(null)
const selectedRam = ref<string | null>(null)
const selectedStorage = ref<string | null>(null)
const quantity = ref(1)
const activeTab = ref('specs')
const showReviewForm = ref(false)
const showQuestionForm = ref(false)
const newReview = ref({ rating: 5, comment: '' })
const newQuestion = ref('')
const showReplyForm = ref<Record<number, boolean>>({})
const replyAnswers = ref<Record<number, string>>({})
const isSubmittingAnswer = ref(false)

// Reviews and Questions
const reviews = ref<any[]>([])
const questions = ref<any[]>([])
const reviewsPage = ref(1)
const reviewsPerPage = ref(5)
const qaPage = ref(1)
const qaPerPage = ref(5)
const totalReviews = ref(0)
const totalQuestions = ref(0)

// Related products
const relatedProducts = ref<Product[]>([])

const tabs = [
  { id: 'specs', name: 'Thông số kỹ thuật' },
  { id: 'description', name: 'Mô tả chi tiết' },
  { id: 'reviews', name: 'Đánh giá' },
  { id: 'qa', name: 'Hỏi & Đáp' }
]

// Computed properties
const isAuthenticated = computed(() => authService.isAuthenticated())

const isAdminOrEmployee = computed(() => {
  if (!isAuthenticated.value) return false
  const user = authService.getCurrentUser()
  return user?.role === 'ADMIN' || user?.role === 'EMPLOYEE'
})

const currentPrice = computed(() => {
  return selectedVariant.value?.price ? Number(selectedVariant.value.price) : (product.value?.price || 0)
})

const maxQuantity = computed(() => {
  return selectedVariant.value?.stockQuantity || product.value?.stockQuantity || 0
})


const specsByCategory = computed(() => {
  if (!product.value?.specifications) return {}
  const grouped: Record<string, ProductSpec[]> = {}
  product.value.specifications.forEach(spec => {
    const category = spec.category || 'Khác'
    if (!grouped[category]) {
      grouped[category] = []
    }
    grouped[category].push(spec)
  })
  return grouped
})

const totalReviewsPages = computed(() => {
  return Math.ceil(totalReviews.value / reviewsPerPage.value)
})

const totalQAPages = computed(() => {
  return Math.ceil(totalQuestions.value / qaPerPage.value)
})

// All images (variant + product images)
const allImages = computed(() => {
  const images: string[] = []
  if (selectedVariant.value?.imageUrl) {
    images.push(selectedVariant.value.imageUrl)
  }
  if (product.value?.images) {
    product.value.images.forEach(img => {
      if (!images.includes(img)) {
        images.push(img)
      }
    })
  }
  return images.length > 0 ? images : []
})

// Current main image
const currentMainImage = computed(() => {
  if (allImages.value.length === 0) return null
  return allImages.value[selectedImageIndex.value] || allImages.value[0]
})

// Methods
const loadProduct = async () => {
  const productId = Number(route.params.id)
  if (!productId) {
    router.push('/app/products')
    return
  }

  isLoading.value = true
  try {
    product.value = await productService.getProductById(productId)
    
    // Select first available variant (with stock > 0) if available
    if (product.value.variants && product.value.variants.length > 0) {
      const availableVariant = product.value.variants.find(v => v.stockQuantity > 0) || product.value.variants[0]
      selectedVariant.value = availableVariant
      selectedColor.value = availableVariant.color || null
      selectedRam.value = availableVariant.ram || null
      selectedStorage.value = availableVariant.storage || null
    }
    
    // Load reviews and questions
    await Promise.all([
      loadReviews(),
      loadQuestions(),
      loadRelatedProducts()
    ])
    
    // Check for hash in URL and scroll to section
    await nextTick()
    const hash = window.location.hash
    if (hash) {
      setTimeout(() => {
        const element = document.querySelector(hash)
        if (element) {
          element.scrollIntoView({ behavior: 'smooth', block: 'start' })
          // Set active tab based on hash
          if (hash === '#reviews') {
            activeTab.value = 'reviews'
          } else if (hash === '#questions') {
            activeTab.value = 'qa'
          }
        }
      }, 500) // Wait for content to load
    }
  } catch (error: any) {
    console.error('Error loading product:', error)
    toast.error('Không thể tải sản phẩm. Vui lòng thử lại.')
    router.push('/app/products')
  } finally {
    isLoading.value = false
  }
}

const loadReviews = async () => {
  const productId = Number(route.params.id)
  try {
    const response = await reviewService.getProductReviews(productId, reviewsPage.value - 1, reviewsPerPage.value)
    reviews.value = response.content || []
    totalReviews.value = response.totalElements || 0
  } catch (error) {
    console.error('Error loading reviews:', error)
    reviews.value = []
  }
}

const loadQuestions = async () => {
  const productId = Number(route.params.id)
  try {
    const response = await questionService.getProductQuestions(productId, qaPage.value - 1, qaPerPage.value)
    questions.value = response.content || []
    totalQuestions.value = response.totalElements || 0
  } catch (error) {
    console.error('Error loading questions:', error)
    questions.value = []
  }
}

const loadRelatedProducts = async () => {
  try {
    const response = await productService.getProducts(0, 4)
    relatedProducts.value = response.content?.filter(p => p.id !== product.value?.id).slice(0, 4) || []
  } catch (error) {
    console.error('Error loading related products:', error)
    relatedProducts.value = []
  }
}

const selectVariant = (variant: ProductVariant) => {
  if (variant.stockQuantity === 0) return
  selectedVariant.value = variant
  selectedColor.value = variant.color || null
  selectedRam.value = variant.ram || null
  selectedStorage.value = variant.storage || null
  selectedImageIndex.value = 0 // Reset to first image when variant changes
}

const getVariantDisplayName = (variant: ProductVariant): string => {
  // Use variantName if available, otherwise construct from attributes
  if (variant.variantName) {
    return variant.variantName
  }
  
  const parts: string[] = []
  if (variant.color) parts.push(variant.color)
  if (variant.ram) parts.push(variant.ram)
  if (variant.storage) parts.push(variant.storage)
  
  return parts.length > 0 ? parts.join(' - ') : 'Cấu hình mặc định'
}

const increaseQuantity = () => {
  if (quantity.value < maxQuantity.value) {
    quantity.value++
  }
}

const decreaseQuantity = () => {
  if (quantity.value > 1) {
    quantity.value--
  }
}

const handleAddToCart = async () => {
  if (!isAuthenticated.value) {
    const confirmed = await confirm({
      title: 'Yêu cầu đăng nhập',
      message: 'Bạn cần đăng nhập để thêm sản phẩm vào giỏ hàng. Bạn có muốn chuyển đến trang đăng nhập không?',
      type: 'info',
      confirmText: 'Đăng nhập',
      cancelText: 'Hủy'
    })
    if (confirmed) {
      router.push('/app/login?redirect=' + encodeURIComponent(route.fullPath))
    }
    return
  }

  if (!product.value) return

  isAddingToCart.value = true
  try {
    const variantId = selectedVariant.value?.id || null
    await addToCart(product.value.id, variantId || undefined, quantity.value)
    await loadCart() // Reload cart to update count in header
    toast.success('Đã thêm sản phẩm vào giỏ hàng!')
  } catch (error: any) {
    toast.error(error.message || 'Không thể thêm sản phẩm vào giỏ hàng')
  } finally {
    isAddingToCart.value = false
  }
}

const handleBuyNow = async () => {
  if (!isAuthenticated.value) {
    const confirmed = await confirm({
      title: 'Yêu cầu đăng nhập',
      message: 'Bạn cần đăng nhập để mua hàng. Bạn có muốn chuyển đến trang đăng nhập không?',
      type: 'info',
      confirmText: 'Đăng nhập',
      cancelText: 'Hủy'
    })
    if (confirmed) {
      router.push('/app/login?redirect=' + encodeURIComponent(route.fullPath))
    }
    return
  }

  await handleAddToCart()
  router.push('/app/cart')
}

const submitReview = async () => {
  if (!isAuthenticated.value) {
    const confirmed = await confirm({
      title: 'Yêu cầu đăng nhập',
      message: 'Bạn cần đăng nhập để viết đánh giá. Bạn có muốn chuyển đến trang đăng nhập không?',
      type: 'info',
      confirmText: 'Đăng nhập',
      cancelText: 'Hủy'
    })
    if (confirmed) {
      router.push('/app/login?redirect=' + encodeURIComponent(route.fullPath))
    }
    return
  }

  if (!newReview.value.comment.trim()) {
    toast.error('Vui lòng nhập nhận xét')
    return
  }

  isSubmittingReview.value = true
  try {
    const productId = Number(route.params.id)
    await reviewService.createReview(productId, newReview.value.rating, newReview.value.comment)
    toast.success('Đánh giá đã được gửi thành công!')
    showReviewForm.value = false
    newReview.value = { rating: 5, comment: '' }
    await loadReviews()
    await loadProduct() // Reload to update rating
  } catch (error: any) {
    toast.error(error.message || 'Không thể gửi đánh giá')
  } finally {
    isSubmittingReview.value = false
  }
}

const submitQuestion = async () => {
  if (!isAuthenticated.value) {
    const confirmed = await confirm({
      title: 'Yêu cầu đăng nhập',
      message: 'Bạn cần đăng nhập để đặt câu hỏi. Bạn có muốn chuyển đến trang đăng nhập không?',
      type: 'info',
      confirmText: 'Đăng nhập',
      cancelText: 'Hủy'
    })
    if (confirmed) {
      router.push('/app/login?redirect=' + encodeURIComponent(route.fullPath))
    }
    return
  }

  if (!newQuestion.value.trim()) {
    toast.error('Vui lòng nhập câu hỏi')
    return
  }

  isSubmittingQuestion.value = true
  try {
    const productId = Number(route.params.id)
    await questionService.createQuestion(productId, newQuestion.value)
    toast.success('Câu hỏi đã được gửi thành công!')
    showQuestionForm.value = false
    newQuestion.value = ''
    await loadQuestions()
  } catch (error: any) {
    toast.error(error.message || 'Không thể gửi câu hỏi')
  } finally {
    isSubmittingQuestion.value = false
  }
}

const markReviewHelpful = async (reviewId: number) => {
  try {
    await reviewService.markHelpful(reviewId)
    await loadReviews()
  } catch (error) {
    console.error('Error marking review helpful:', error)
  }
}

const formatDate = (dateString: string) => {
  if (!dateString) return ''
  return new Date(dateString).toLocaleDateString('vi-VN')
}

const getRatingPercentage = (star: number) => {
  if (reviews.value.length === 0) return 0
  const count = reviews.value.filter(r => r.rating === star).length
  return Math.round((count / reviews.value.length) * 100)
}

const getRatingCount = (star: number) => {
  return reviews.value.filter(r => r.rating === star).length
}

const submitAnswer = async (questionId: number) => {
  if (!replyAnswers.value[questionId]?.trim()) {
    toast.error('Vui lòng nhập câu trả lời')
    return
  }

  isSubmittingAnswer.value = true
  try {
    await questionService.answerQuestion(questionId, replyAnswers.value[questionId])
    toast.success('Đã trả lời câu hỏi thành công!')
    showReplyForm.value[questionId] = false
    replyAnswers.value[questionId] = ''
    await loadQuestions() // Reload questions to show the answer
  } catch (error: any) {
    toast.error(error.message || 'Không thể gửi câu trả lời')
  } finally {
    isSubmittingAnswer.value = false
  }
}

// Watch for pagination changes
watch(reviewsPage, () => {
  loadReviews()
})

watch(qaPage, () => {
  loadQuestions()
})

// Initialize
onMounted(() => {
  initTheme()
  loadProduct()
})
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

