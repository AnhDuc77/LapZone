<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- Page Header -->
      <div class="mb-8">
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white mb-2">Thanh toán</h1>
        <p class="text-gray-600 dark:text-gray-300">Hoàn tất đơn hàng của bạn</p>
      </div>

      <div v-if="isLoading" class="flex items-center justify-center py-20">
        <div class="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      </div>

      <div v-else-if="cartItems.length === 0" class="text-center py-20">
        <p class="text-gray-600 dark:text-gray-400 mb-4">Giỏ hàng của bạn đang trống</p>
        <Button @click="router.push('/app/products')">Tiếp tục mua sắm</Button>
      </div>

      <div v-else class="grid grid-cols-1 lg:grid-cols-3 gap-8">
        <!-- Shipping Information -->
        <div class="lg:col-span-2 space-y-6">
          <Card>
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Thông tin giao hàng</h2>
            </div>
            
            <div class="p-6 space-y-6">
              <!-- Use Default Address -->
              <div v-if="userAddresses.length > 0" class="mb-4">
                <label class="flex items-center space-x-2 cursor-pointer">
                  <input 
                    type="checkbox" 
                    v-model="useDefaultAddress"
                    @change="handleUseDefaultAddressChange"
                    class="w-4 h-4 text-blue-600 rounded focus:ring-blue-500"
                  />
                  <span class="text-sm font-medium text-gray-700 dark:text-gray-300">Sử dụng địa chỉ mặc định</span>
                </label>
              </div>

              <!-- Default Address Selection -->
              <div v-if="useDefaultAddress && userAddresses.length > 0" class="mb-6">
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Chọn địa chỉ</label>
                <select 
                  v-model="selectedAddressId"
                  @change="loadSelectedAddress"
                  class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500"
                >
                  <option value="">-- Chọn địa chỉ --</option>
                  <option v-for="addr in userAddresses" :key="addr.id" :value="addr.id">
                    {{ getAddressDisplay(addr) }}
                  </option>
                </select>
              </div>

              <!-- Manual Address Form -->
              <div v-if="!useDefaultAddress || selectedAddressId === ''" class="space-y-4">
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ và tên người nhận *</label>
                  <Input 
                    v-model="shippingForm.name" 
                    placeholder="Nhập họ và tên"
                    required
                  />
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Số điện thoại *</label>
                  <Input 
                    v-model="shippingForm.phone" 
                    type="tel"
                    placeholder="Nhập số điện thoại"
                    required
                  />
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Tỉnh/Thành phố *</label>
                  <select 
                    v-model="selectedProvince"
                    @change="handleProvinceChange"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500"
                    required
                  >
                    <option value="">-- Chọn tỉnh/thành phố --</option>
                    <option v-for="province in provinces" :key="province.provinceCode" :value="province">
                      {{ province.provinceName }}
                    </option>
                  </select>
                </div>

                <div v-if="selectedProvince">
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Quận/Huyện *</label>
                  <select 
                    v-model="selectedDistrict"
                    @change="handleDistrictChange"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500"
                    required
                  >
                    <option value="">-- Chọn quận/huyện --</option>
                    <option v-for="district in districts" :key="district.districtCode" :value="district">
                      {{ district.districtName }}
                    </option>
                  </select>
                </div>

                <div v-if="selectedDistrict">
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Phường/Xã *</label>
                  <select 
                    v-model="selectedWard"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500"
                    required
                  >
                    <option value="">-- Chọn phường/xã --</option>
                    <option v-for="ward in wards" :key="ward.wardCode" :value="ward">
                      {{ ward.wardName }}
                    </option>
                  </select>
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Địa chỉ chi tiết</label>
                  <Input 
                    v-model="shippingForm.streetAddress" 
                    placeholder="Số nhà, tên đường..."
                  />
                </div>
              </div>
            </div>
          </Card>

          <!-- Payment Method -->
          <Card>
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Phương thức thanh toán</h2>
            </div>
            
            <div class="p-6">
              <div class="space-y-3">
                <label class="flex items-center space-x-3 cursor-pointer p-4 border-2 rounded-lg transition-all" :class="paymentMethod === 'COD' ? 'border-blue-600 bg-blue-50 dark:bg-blue-900/20' : 'border-gray-200 dark:border-gray-700 hover:border-gray-300 dark:hover:border-gray-600'">
                  <input type="radio" v-model="paymentMethod" value="COD" class="w-4 h-4 text-blue-600" />
                  <div class="flex-1">
                    <div class="font-medium text-gray-900 dark:text-white">Thanh toán khi nhận hàng (COD)</div>
                    <div class="text-sm text-gray-600 dark:text-gray-400">Thanh toán bằng tiền mặt khi nhận hàng</div>
                  </div>
                </label>

                <label class="flex items-center space-x-3 cursor-pointer p-4 border-2 rounded-lg transition-all" :class="paymentMethod === 'BANK_TRANSFER' ? 'border-blue-600 bg-blue-50 dark:bg-blue-900/20' : 'border-gray-200 dark:border-gray-700 hover:border-gray-300 dark:hover:border-gray-600'">
                  <input type="radio" v-model="paymentMethod" value="BANK_TRANSFER" class="w-4 h-4 text-blue-600" />
                  <div class="flex-1">
                    <div class="font-medium text-gray-900 dark:text-white">Chuyển khoản ngân hàng</div>
                    <div class="text-sm text-gray-600 dark:text-gray-400">Chuyển khoản qua ngân hàng</div>
                  </div>
                </label>

                <label class="flex items-center space-x-3 cursor-pointer p-4 border-2 rounded-lg transition-all" :class="paymentMethod === 'VNPAY_QR' ? 'border-blue-600 bg-blue-50 dark:bg-blue-900/20' : 'border-gray-200 dark:border-gray-700 hover:border-gray-300 dark:hover:border-gray-600'">
                  <input type="radio" v-model="paymentMethod" value="VNPAY_QR" class="w-4 h-4 text-blue-600" />
                  <div class="flex-1">
                    <div class="font-medium text-gray-900 dark:text-white">Thanh toán QR Code (VNPay)</div>
                    <div class="text-sm text-gray-600 dark:text-gray-400">Quét mã QR để thanh toán</div>
                  </div>
                </label>
              </div>

              <!-- Bank Transfer Info -->
              <div v-if="paymentMethod === 'BANK_TRANSFER'" class="mt-6 p-6 bg-gray-50 dark:bg-gray-800 rounded-lg">
                <div class="space-y-4">
                  <h4 class="text-sm font-medium text-gray-700 dark:text-gray-300 mb-4">Thông tin chuyển khoản</h4>
                  <div class="bg-white dark:bg-gray-700 p-4 rounded-lg space-y-2">
                    <div class="flex justify-between">
                      <span class="text-sm text-gray-600 dark:text-gray-400">Ngân hàng:</span>
                      <span class="text-sm font-medium text-gray-900 dark:text-white">Vietcombank</span>
                    </div>
                    <div class="flex justify-between">
                      <span class="text-sm text-gray-600 dark:text-gray-400">Số tài khoản:</span>
                      <span class="text-sm font-medium text-gray-900 dark:text-white">1234567890</span>
                    </div>
                    <div class="flex justify-between">
                      <span class="text-sm text-gray-600 dark:text-gray-400">Chủ tài khoản:</span>
                      <span class="text-sm font-medium text-gray-900 dark:text-white">LAPZONE COMPANY</span>
                    </div>
                    <div class="flex justify-between">
                      <span class="text-sm text-gray-600 dark:text-gray-400">Nội dung chuyển khoản:</span>
                      <span class="text-sm font-medium text-gray-900 dark:text-white">LAPZONE {{ new Date().getTime() }}</span>
                    </div>
                    <div class="flex justify-between pt-2 border-t border-gray-200 dark:border-gray-600">
                      <span class="text-sm font-medium text-gray-900 dark:text-white">Số tiền:</span>
                      <span class="text-sm font-bold text-blue-600 dark:text-blue-400">{{ formatPrice(total) }}</span>
                    </div>
                  </div>
                  <p class="text-xs text-gray-500 dark:text-gray-500 mt-2">
                    Vui lòng chuyển khoản đúng số tiền và nội dung để đơn hàng được xử lý nhanh chóng.
                  </p>
                </div>
              </div>

              <!-- VNPay QR Code Display -->
              <div v-if="paymentMethod === 'VNPAY_QR'" class="mt-6 p-6 bg-gray-50 dark:bg-gray-800 rounded-lg">
                <div class="text-center">
                  <h4 class="text-sm font-medium text-gray-700 dark:text-gray-300 mb-4">Quét mã QR để thanh toán</h4>
                  <div class="inline-block p-4 bg-white dark:bg-gray-700 rounded-lg">
                    <img 
                      :src="qrCodeUrl" 
                      alt="QR Code" 
                      class="w-64 h-64"
                    />
                  </div>
                  <p class="text-xs text-gray-600 dark:text-gray-400 mt-4">
                    Số tiền: <span class="font-bold">{{ formatPrice(total) }}</span>
                  </p>
                  <p class="text-xs text-gray-500 dark:text-gray-500 mt-2">
                    Quét mã QR bằng ứng dụng ngân hàng để thanh toán
                  </p>
                  <div class="mt-4">
                    <button
                      @click="checkPaymentStatus"
                      :disabled="isCheckingPayment"
                      class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 disabled:opacity-50 text-sm"
                    >
                      {{ isCheckingPayment ? 'Đang kiểm tra...' : 'Đã thanh toán' }}
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </Card>

          <!-- Notes -->
          <Card>
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Ghi chú đơn hàng</h2>
            </div>
            
            <div class="p-6">
              <textarea 
                v-model="notes"
                rows="4"
                placeholder="Ghi chú cho đơn hàng (tùy chọn)"
                class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500"
              ></textarea>
            </div>
          </Card>
        </div>

        <!-- Order Summary -->
        <div class="lg:col-span-1">
          <Card class="sticky top-4">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Đơn hàng</h2>
            </div>
            
            <div class="p-6 space-y-4">
              <!-- Cart Items -->
              <div class="space-y-3 max-h-64 overflow-y-auto">
                <div v-for="item in cartItems" :key="item.id" class="flex items-center space-x-3">
                  <div class="w-16 h-16 bg-gray-200 dark:bg-gray-700 rounded-lg flex-shrink-0 overflow-hidden">
                    <img v-if="item.productImage" :src="item.productImage" :alt="item.productName" class="w-full h-full object-cover" />
                    <div v-else class="w-full h-full flex items-center justify-center text-gray-400">
                      <svg class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"></path>
                      </svg>
                    </div>
                  </div>
                  <div class="flex-1 min-w-0">
                    <div class="text-sm font-medium text-gray-900 dark:text-white truncate">{{ item.productName }}</div>
                    <div class="text-xs text-gray-600 dark:text-gray-400">x{{ item.quantity }}</div>
                  </div>
                  <div class="text-sm font-bold text-gray-900 dark:text-white">{{ formatPrice(item.subtotal) }}</div>
                </div>
              </div>

              <!-- Summary -->
              <div class="border-t border-gray-200 dark:border-gray-800 pt-4 space-y-2">
                <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                  <span>Tạm tính</span>
                  <span>{{ formatPrice(subtotal) }}</span>
                </div>
                <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                  <span>Phí vận chuyển</span>
                  <span>{{ formatPrice(shippingFee) }}</span>
                </div>
                <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                  <span>Giảm giá</span>
                  <span class="text-green-600 dark:text-green-400">-{{ formatPrice(discount) }}</span>
                </div>
                <div class="flex justify-between text-lg font-bold text-gray-900 dark:text-white pt-2 border-t border-gray-200 dark:border-gray-800">
                  <span>Tổng cộng</span>
                  <span>{{ formatPrice(total) }}</span>
                </div>
              </div>

              <!-- Place Order Button -->
              <Button 
                @click="handlePlaceOrder" 
                :disabled="isPlacingOrder || !isFormValid"
                fullWidth
                size="xl"
                class="mt-6"
              >
                <span v-if="isPlacingOrder">Đang xử lý...</span>
                <span v-else>Đặt hàng</span>
              </Button>
            </div>
          </Card>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import Input from '@/components/app/Input.vue'
import { useFormatPrice, useCart, useTheme, useToast, useConfirm } from '@/composables'
import { authService, addressService, orderService, userService } from '@/services'
import type { AddressDto } from '@/services'

// Export AddressDto type for use in components
export type { AddressDto }

const router = useRouter()
const formatPrice = useFormatPrice()
const { initTheme } = useTheme()
const { cartItems, isLoading, loadCart, totalPrice } = useCart()
const toast = useToast()
const { confirm } = useConfirm()

// Form data
const shippingForm = ref({
  name: '',
  phone: '',
  streetAddress: ''
})

const useDefaultAddress = ref(false)
const selectedAddressId = ref<number | null>(null)
const userAddresses = ref<AddressDto[]>([])
const paymentMethod = ref('COD')
const notes = ref('')
const isPlacingOrder = ref(false)
const isCheckingPayment = ref(false)
const qrCodeUrl = ref('')
const pendingOrderId = ref<number | null>(null)

// Address selection
const provinces = ref<AddressDto[]>([])
const districts = ref<AddressDto[]>([])
const wards = ref<AddressDto[]>([])
const selectedProvince = ref<AddressDto | null>(null)
const selectedDistrict = ref<AddressDto | null>(null)
const selectedWard = ref<AddressDto | null>(null)

// Computed
const subtotal = computed(() => totalPrice.value)
const shippingFee = computed(() => subtotal.value >= 5000000 ? 0 : 50000)
const discount = computed(() => 0) // TODO: Apply promo codes
const total = computed(() => subtotal.value + shippingFee.value - discount.value)

// Generate QR Code URL (using a QR code generator API for dev)
const generateQRCode = () => {
  // For dev environment, use a QR code generator API
  // Format: payment info with order total
  const paymentInfo = `LapZone Payment\nAmount: ${total.value.toLocaleString('vi-VN')} VND\nOrder: ${new Date().getTime()}`
  const encodedInfo = encodeURIComponent(paymentInfo)
  // Using qr-server.com API for dev (free, no API key needed)
  qrCodeUrl.value = `https://api.qrserver.com/v1/create-qr-code/?size=300x300&data=${encodedInfo}`
}

const checkPaymentStatus = async () => {
  if (!pendingOrderId.value) {
    toast.error('Vui lòng đặt hàng trước')
    return
  }
  
  isCheckingPayment.value = true
  try {
    // Simulate checking payment status
    // In production, this would call VNPay API to check payment status
    await new Promise(resolve => setTimeout(resolve, 2000))
    
    // For demo, always return success
    toast.success('Thanh toán thành công!')
    router.push('/app/profile?tab=orders')
  } catch (error: any) {
    toast.error(error.message || 'Chưa nhận được thanh toán. Vui lòng thử lại.')
  } finally {
    isCheckingPayment.value = false
  }
}

const isFormValid = computed(() => {
  if (useDefaultAddress.value && selectedAddressId.value) {
    return shippingForm.value.name && shippingForm.value.phone
  }
  
  return shippingForm.value.name && 
         shippingForm.value.phone && 
         selectedProvince.value && 
         selectedDistrict.value && 
         selectedWard.value
})

// Methods
const loadProvinces = async () => {
  try {
    provinces.value = await addressService.getProvinces()
  } catch (error) {
    console.error('Error loading provinces:', error)
  }
}

const loadDistricts = async () => {
  if (!selectedProvince.value) return
  try {
    districts.value = await addressService.getDistricts(selectedProvince.value.provinceCode)
    wards.value = []
    selectedDistrict.value = null
    selectedWard.value = null
  } catch (error) {
    console.error('Error loading districts:', error)
  }
}

const loadWards = async () => {
  if (!selectedDistrict.value) return
  try {
    wards.value = await addressService.getWards(selectedDistrict.value.districtCode)
    selectedWard.value = null
  } catch (error) {
    console.error('Error loading wards:', error)
  }
}

const loadUserAddresses = async () => {
  try {
    userAddresses.value = await addressService.getUserAddresses()
    // Auto-select default address if exists
    const defaultAddress = userAddresses.value.find(a => a.isDefault)
    if (defaultAddress) {
      useDefaultAddress.value = true
      selectedAddressId.value = defaultAddress.id || null
      await loadSelectedAddress()
    }
  } catch (error) {
    console.error('Error loading user addresses:', error)
  }
}

const loadSelectedAddress = async () => {
  if (!selectedAddressId.value) return
  
  const address = userAddresses.value.find(a => a.id === selectedAddressId.value)
  if (!address) return
  
  // Load user info to fill name and phone
  try {
    const user = await userService.getCurrentUser()
    shippingForm.value.name = user.name || ''
    shippingForm.value.phone = user.phone || ''
  } catch (error) {
    console.error('Error loading user info:', error)
  }
  
  shippingForm.value.streetAddress = address.streetAddress || ''
  
  // Load province, district, ward
  await loadProvinces()
  const province = provinces.value.find(p => p.provinceCode === address.provinceCode)
  if (province) {
    selectedProvince.value = province
    await loadDistricts()
    
    const district = districts.value.find(d => d.districtCode === address.districtCode)
    if (district) {
      selectedDistrict.value = district
      await loadWards()
      
      const ward = wards.value.find(w => w.wardCode === address.wardCode)
      if (ward) {
        selectedWard.value = ward
      }
    }
  }
}

const handleUseDefaultAddressChange = () => {
  if (useDefaultAddress.value && selectedAddressId.value) {
    loadSelectedAddress()
  } else {
    // Clear form when not using default address
    shippingForm.value = {
      name: '',
      phone: '',
      streetAddress: ''
    }
    selectedProvince.value = null
    selectedDistrict.value = null
    selectedWard.value = null
    districts.value = []
    wards.value = []
  }
}

const handleProvinceChange = () => {
  loadDistricts()
}

const handleDistrictChange = () => {
  loadWards()
}

const getAddressDisplay = (address: AddressDto): string => {
  const parts = []
  if (address.streetAddress) parts.push(address.streetAddress)
  if (address.wardName) parts.push(address.wardName)
  if (address.districtName) parts.push(address.districtName)
  if (address.provinceName) parts.push(address.provinceName)
  return parts.length > 0 ? parts.join(', ') : (address.fullAddress || 'Địa chỉ')
}

const handlePlaceOrder = async () => {
  if (!isFormValid.value) {
    toast.error('Vui lòng điền đầy đủ thông tin giao hàng')
    return
  }

  if (cartItems.value.length === 0) {
    toast.error('Giỏ hàng của bạn đang trống')
    return
  }

  // For VNPay QR payment, create order first then show QR
  if (paymentMethod.value === 'VNPAY_QR') {
    // Order will be created with PENDING status, then user scans QR and clicks "Đã thanh toán"
    // For now, we'll create order and show QR
  }

  isPlacingOrder.value = true
  try {
    // If using default address, use addressId
    // Otherwise, create a new address or use the form data
    let shippingAddressId: number | null = null
    
    if (useDefaultAddress.value && selectedAddressId.value) {
      shippingAddressId = selectedAddressId.value
    } else {
      // Create new address from form
      const addressData = {
        provinceCode: selectedProvince.value!.provinceCode,
        provinceName: selectedProvince.value!.provinceName,
        districtCode: selectedDistrict.value!.districtCode,
        districtName: selectedDistrict.value!.districtName,
        wardCode: selectedWard.value!.wardCode,
        wardName: selectedWard.value!.wardName,
        streetAddress: shippingForm.value.streetAddress || '',
        isDefault: false
      }
      
      const newAddress = await addressService.createAddress(addressData)
      shippingAddressId = newAddress.id || null
    }

    const orderData = {
      shippingName: shippingForm.value.name,
      shippingPhone: shippingForm.value.phone,
      shippingAddressId: shippingAddressId,
      paymentMethod: paymentMethod.value,
      notes: notes.value,
      cartItemIds: cartItems.value.map(item => item.id)
    }

    const order = await orderService.createOrder(orderData)
    
    // For VNPay QR, save order ID and stay on page
    if (paymentMethod.value === 'VNPAY_QR') {
      pendingOrderId.value = order.id
      toast.success('Đơn hàng đã được tạo. Vui lòng quét QR và thanh toán.')
      // Generate QR code with order info
      generateQRCode()
      return
    }
    
    toast.success('Đặt hàng thành công!')
    
    // Redirect to order detail or order list
    router.push('/app/profile?tab=orders')
  } catch (error: any) {
    console.error('Error placing order:', error)
    toast.error(error.message || 'Không thể đặt hàng. Vui lòng thử lại.')
  } finally {
    isPlacingOrder.value = false
  }
}

onMounted(async () => {
  initTheme()
  
  if (!authService.isAuthenticated()) {
    toast.error('Vui lòng đăng nhập để thanh toán')
    router.push('/app/login?redirect=' + encodeURIComponent('/app/checkout'))
    return
  }

  try {
    await Promise.all([
      loadCart(),
      loadProvinces(),
      loadUserAddresses()
    ])
    
    // Load user info for default name/phone
    try {
      const user = await userService.getCurrentUser()
      if (!useDefaultAddress.value) {
        shippingForm.value.name = user.name || ''
        shippingForm.value.phone = user.phone || ''
      }
    } catch (error) {
      console.error('Error loading user info:', error)
    }
    
    // Generate initial QR code
    generateQRCode()
  } catch (error) {
    console.error('Error loading checkout data:', error)
    toast.error('Không thể tải dữ liệu. Vui lòng thử lại.')
  }
})

// Watch total to regenerate QR code when it changes
watch(total, () => {
  if (paymentMethod.value === 'QR_CODE') {
    generateQRCode()
  }
})

// Watch payment method to regenerate QR code
watch(paymentMethod, (newMethod) => {
  if (newMethod === 'VNPAY_QR') {
    generateQRCode()
  }
})
</script>

