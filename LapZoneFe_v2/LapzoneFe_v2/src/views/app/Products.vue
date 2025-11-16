<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <!-- Hero Section -->
    <section class="bg-gradient-to-r from-blue-600 to-purple-600 text-white py-16">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="text-center">
          <h1 class="text-4xl md:text-5xl font-bold mb-4">Sản phẩm</h1>
          <p class="text-xl text-blue-100">Khám phá bộ sưu tập laptop đa dạng từ các thương hiệu hàng đầu</p>
        </div>
      </div>
    </section>
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <div class="grid grid-cols-1 lg:grid-cols-4 gap-8">
        <!-- Filters Sidebar -->
        <div class="lg:col-span-1">
          <Card class="sticky top-8">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Bộ lọc</h3>
            </div>
            <div class="p-6 space-y-6">
              <!-- Brand Filter -->
              <div>
                <h4 class="text-sm font-medium text-gray-900 dark:text-white mb-3">Thương hiệu</h4>
                <div class="space-y-2">
                  <label v-for="brand in brands" :key="brand.id" class="flex items-center p-2 rounded-lg hover:bg-gray-50 dark:hover:bg-gray-800 transition-colors">
                    <input 
                      type="checkbox" 
                      :value="brand.id"
                      v-model="selectedBrands"
                      class="rounded border-gray-300 text-blue-600 focus:ring-blue-500 dark:border-gray-600 dark:bg-gray-700"
                    >
                    <span class="ml-3 text-sm text-gray-700 dark:text-gray-300">{{ brand.name }}</span>
                  </label>
                </div>
              </div>

              <!-- Price Range -->
              <div>
                <h4 class="text-sm font-medium text-gray-900 dark:text-white mb-3">Khoảng giá</h4>
                <div class="space-y-2">
                  <label v-for="range in priceRanges" :key="range.label" class="flex items-center p-2 rounded-lg hover:bg-gray-50 dark:hover:bg-gray-800 transition-colors">
                    <input 
                      type="radio" 
                      :value="range.value"
                      v-model="selectedPriceRange"
                      class="text-blue-600 focus:ring-blue-500"
                    >
                    <span class="ml-3 text-sm text-gray-700 dark:text-gray-300">{{ range.label }}</span>
                  </label>
                </div>
              </div>

              <!-- Clear Filters -->
              <Button @click="clearFilters" variant="outline" fullWidth class="mt-6">
                <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                </svg>
                Xóa bộ lọc
              </Button>
            </div>
          </Card>
        </div>

        <!-- Products Grid -->
        <div class="lg:col-span-3">
          <!-- Sort and View Options -->
          <div class="flex flex-col sm:flex-row justify-between items-start sm:items-center mb-8 gap-4">
            <div class="flex items-center space-x-4">
              <span class="text-sm text-gray-600 dark:text-gray-400">
                Hiển thị {{ sortedProducts.length }} / {{ totalElements || filteredProducts.length }} sản phẩm
              </span>
            </div>
            
            <div class="flex items-center space-x-4">
              <select 
                v-model="sortBy"
                class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white text-sm focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
              >
                <option value="name">Sắp xếp theo tên</option>
                <option value="price-low">Giá thấp đến cao</option>
                <option value="price-high">Giá cao đến thấp</option>
                <option value="newest">Mới nhất</option>
              </select>
              
              <div class="flex border border-gray-300 dark:border-gray-600 rounded-lg overflow-hidden">
                <button 
                  @click="viewMode = 'grid'"
                  :class="[
                    'p-3 text-sm transition-colors',
                    viewMode === 'grid' 
                      ? 'bg-blue-600 text-white' 
                      : 'bg-white dark:bg-gray-800 text-gray-600 dark:text-gray-400 hover:bg-gray-50 dark:hover:bg-gray-700'
                  ]"
                >
                  <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2V6zM14 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V6zM4 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2v-2zM14 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z"></path>
                  </svg>
                </button>
                <button 
                  @click="viewMode = 'list'"
                  :class="[
                    'p-3 text-sm transition-colors',
                    viewMode === 'list' 
                      ? 'bg-blue-600 text-white' 
                      : 'bg-white dark:bg-gray-800 text-gray-600 dark:text-gray-400 hover:bg-gray-50 dark:hover:bg-gray-700'
                  ]"
                >
                  <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 10h16M4 14h16M4 18h16"></path>
                  </svg>
                </button>
              </div>
            </div>
          </div>

          <!-- Loading State -->
          <div v-if="isLoading" class="text-center py-20">
            <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
            <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải sản phẩm...</p>
          </div>

          <!-- Products Grid -->
          <div v-else-if="viewMode === 'grid'" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-8">
            <Card v-for="product in sortedProducts" :key="product.id" hover class="group overflow-hidden relative cursor-pointer">
              <!-- Discount Badge -->
              <div v-if="product.discount" class="absolute top-4 left-4 z-10">
                <div class="bg-red-500 text-white px-4 py-2 rounded-full shadow-lg font-bold text-base">
                  -{{ product.discount }}%
                </div>
              </div>
              
              <router-link :to="`/app/products/${product.id}`">
                <div class="relative">
                  <div class="aspect-w-16 aspect-h-9 bg-gray-200 dark:bg-gray-700 rounded-lg mb-6 overflow-hidden">
                    <div class="w-full h-64 bg-gradient-to-br from-gray-100 to-gray-200 dark:from-gray-700 dark:to-gray-800 flex items-center justify-center group-hover:scale-105 transition-transform duration-300">
                      <img v-if="product.images && product.images.length > 0" :src="product.images[0]" :alt="product.name" class="w-full h-full object-cover" />
                      <svg v-else class="w-20 h-20 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                      </svg>
                    </div>
                  </div>
                  
                  <div class="absolute top-4 right-4 z-10">
                    <button @click.prevent="toggleWishlist(product.id)" class="p-3 bg-white dark:bg-gray-800 rounded-full shadow-lg hover:shadow-xl transition-all duration-300 hover:scale-110">
                      <svg class="w-5 h-5 text-gray-600 dark:text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"></path>
                      </svg>
                    </button>
                  </div>
                </div>
              </router-link>
              
              <div class="flex flex-col h-full space-y-3">
                <!-- Product Name -->
                <div class="min-h-[60px]">
                  <h3 class="text-lg font-semibold text-gray-900 dark:text-white group-hover:text-blue-600 dark:group-hover:text-blue-400 transition-colors line-clamp-2">
                    {{ product.name }}
                  </h3>
                  <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">{{ product.brand }}</p>
                </div>
                
                <!-- Price Section -->
                <div class="space-y-1">
                  <div class="text-2xl font-bold text-gray-900 dark:text-white">
                    {{ formatPrice(product.price) }}
                  </div>
                  <div v-if="product.originalPrice" class="flex items-center space-x-2">
                    <span class="text-sm text-gray-500 dark:text-gray-400 line-through">{{ formatPrice(product.originalPrice) }}</span>
                    <span class="text-xs text-green-600 dark:text-green-400 font-medium">
                      Tiết kiệm {{ formatPrice(product.originalPrice - product.price) }}
                    </span>
                  </div>
                </div>
                
                <!-- Rating -->
                <div class="flex items-center space-x-2">
                  <div class="flex items-center">
                    <svg v-for="i in 5" :key="i" class="w-3.5 h-3.5 text-yellow-400" fill="currentColor" viewBox="0 0 20 20">
                      <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                    </svg>
                  </div>
                  <span class="text-xs text-gray-600 dark:text-gray-400">({{ product.rating || 0 }})</span>
                </div>
                
                <!-- Add to Cart Button -->
                <div class="mt-auto pt-2">
                  <Button @click.prevent="addToCart(product)" fullWidth size="sm" class="group-hover:shadow-lg transition-all duration-300">
                    <svg class="w-4 h-4 mr-1.5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13h10m-10 0a2 2 0 100 4 2 2 0 000-4zm10 0a2 2 0 100 4 2 2 0 000-4z"></path>
                    </svg>
                    Thêm vào giỏ
                  </Button>
                </div>
              </div>
            </Card>
          </div>

          <!-- Products List View -->
          <div v-else class="space-y-6">
            <Card v-for="product in sortedProducts" :key="product.id" hover class="group relative overflow-hidden">
              <!-- Discount Badge for List View -->
              <div v-if="product.discount" class="absolute top-4 left-4 z-10">
                <div class="bg-red-500 text-white px-4 py-2 rounded-full shadow-lg font-bold text-sm">
                  -{{ product.discount }}%
                </div>
              </div>
              
              <div class="flex space-x-6">
                <div class="w-40 h-32 bg-gray-200 dark:bg-gray-700 rounded-lg flex-shrink-0 flex items-center justify-center group-hover:scale-105 transition-transform duration-300">
                  <img v-if="product.images && product.images.length > 0" :src="product.images[0]" :alt="product.name" class="w-full h-full object-cover rounded-lg" />
                  <svg v-else class="w-10 h-10 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                  </svg>
                </div>
                
                <div class="flex-1 min-w-0">
                  <div class="flex items-start justify-between">
                    <div class="flex-1">
                      <h3 class="text-xl font-semibold text-gray-900 dark:text-white group-hover:text-blue-600 dark:group-hover:text-blue-400 transition-colors">{{ product.name }}</h3>
                      <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">{{ product.brand }}</p>
                      
                      <div class="flex items-center mt-3">
                        <div class="flex items-center">
                          <svg v-for="i in 5" :key="i" class="w-4 h-4 text-yellow-400" fill="currentColor" viewBox="0 0 20 20">
                            <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"></path>
                          </svg>
                          <span class="text-sm text-gray-600 dark:text-gray-400 ml-1">({{ product.rating || 0 }})</span>
                        </div>
                      </div>
                    </div>
                    
                    <div class="text-right ml-6 flex flex-col justify-between">
                      <div class="space-y-1">
                        <div class="text-2xl font-bold text-gray-900 dark:text-white">{{ formatPrice(product.price) }}</div>
                        <div v-if="product.originalPrice" class="flex flex-col items-end space-y-1">
                          <span class="text-sm text-gray-500 dark:text-gray-400 line-through">{{ formatPrice(product.originalPrice) }}</span>
                          <span class="text-xs text-green-600 dark:text-green-400 font-medium">
                            Tiết kiệm {{ formatPrice(product.originalPrice - product.price) }}
                          </span>
                        </div>
                      </div>
                      <Button @click.prevent="addToCart(product)" size="sm" class="mt-4 group-hover:shadow-lg transition-all duration-300 whitespace-nowrap">
                        <svg class="w-4 h-4 mr-1.5" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13h10m-10 0a2 2 0 100 4 2 2 0 000-4zm10 0a2 2 0 100 4 2 2 0 000-4z"></path>
                        </svg>
                        Thêm vào giỏ
                      </Button>
                    </div>
                  </div>
                </div>
              </div>
            </Card>
          </div>

          <!-- Empty State -->
          <div v-if="!isLoading && filteredProducts.length === 0" class="text-center py-16">
            <div class="w-24 h-24 bg-gray-100 dark:bg-gray-800 rounded-full flex items-center justify-center mx-auto mb-6">
              <svg class="w-12 h-12 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.172 16.172a4 4 0 015.656 0M9 12h6m-6-4h6m2 5.291A7.962 7.962 0 0112 15c-2.34 0-4.29-1.009-5.824-2.709M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path>
              </svg>
            </div>
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-2">Không tìm thấy sản phẩm</h3>
            <p class="text-gray-600 dark:text-gray-400 mb-6">Hãy thử điều chỉnh bộ lọc để tìm sản phẩm phù hợp</p>
            <Button @click="clearFilters" variant="outline">Xóa bộ lọc</Button>
          </div>

          <!-- Pagination -->
          <div v-if="!isLoading && (filteredProducts.length > 0 || totalElements > 0)" class="mt-12">
            <Pagination
              :current-page="currentPage"
              :total-pages="totalPages"
              :total="totalElements || filteredProducts.length"
              :per-page="productsPerPage"
              item-name="sản phẩm"
              @update:current-page="currentPage = $event"
            />
          </div>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import Pagination from '@/components/app/Pagination.vue'
import { useFormatPrice, useCart, useTheme, useToast } from '@/composables'
import { productService, brandService, authService } from '@/services'
import type { Product } from '@/types'

const route = useRoute()
const router = useRouter()
const formatPrice = useFormatPrice()
const { initTheme } = useTheme()
const { addToCart: addToCartComposable } = useCart()
const toast = useToast()

// Pagination
const currentPage = ref(1)
const productsPerPage = ref(18) // Hiển thị 18 sản phẩm mỗi trang
const isLoading = ref(false)
const totalElements = ref(0) // Tổng số sản phẩm từ backend

// Products data
const products = ref<Product[]>([])

// Filters
const brands = ref<{ id: number, name: string }[]>([])
const priceRanges = [
  { label: 'Dưới 20 triệu', value: 'under-20' },
  { label: '20-30 triệu', value: '20-30' },
  { label: '30-40 triệu', value: '30-40' },
  { label: 'Trên 40 triệu', value: 'over-40' }
]

const selectedBrands = ref<number[]>([])
const selectedPriceRange = ref('')
const sortBy = ref('name')
const viewMode = ref<'grid' | 'list'>('grid')

// Load brands
const loadBrands = async () => {
  try {
    const brandsList = await brandService.getAllBrands()
    brands.value = brandsList.map(b => ({ id: b.id, name: b.name }))
  } catch (error) {
    console.error('Error loading brands:', error)
    toast.error('Không thể tải danh sách thương hiệu')
  }
}

// Load products
const loadProducts = async () => {
  isLoading.value = true
  try {
    const response = await productService.getProducts(currentPage.value - 1, productsPerPage.value)
    products.value = response.content || []
    totalElements.value = response.totalElements || 0
  } catch (error: any) {
    console.error('Error loading products:', error)
    toast.error(error.message || 'Không thể tải danh sách sản phẩm')
    products.value = []
    totalElements.value = 0
  } finally {
    isLoading.value = false
  }
}

// Search products if search query exists
const searchProducts = async (keyword: string) => {
  isLoading.value = true
  try {
    const response = await productService.searchProducts(keyword, currentPage.value - 1, productsPerPage.value)
    products.value = response.content || []
    totalElements.value = response.totalElements || 0
  } catch (error) {
    console.error('Error searching products:', error)
    products.value = []
    totalElements.value = 0
  } finally {
    isLoading.value = false
  }
}

const filteredProducts = computed(() => {
  let filtered = products.value

  // Filter by brand
  if (selectedBrands.value.length > 0) {
    filtered = filtered.filter(product => {
      // Find brand by name in the brands list
      const brand = brands.value.find(b => b.name === product.brand)
      return brand && selectedBrands.value.includes(brand.id)
    })
  }

  // Filter by price range
  if (selectedPriceRange.value) {
    filtered = filtered.filter(product => {
      const price = product.price / 1000000 // Convert to millions
      switch (selectedPriceRange.value) {
        case 'under-20':
          return price < 20
        case '20-30':
          return price >= 20 && price <= 30
        case '30-40':
          return price >= 30 && price <= 40
        case 'over-40':
          return price > 40
        default:
          return true
      }
    })
  }

  return filtered
})

const sortedProducts = computed(() => {
  const sorted = [...filteredProducts.value]
  
  let result
  switch (sortBy.value) {
    case 'name':
      result = sorted.sort((a, b) => a.name.localeCompare(b.name))
      break
    case 'price-low':
      result = sorted.sort((a, b) => a.price - b.price)
      break
    case 'price-high':
      result = sorted.sort((a, b) => b.price - a.price)
      break
    case 'newest':
      result = sorted.sort((a, b) => (b.id || 0) - (a.id || 0))
      break
    default:
      result = sorted
  }
  
  return result
})

const totalPages = computed(() => {
  // Sử dụng totalElements từ backend nếu có filter, nếu không thì dùng filteredProducts.length
  const total = selectedBrands.value.length > 0 || selectedPriceRange.value 
    ? Math.ceil(filteredProducts.value.length / productsPerPage.value)
    : Math.ceil(totalElements.value / productsPerPage.value)
  return total > 0 ? total : 1
})

const clearFilters = () => {
  selectedBrands.value = []
  selectedPriceRange.value = ''
}

const addToCart = async (product: Product) => {
  if (!authService.isAuthenticated()) {
    router.push('/app/login?redirect=' + encodeURIComponent(route.fullPath))
    return
  }

  try {
    await addToCartComposable(product.id, null, 1)
    toast.success('Đã thêm sản phẩm vào giỏ hàng!')
  } catch (error: any) {
    toast.error(error.message || 'Không thể thêm sản phẩm vào giỏ hàng')
  }
}

const toggleWishlist = (productId: number) => {
  // TODO: Implement wishlist functionality
  console.log('Toggle wishlist:', productId)
}

// Watch for page changes
watch(currentPage, () => {
  const search = route.query.search as string
  if (search) {
    searchProducts(search)
  } else {
    loadProducts()
  }
})

// Watch for search query
watch(() => route.query.search, (search) => {
  currentPage.value = 1 // Reset to first page when searching
  if (search) {
    searchProducts(search as string)
  } else {
    loadProducts()
  }
}, { immediate: true })

// Watch for brand query parameter changes
watch(() => route.query.brand, (brandId) => {
  if (brandId) {
    const brandIdNum = parseInt(brandId as string, 10)
    if (!isNaN(brandIdNum) && !selectedBrands.value.includes(brandIdNum)) {
      selectedBrands.value = [brandIdNum]
    }
  }
}, { immediate: true })

// Initialize
onMounted(() => {
  initTheme()
  loadBrands()
  
  // Handle brand filter from query parameter
  const brandId = route.query.brand as string
  if (brandId) {
    const brandIdNum = parseInt(brandId, 10)
    if (!isNaN(brandIdNum)) {
      selectedBrands.value = [brandIdNum]
    }
  }
  
  const search = route.query.search as string
  if (search) {
    searchProducts(search)
  } else {
    loadProducts()
  }
})
</script>

