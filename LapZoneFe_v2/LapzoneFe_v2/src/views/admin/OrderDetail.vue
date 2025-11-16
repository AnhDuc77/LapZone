<template>
  <AdminLayout>
    <PageBreadcrumb :pageTitle="currentPageTitle" />
    
    <div v-if="isLoading" class="text-center py-20">
      <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải chi tiết đơn hàng...</p>
    </div>

    <div v-else-if="order" class="space-y-6">
      <!-- Header -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <div class="flex items-center justify-between mb-6">
          <div>
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Đơn hàng #{{ order.orderNumber }}</h2>
            <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">
              Ngày đặt: {{ formatDate(order.createdAt) }}
            </p>
          </div>
          <div class="flex items-center gap-3">
            <span
              :class="[
                'inline-flex rounded-full px-4 py-2 text-sm font-medium',
                getStatusClass(order.status)
              ]"
            >
              {{ getStatusLabel(order.status) }}
            </span>
            <button
              @click="showStatusModal = true"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
            >
              Cập nhật trạng thái
            </button>
          </div>
        </div>

        <!-- Order Info Grid -->
        <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
          <!-- Customer Info -->
          <div class="bg-gray-50 dark:bg-gray-800 rounded-lg p-4">
            <h3 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-3">Thông tin khách hàng</h3>
            <div class="space-y-2">
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Tên:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.userName || order.shippingName }}</span>
              </div>
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Email:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.userEmail || '-' }}</span>
              </div>
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Số điện thoại:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.shippingPhone }}</span>
              </div>
            </div>
          </div>

          <!-- Shipping Info -->
          <div class="bg-gray-50 dark:bg-gray-800 rounded-lg p-4">
            <h3 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-3">Thông tin giao hàng</h3>
            <div class="space-y-2">
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Người nhận:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.shippingName }}</span>
              </div>
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Số điện thoại:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.shippingPhone }}</span>
              </div>
              <div>
                <span class="text-sm text-gray-600 dark:text-gray-400">Địa chỉ:</span>
                <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ order.shippingAddress || '-' }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- Payment Info -->
        <div class="bg-gray-50 dark:bg-gray-800 rounded-lg p-4 mb-6">
          <h3 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-3">Thông tin thanh toán</h3>
          <div class="grid grid-cols-2 gap-4">
            <div>
              <span class="text-sm text-gray-600 dark:text-gray-400">Phương thức:</span>
              <span class="ml-2 text-sm font-medium text-gray-900 dark:text-white">{{ getPaymentMethodLabel(order.paymentMethod) }}</span>
            </div>
            <div>
              <span class="text-sm text-gray-600 dark:text-gray-400">Trạng thái thanh toán:</span>
              <span
                :class="[
                  'ml-2 inline-flex rounded-full px-2 py-1 text-xs font-medium',
                  order.paymentStatus === 'PAID' || order.paymentStatus === 'COMPLETED'
                    ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
                    : 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400'
                ]"
              >
                {{ getPaymentStatusLabel(order.paymentStatus) }}
              </span>
            </div>
          </div>
        </div>
      </div>

      <!-- Order Items -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-6">Sản phẩm trong đơn hàng</h3>
        
        <div v-if="order.items && order.items.length > 0" class="space-y-4">
          <div
            v-for="item in order.items"
            :key="item.id"
            class="flex items-center space-x-4 p-4 bg-gray-50 dark:bg-gray-800 rounded-lg"
          >
            <div class="w-20 h-20 bg-gray-200 dark:bg-gray-700 rounded-lg flex items-center justify-center flex-shrink-0 overflow-hidden">
              <img
                v-if="item.productImage"
                :src="item.productImage"
                :alt="item.productName"
                class="w-full h-full object-cover"
              />
              <svg
                v-else
                class="w-10 h-10 text-gray-400 dark:text-gray-500"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path
                  stroke-linecap="round"
                  stroke-linejoin="round"
                  stroke-width="2"
                  d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"
                ></path>
              </svg>
            </div>
            <div class="flex-1 min-w-0">
              <h4 class="font-medium text-gray-900 dark:text-white truncate">{{ item.productName }}</h4>
              <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">Số lượng: {{ item.quantity }}</p>
            </div>
            <div class="text-right">
              <div class="text-sm text-gray-600 dark:text-gray-400">Đơn giá</div>
              <div class="font-semibold text-gray-900 dark:text-white">{{ formatPrice(item.price) }}</div>
              <div class="text-sm text-gray-600 dark:text-gray-400 mt-1">Tổng: {{ formatPrice(item.subtotal) }}</div>
            </div>
          </div>
        </div>
        <div v-else class="text-center py-12 text-gray-500 dark:text-gray-400">
          Không có sản phẩm nào trong đơn hàng
        </div>
      </div>

      <!-- Order Summary -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-6">Tổng kết đơn hàng</h3>
        
        <div class="space-y-3">
          <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
            <span>Tạm tính</span>
            <span>{{ formatPrice(order.total - order.shippingFee + order.discount) }}</span>
          </div>
          <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
            <span>Phí vận chuyển</span>
            <span>{{ formatPrice(order.shippingFee) }}</span>
          </div>
          <div v-if="order.discount > 0" class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
            <span>Giảm giá</span>
            <span class="text-green-600 dark:text-green-400">-{{ formatPrice(order.discount) }}</span>
          </div>
          <div class="flex justify-between text-lg font-bold text-gray-900 dark:text-white pt-3 border-t border-gray-200 dark:border-gray-700">
            <span>Tổng cộng</span>
            <span>{{ formatPrice(order.total) }}</span>
          </div>
        </div>

        <div v-if="order.notes" class="mt-6 pt-6 border-t border-gray-200 dark:border-gray-700">
          <h4 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-2">Ghi chú đơn hàng</h4>
          <p class="text-sm text-gray-900 dark:text-white">{{ order.notes }}</p>
        </div>
      </div>

      <!-- Back Button -->
      <div class="flex justify-end">
        <button
          @click="$router.push('/admin/orders')"
          class="rounded-lg bg-gray-600 px-4 py-2 text-sm font-medium text-white hover:bg-gray-700"
        >
          Quay lại danh sách
        </button>
      </div>
    </div>

    <div v-else class="text-center py-20">
      <p class="text-gray-600 dark:text-gray-400">Không tìm thấy đơn hàng</p>
      <button
        @click="$router.push('/admin/orders')"
        class="mt-4 rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
      >
        Quay lại danh sách
      </button>
    </div>

    <!-- Status Update Modal -->
    <div v-if="showStatusModal" class="fixed inset-0 z-[99999] flex items-center justify-center p-4" @click.self="closeStatusModal">
      <div class="fixed inset-0 bg-black/30 transition-opacity" @click="closeStatusModal"></div>
      
      <div class="relative bg-white dark:bg-gray-800 rounded-lg text-left overflow-hidden shadow-xl transform transition-all max-w-lg w-full">
          <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-700 flex items-center justify-between">
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white">Cập nhật trạng thái đơn hàng</h3>
            <button @click="closeStatusModal" class="text-gray-400 hover:text-gray-500 dark:hover:text-gray-300">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
              </svg>
            </button>
          </div>
          
          <div class="px-6 py-4">
            <div>
              <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                Trạng thái mới <span class="text-red-500">*</span>
              </label>
              <select
                v-model="newStatus"
                required
                class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              >
                <option value="PENDING">Chờ xử lý</option>
                <option value="PROCESSING">Đang xử lý</option>
                <option value="SHIPPED">Đang giao hàng</option>
                <option value="DELIVERED">Đã giao hàng</option>
                <option value="CANCELLED">Đã hủy</option>
              </select>
            </div>
          </div>

          <div class="flex justify-end space-x-3 px-6 py-4 border-t border-gray-200 dark:border-gray-700">
            <button
              type="button"
              @click="closeStatusModal"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Hủy
            </button>
            <button
              @click="handleUpdateStatus"
              :disabled="isUpdating || newStatus === order?.status"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {{ isUpdating ? 'Đang cập nhật...' : 'Cập nhật' }}
            </button>
          </div>
        </div>
      </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import PageBreadcrumb from '@/components/common/PageBreadcrumb.vue'
import { useToast, useFormatPrice } from '@/composables'
import { orderService } from '@/services'
import type { Order } from '@/types'

const route = useRoute()
const router = useRouter()
const toast = useToast()
const formatPrice = useFormatPrice()

const isLoading = ref(false)
const isUpdating = ref(false)
const order = ref<Order | null>(null)
const showStatusModal = ref(false)
const newStatus = ref('')

const currentPageTitle = ref('Chi tiết đơn hàng')

const loadOrder = async () => {
  const orderId = Number(route.params.id)
  if (!orderId) {
    toast.error('ID đơn hàng không hợp lệ')
    router.push('/admin/orders')
    return
  }

  isLoading.value = true
  try {
    order.value = await orderService.getOrderById(orderId)
    currentPageTitle.value = `Đơn hàng #${order.value.orderNumber}`
  } catch (error: any) {
    console.error('Error loading order:', error)
    toast.error(error.message || 'Không thể tải chi tiết đơn hàng')
    router.push('/admin/orders')
  } finally {
    isLoading.value = false
  }
}

const handleUpdateStatus = async () => {
  if (!order.value || !newStatus.value) return
  if (newStatus.value === order.value.status) {
    toast.warning('Trạng thái không thay đổi')
    return
  }

  isUpdating.value = true
  try {
    await orderService.updateOrderStatus(order.value.id, newStatus.value)
    toast.success('Cập nhật trạng thái đơn hàng thành công')
    closeStatusModal()
    await loadOrder()
  } catch (error: any) {
    toast.error(error.message || 'Không thể cập nhật trạng thái đơn hàng')
  } finally {
    isUpdating.value = false
  }
}

const closeStatusModal = () => {
  showStatusModal.value = false
  if (order.value) {
    newStatus.value = order.value.status
  }
}

const showStatusUpdateModal = () => {
  if (order.value) {
    newStatus.value = order.value.status
    showStatusModal.value = true
  }
}

const formatDate = (dateString?: string) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleDateString('vi-VN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  })
}

const getStatusClass = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400'
    case 'PROCESSING':
      return 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400'
    case 'SHIPPED':
      return 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-400'
    case 'DELIVERED':
      return 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
    case 'CANCELLED':
      return 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400'
    default:
      return 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-400'
  }
}

const getStatusLabel = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'Chờ xử lý'
    case 'PROCESSING':
      return 'Đang xử lý'
    case 'SHIPPED':
      return 'Đang giao hàng'
    case 'DELIVERED':
      return 'Đã giao hàng'
    case 'CANCELLED':
      return 'Đã hủy'
    default:
      return status
  }
}

const getPaymentMethodLabel = (method: string) => {
  switch (method) {
    case 'COD':
      return 'Thanh toán khi nhận hàng'
    case 'BANK_TRANSFER':
      return 'Chuyển khoản ngân hàng'
    case 'VNPAY_QR':
      return 'Thanh toán QR Code (VNPay)'
    default:
      return method
  }
}

const getPaymentStatusLabel = (status: string) => {
  switch (status) {
    case 'PAID':
    case 'COMPLETED':
      return 'Đã thanh toán'
    case 'PENDING':
      return 'Chờ thanh toán'
    default:
      return status
  }
}

onMounted(async () => {
  await loadOrder()
})
</script>
