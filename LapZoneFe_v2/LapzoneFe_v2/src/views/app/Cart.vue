<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <!-- Hero Section -->
    <section class="bg-gradient-to-r from-green-600 to-blue-600 text-white py-16">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="text-center">
          <h1 class="text-4xl md:text-5xl font-bold mb-4">Giỏ hàng</h1>
          <p class="text-xl text-green-100">Kiểm tra và thanh toán đơn hàng của bạn</p>
        </div>
      </div>
    </section>
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <!-- Loading State -->
      <div v-if="isLoading" class="text-center py-20">
        <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải giỏ hàng...</p>
      </div>

      <!-- Empty Cart -->
      <div v-else-if="cartItems.length === 0" class="text-center py-20">
        <div class="w-32 h-32 bg-gray-100 dark:bg-gray-800 rounded-full flex items-center justify-center mx-auto mb-8">
          <svg class="w-16 h-16 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4m0 0L7 13m0 0l-2.5 5M7 13l2.5 5m6-5v6a2 2 0 01-2 2H9a2 2 0 01-2-2v-6m8 0V9a2 2 0 00-2-2H9a2 2 0 00-2 2v4.01"></path>
          </svg>
        </div>
        <h3 class="text-2xl font-semibold text-gray-900 dark:text-white mb-4">Giỏ hàng trống</h3>
        <p class="text-gray-600 dark:text-gray-400 mb-8 text-lg">Bạn chưa có sản phẩm nào trong giỏ hàng</p>
        <Button @click="$router.push('/app/products')" size="xl" class="shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300">
          <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
          </svg>
          Tiếp tục mua sắm
        </Button>
      </div>

      <!-- Cart with Items -->
      <div v-else class="grid grid-cols-1 lg:grid-cols-3 gap-8">
        <!-- Cart Items -->
        <div class="lg:col-span-2 space-y-6">
          <Card v-for="item in cartItems" :key="item.id" class="overflow-hidden group">
            <div class="flex space-x-6">
              <!-- Product Image -->
              <router-link :to="`/app/products/${item.productId}`" class="w-32 h-32 bg-gray-200 dark:bg-gray-700 rounded-xl flex-shrink-0 flex items-center justify-center group-hover:scale-105 transition-transform duration-300">
                <img v-if="item.productImage" :src="item.productImage" :alt="item.productName" class="w-full h-full object-cover rounded-xl" />
                <svg v-else class="w-12 h-12 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                </svg>
              </router-link>
              
              <!-- Product Info -->
              <div class="flex-1 min-w-0">
                <div class="flex items-start justify-between">
                  <div class="flex-1">
                    <router-link :to="`/app/products/${item.productId}`">
                      <h3 class="text-xl font-semibold text-gray-900 dark:text-white group-hover:text-blue-600 dark:group-hover:text-blue-400 transition-colors">{{ item.productName }}</h3>
                    </router-link>
                    
                    <!-- Price -->
                    <div class="mt-3">
                      <span class="text-2xl font-bold text-gray-900 dark:text-white">{{ formatPrice(item.price) }}</span>
                    </div>
                  </div>
                  
                  <!-- Remove Button -->
                  <button 
                    @click="handleRemoveFromCart(item.id)"
                    :disabled="isUpdating"
                    class="p-3 text-gray-400 hover:text-red-500 hover:bg-red-50 dark:hover:bg-red-900/20 rounded-xl transition-all duration-300 hover:scale-110 disabled:opacity-50"
                  >
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path>
                    </svg>
                  </button>
                </div>
                
                <!-- Quantity Controls -->
                <div class="flex items-center justify-between mt-6">
                  <div class="flex items-center space-x-4">
                    <span class="text-sm font-medium text-gray-700 dark:text-gray-300">Số lượng:</span>
                    <div class="flex items-center border border-gray-300 dark:border-gray-600 rounded-xl overflow-hidden bg-white dark:bg-gray-800">
                      <button 
                        @click="handleDecreaseQuantity(item.id, item.quantity)"
                        :disabled="item.quantity <= 1 || isUpdating"
                        class="p-3 text-gray-600 dark:text-gray-400 hover:text-gray-900 dark:hover:text-white disabled:opacity-50 disabled:cursor-not-allowed hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors"
                      >
                        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 12H4"></path>
                        </svg>
                      </button>
                      <span class="px-6 py-3 text-lg font-medium text-gray-900 dark:text-white min-w-[4rem] text-center">{{ item.quantity }}</span>
                      <button 
                        @click="handleIncreaseQuantity(item.id, item.quantity, item.stockQuantity)"
                        :disabled="isUpdating || (item.stockQuantity !== undefined && item.quantity >= item.stockQuantity)"
                        class="p-3 text-gray-600 dark:text-gray-400 hover:text-gray-900 dark:hover:text-white hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
                      >
                        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"></path>
                        </svg>
                      </button>
                    </div>
                  </div>
                  
                  <div class="text-right">
                    <div class="text-2xl font-bold text-gray-900 dark:text-white">
                      {{ formatPrice(item.subtotal) }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </Card>
        </div>

        <!-- Order Summary -->
        <div class="lg:col-span-1">
          <Card class="sticky top-8">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white">Tóm tắt đơn hàng</h3>
            </div>
            
            <div class="p-6 space-y-6">
              <!-- Order Details -->
              <div class="space-y-4">
                <div class="flex justify-between text-sm">
                  <span class="text-gray-600 dark:text-gray-400">Tạm tính ({{ totalItems }} sản phẩm)</span>
                  <span class="text-gray-900 dark:text-white font-medium">{{ formatPrice(subtotal) }}</span>
                </div>
                
                <div class="flex justify-between text-sm">
                  <span class="text-gray-600 dark:text-gray-400">Phí vận chuyển</span>
                  <span class="text-gray-900 dark:text-white font-medium">{{ shippingFee === 0 ? 'Miễn phí' : formatPrice(shippingFee) }}</span>
                </div>
                
                <div class="flex justify-between text-sm">
                  <span class="text-gray-600 dark:text-gray-400">Giảm giá</span>
                  <span class="text-green-600 dark:text-green-400 font-medium">-{{ formatPrice(discount) }}</span>
                </div>
                
                <div class="border-t border-gray-200 dark:border-gray-800 pt-4">
                  <div class="flex justify-between text-xl font-bold">
                    <span class="text-gray-900 dark:text-white">Tổng cộng</span>
                    <span class="text-gray-900 dark:text-white">{{ formatPrice(total) }}</span>
                  </div>
                </div>
              </div>
              
              <!-- Promo Code -->
              <div class="space-y-4">
                <div class="flex space-x-2">
                  <input 
                    v-model="promoCode"
                    type="text" 
                    placeholder="Mã giảm giá"
                    class="flex-1 px-4 py-3 border border-gray-300 dark:border-gray-600 rounded-xl bg-white dark:bg-gray-800 text-gray-900 dark:text-white text-sm focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
                  >
                  <Button @click="applyPromoCode" variant="outline" size="sm" class="px-6" :disabled="isUpdating">
                    Áp dụng
                  </Button>
                </div>
                <p v-if="promoMessage" class="text-sm" :class="promoMessage.includes('thành công') ? 'text-green-600 dark:text-green-400' : 'text-red-600 dark:text-red-400'">
                  {{ promoMessage }}
                </p>
              </div>
              
              <!-- Checkout Button -->
              <Button @click="proceedToCheckout" fullWidth size="xl" class="mt-8 shadow-xl hover:shadow-2xl transform hover:scale-105 transition-all duration-300" :disabled="isUpdating">
                <svg class="w-6 h-6 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 10h18M7 15h1m4 0h1m-7 4h12a3 3 0 003-3V8a3 3 0 00-3-3H6a3 3 0 00-3 3v8a3 3 0 003 3z"></path>
                </svg>
                Thanh toán
              </Button>
              
              <!-- Continue Shopping -->
              <Button @click="$router.push('/app/products')" variant="outline" fullWidth size="lg" class="mt-4">
                <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                </svg>
                Tiếp tục mua sắm
              </Button>
            </div>
          </Card>
          
          <!-- Security Notice -->
          <Card class="mt-6">
            <div class="p-6">
              <div class="flex items-start space-x-4">
                <div class="w-10 h-10 bg-green-100 dark:bg-green-900 rounded-full flex items-center justify-center flex-shrink-0">
                  <svg class="w-5 h-5 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z"></path>
                  </svg>
                </div>
                <div>
                  <h4 class="text-sm font-semibold text-gray-900 dark:text-white mb-1">Thanh toán an toàn</h4>
                  <p class="text-xs text-gray-600 dark:text-gray-400">Thông tin thanh toán của bạn được mã hóa và bảo mật tuyệt đối</p>
                </div>
              </div>
            </div>
          </Card>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import { useFormatPrice, useCart, useTheme, useToast, useConfirm } from '@/composables'
import { authService } from '@/services'

const router = useRouter()
const formatPrice = useFormatPrice()
const { initTheme } = useTheme()
const { cartItems, isLoading, updateQuantity, removeFromCart, loadCart, totalPrice, itemCount } = useCart()
const toast = useToast()
const { confirm } = useConfirm()

const isUpdating = ref(false)
const promoCode = ref('')
const promoMessage = ref('')

// Check authentication
onMounted(() => {
  initTheme()
  if (!authService.isAuthenticated()) {
    router.push('/app/login')
    return
  }
  loadCart()
})

const totalItems = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.quantity, 0)
})

const subtotal = computed(() => {
  return totalPrice.value
})

const shippingFee = computed(() => {
  return subtotal.value >= 5000000 ? 0 : 50000 // Free shipping over 5M VND
})

const discount = computed(() => {
  // Simple discount calculation based on promo code
  if (promoCode.value.toLowerCase() === 'lapzone10') {
    return Math.floor(subtotal.value * 0.1) // 10% discount
  }
  return 0
})

const total = computed(() => {
  return subtotal.value + shippingFee.value - discount.value
})

const handleIncreaseQuantity = async (cartId: number, currentQuantity: number, stockQuantity?: number) => {
  if (stockQuantity && currentQuantity >= stockQuantity) {
    toast.error(`Số lượng tối đa là ${stockQuantity} sản phẩm`)
    return
  }
  
  isUpdating.value = true
  try {
    await updateQuantity(cartId, currentQuantity + 1)
    toast.success('Đã cập nhật số lượng')
  } catch (error: any) {
    const errorMessage = error.message || 'Không thể cập nhật số lượng'
    if (errorMessage.includes('Insufficient stock') || errorMessage.includes('không đủ')) {
      toast.error('Số lượng sản phẩm không đủ. Vui lòng chọn số lượng nhỏ hơn.')
    } else {
      toast.error(errorMessage)
    }
  } finally {
    isUpdating.value = false
  }
}

const handleDecreaseQuantity = async (cartId: number, currentQuantity: number) => {
  if (currentQuantity <= 1) return
  isUpdating.value = true
  try {
    await updateQuantity(cartId, currentQuantity - 1)
    toast.success('Đã cập nhật số lượng')
  } catch (error: any) {
    toast.error(error.message || 'Không thể cập nhật số lượng')
  } finally {
    isUpdating.value = false
  }
}

const handleRemoveFromCart = async (cartId: number) => {
  const confirmed = await confirm({
    title: 'Xác nhận xóa',
    message: 'Bạn có chắc muốn xóa sản phẩm này khỏi giỏ hàng?',
    confirmText: 'Xóa',
    cancelText: 'Hủy',
    type: 'danger'
  })
  
  if (!confirmed) return
  
  isUpdating.value = true
  try {
    await removeFromCart(cartId)
    toast.success('Đã xóa sản phẩm khỏi giỏ hàng')
  } catch (error: any) {
    toast.error(error.message || 'Không thể xóa sản phẩm')
  } finally {
    isUpdating.value = false
  }
}

const applyPromoCode = () => {
  if (promoCode.value.toLowerCase() === 'lapzone10') {
    promoMessage.value = 'Áp dụng mã giảm giá thành công!'
  } else if (promoCode.value) {
    promoMessage.value = 'Mã giảm giá không hợp lệ'
  } else {
    promoMessage.value = 'Vui lòng nhập mã giảm giá'
  }
}

const proceedToCheckout = () => {
  // TODO: Navigate to checkout page
  router.push('/app/checkout')
}
</script>

