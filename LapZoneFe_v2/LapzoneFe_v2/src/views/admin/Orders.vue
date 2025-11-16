<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex items-center justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Quản lý đơn hàng</h2>
      </div>

      <!-- Filters -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <div class="flex flex-col gap-4 sm:flex-row sm:items-center sm:justify-between">
          <div class="flex-1">
            <input
              v-model="searchKeyword"
              type="text"
              placeholder="Tìm kiếm theo mã đơn hàng..."
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              @keyup.enter="loadOrders"
            />
          </div>
          <div class="flex items-center gap-2">
            <select
              v-model="selectedStatus"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              @change="loadOrders"
            >
              <option value="">Tất cả trạng thái</option>
              <option value="PENDING">Chờ xử lý</option>
              <option value="PROCESSING">Đang xử lý</option>
              <option value="SHIPPED">Đã giao hàng</option>
              <option value="DELIVERED">Đã nhận hàng</option>
              <option value="CANCELLED">Đã hủy</option>
            </select>
            <button
              @click="loadOrders"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
            >
              Tìm kiếm
            </button>
          </div>
        </div>
      </div>

      <!-- Orders Table -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <!-- Loading State -->
        <div v-if="isLoading" class="text-center py-20">
          <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải danh sách đơn hàng...</p>
        </div>

        <!-- Orders Table -->
        <div v-else class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-200 dark:border-gray-700">
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Mã đơn</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Khách hàng</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Tổng tiền</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Trạng thái</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Thanh toán</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Ngày đặt</th>
                <th class="px-4 py-3 text-right text-sm font-semibold text-gray-900 dark:text-white">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <tr
                v-for="order in orders"
                :key="order.id"
                class="border-b border-gray-100 dark:border-gray-800 hover:bg-gray-50 dark:hover:bg-gray-800/50"
              >
                <td class="px-4 py-3">
                  <div class="font-medium text-gray-900 dark:text-white">{{ order.orderNumber }}</div>
                </td>
                <td class="px-4 py-3">
                  <div>
                    <div class="font-medium text-gray-900 dark:text-white">{{ order.userName || order.shippingName }}</div>
                    <div class="text-xs text-gray-500 dark:text-gray-400">{{ order.userEmail || order.shippingPhone }}</div>
                  </div>
                </td>
                <td class="px-4 py-3">
                  <div class="font-medium text-gray-900 dark:text-white">{{ formatPrice(order.total + order.shippingFee - order.discount) }}</div>
                </td>
                <td class="px-4 py-3">
                  <span
                    :class="[
                      'inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium',
                      getStatusClass(order.status)
                    ]"
                  >
                    {{ getStatusLabel(order.status) }}
                  </span>
                </td>
                <td class="px-4 py-3">
                  <span
                    :class="[
                      'inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium',
                      order.paymentStatus === 'PAID' || order.paymentStatus === 'COMPLETED'
                        ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
                        : 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400'
                    ]"
                  >
                    {{ order.paymentStatus === 'PAID' || order.paymentStatus === 'COMPLETED' ? 'Đã thanh toán' : 'Chưa thanh toán' }}
                  </span>
                </td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">
                  {{ formatDate(order.createdAt) }}
                </td>
                <td class="px-4 py-3 text-right">
                  <div class="flex items-center justify-end space-x-2">
                    <router-link
                      :to="`/admin/orders/${order.id}`"
                      class="rounded-lg px-3 py-1.5 text-sm text-blue-600 hover:bg-blue-50 dark:text-blue-400 dark:hover:bg-blue-900/20"
                    >
                      Xem
                    </router-link>
                    <button
                      @click="showStatusModal(order)"
                      class="rounded-lg px-3 py-1.5 text-sm text-green-600 hover:bg-green-50 dark:text-green-400 dark:hover:bg-green-900/20"
                    >
                      Cập nhật
                    </button>
                  </div>
                </td>
              </tr>
            </tbody>
          </table>

          <!-- Empty State -->
          <div v-if="orders.length === 0" class="py-16 text-center">
            <p class="text-gray-500 dark:text-gray-400">Không tìm thấy đơn hàng nào</p>
          </div>
        </div>

        <!-- Pagination -->
        <div v-if="totalPages > 1" class="mt-6 flex items-center justify-between">
          <div class="text-sm text-gray-600 dark:text-gray-400">
            Trang {{ currentPage + 1 }} / {{ totalPages }} ({{ totalElements }} đơn hàng)
          </div>
          <div class="flex gap-2">
            <button
              @click="goToPage(currentPage - 1)"
              :disabled="currentPage === 0"
              class="rounded-lg border border-gray-300 px-3 py-1.5 text-sm font-medium text-gray-700 hover:bg-gray-50 disabled:opacity-50 disabled:cursor-not-allowed dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Trước
            </button>
            <button
              @click="goToPage(currentPage + 1)"
              :disabled="currentPage >= totalPages - 1"
              class="rounded-lg border border-gray-300 px-3 py-1.5 text-sm font-medium text-gray-700 hover:bg-gray-50 disabled:opacity-50 disabled:cursor-not-allowed dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Sau
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- View Order Modal -->
    <div
      v-if="selectedOrder"
      class="fixed inset-0 z-[99999] flex items-center justify-center p-4"
      @click.self="selectedOrder = null"
    >
      <div class="fixed inset-0 bg-black/30 transition-opacity" @click="selectedOrder = null"></div>
      <div class="relative w-full max-w-4xl max-h-[90vh] overflow-y-auto rounded-2xl border border-gray-200 bg-white p-6 dark:border-gray-800 dark:bg-gray-900">
        <div class="mb-4 flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Chi tiết đơn hàng</h3>
          <button
            @click="selectedOrder = null"
            class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
          >
            <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
            </svg>
          </button>
        </div>

        <div v-if="selectedOrder" class="space-y-6">
          <!-- Order Info -->
          <div class="grid grid-cols-2 gap-4">
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Mã đơn hàng</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedOrder.orderNumber }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Trạng thái</label>
              <p class="mt-1">
                <span :class="['inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium', getStatusClass(selectedOrder.status)]">
                  {{ getStatusLabel(selectedOrder.status) }}
                </span>
              </p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Khách hàng</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedOrder.userName || selectedOrder.shippingName }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">{{ selectedOrder.userEmail || selectedOrder.shippingPhone }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Phương thức thanh toán</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedOrder.paymentMethod || 'COD' }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Địa chỉ giao hàng</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedOrder.shippingAddress || 'Chưa có' }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Số điện thoại</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedOrder.shippingPhone }}</p>
            </div>
          </div>

          <!-- Order Items -->
          <div>
            <h4 class="mb-3 text-sm font-semibold text-gray-900 dark:text-white">Sản phẩm ({{ selectedOrder.items?.length || 0 }})</h4>
            <div v-if="selectedOrder.items && selectedOrder.items.length > 0" class="space-y-3">
              <div
                v-for="item in selectedOrder.items"
                :key="item.id"
                class="flex items-center space-x-4 rounded-lg border border-gray-200 p-3 dark:border-gray-700"
              >
                <img
                  v-if="item.productImage"
                  :src="item.productImage"
                  :alt="item.productName"
                  class="h-16 w-16 rounded object-cover"
                />
                <div
                  v-else
                  class="flex h-16 w-16 items-center justify-center rounded bg-gray-100 text-xs font-medium text-gray-500 dark:bg-gray-800 dark:text-gray-400"
                >
                  No Image
                </div>
                <div class="flex-1">
                  <p class="font-medium text-gray-900 dark:text-white">{{ item.productName }}</p>
                  <p class="text-sm text-gray-600 dark:text-gray-400">
                    Số lượng: {{ item.quantity }} | Đơn giá: {{ formatPrice(item.price) }}
                  </p>
                </div>
                <div class="text-right">
                  <p class="font-medium text-gray-900 dark:text-white">{{ formatPrice(item.subtotal) }}</p>
                  <p class="text-xs text-gray-500 dark:text-gray-400">Thành tiền</p>
                </div>
              </div>
            </div>
            <div v-else class="rounded-lg border border-gray-200 p-4 text-center dark:border-gray-700">
              <p class="text-sm text-gray-500 dark:text-gray-400">Chưa có sản phẩm trong đơn hàng</p>
            </div>
          </div>

          <!-- Order Summary -->
          <div class="border-t border-gray-200 pt-4 dark:border-gray-700">
            <div class="space-y-2">
              <div class="flex justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">Tạm tính:</span>
                <span class="text-gray-900 dark:text-white">{{ formatPrice(selectedOrder.total) }}</span>
              </div>
              <div class="flex justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">Phí vận chuyển:</span>
                <span class="text-gray-900 dark:text-white">{{ formatPrice(selectedOrder.shippingFee) }}</span>
              </div>
              <div v-if="selectedOrder.discount > 0" class="flex justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">Giảm giá:</span>
                <span class="text-green-600 dark:text-green-400">-{{ formatPrice(selectedOrder.discount) }}</span>
              </div>
              <div class="flex justify-between border-t border-gray-200 pt-2 text-base font-semibold dark:border-gray-700">
                <span class="text-gray-900 dark:text-white">Tổng cộng:</span>
                <span class="text-gray-900 dark:text-white">{{ formatPrice(selectedOrder.total + selectedOrder.shippingFee - selectedOrder.discount) }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Update Status Modal -->
    <div
      v-if="showStatusUpdateModal && editingOrder"
      class="fixed inset-0 z-[99999] flex items-center justify-center p-4"
      @click.self="closeStatusModal"
    >
      <div class="fixed inset-0 bg-black/30 transition-opacity" @click="closeStatusModal"></div>
      <div class="relative w-full max-w-md rounded-2xl border border-gray-200 bg-white p-6 dark:border-gray-800 dark:bg-gray-900">
        <div class="mb-4 flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Cập nhật trạng thái đơn hàng</h3>
          <button
            @click="closeStatusModal"
            class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
          >
            <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
            </svg>
          </button>
        </div>

        <div class="space-y-4">
          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Mã đơn hàng
            </label>
            <p class="text-sm text-gray-900 dark:text-white">{{ editingOrder.orderNumber }}</p>
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Trạng thái hiện tại
            </label>
            <p class="text-sm">
              <span :class="['inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium', getStatusClass(editingOrder.status)]">
                {{ getStatusLabel(editingOrder.status) }}
              </span>
            </p>
          </div>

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
              <option value="SHIPPED">Đã giao hàng</option>
              <option value="DELIVERED">Đã nhận hàng</option>
              <option value="CANCELLED">Đã hủy</option>
            </select>
          </div>

          <div class="flex justify-end space-x-3 pt-4">
            <button
              type="button"
              @click="closeStatusModal"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Hủy
            </button>
            <button
              @click="handleUpdateStatus"
              :disabled="isUpdating || newStatus === editingOrder.status"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {{ isUpdating ? 'Đang cập nhật...' : 'Cập nhật' }}
            </button>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, onMounted, watch } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import { useToast, useFormatPrice } from '@/composables'
import { orderService } from '@/services'
import type { Order } from '@/types'

const toast = useToast()
const formatPrice = useFormatPrice()

const isLoading = ref(false)
const isUpdating = ref(false)
const orders = ref<Order[]>([])
const searchKeyword = ref('')
const selectedStatus = ref('')
const currentPage = ref(0)
const totalPages = ref(0)
const totalElements = ref(0)
const selectedOrder = ref<Order | null>(null)
const showStatusUpdateModal = ref(false)
const editingOrder = ref<Order | null>(null)
const newStatus = ref('')

const loadOrders = async () => {
  isLoading.value = true
  try {
    const result = await orderService.getAllOrders(
      currentPage.value,
      20,
      selectedStatus.value || undefined,
      searchKeyword.value || undefined
    )
    orders.value = result.content
    totalPages.value = result.totalPages
    totalElements.value = result.totalElements
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải danh sách đơn hàng')
    orders.value = []
  } finally {
    isLoading.value = false
  }
}

const viewOrder = async (order: Order) => {
  try {
    selectedOrder.value = await orderService.getOrderById(order.id)
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải chi tiết đơn hàng')
  }
}

const showStatusModal = (order: Order) => {
  editingOrder.value = order
  newStatus.value = order.status
  showStatusUpdateModal.value = true
}

const closeStatusModal = () => {
  showStatusUpdateModal.value = false
  editingOrder.value = null
  newStatus.value = ''
}

const handleUpdateStatus = async () => {
  if (!editingOrder.value || !newStatus.value) return
  if (newStatus.value === editingOrder.value.status) {
    toast.warning('Trạng thái không thay đổi')
    return
  }

  isUpdating.value = true
  try {
    await orderService.updateOrderStatus(editingOrder.value.id, newStatus.value)
    toast.success('Cập nhật trạng thái đơn hàng thành công')
    closeStatusModal()
    await loadOrders()
  } catch (error: any) {
    toast.error(error.message || 'Không thể cập nhật trạng thái đơn hàng')
  } finally {
    isUpdating.value = false
  }
}

const goToPage = (page: number) => {
  if (page >= 0 && page < totalPages.value) {
    currentPage.value = page
    loadOrders()
  }
}

const getStatusLabel = (status: string) => {
  const labels: Record<string, string> = {
    PENDING: 'Chờ xử lý',
    PROCESSING: 'Đang xử lý',
    SHIPPED: 'Đã giao hàng',
    DELIVERED: 'Đã nhận hàng',
    CANCELLED: 'Đã hủy'
  }
  return labels[status] || status
}

const getStatusClass = (status: string) => {
  const classes: Record<string, string> = {
    PENDING: 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400',
    PROCESSING: 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400',
    SHIPPED: 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-400',
    DELIVERED: 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400',
    CANCELLED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400'
  }
  return classes[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-800 dark:text-gray-300'
}

const formatDate = (dateString?: string) => {
  if (!dateString) return 'Chưa có'
  const date = new Date(dateString)
  return date.toLocaleDateString('vi-VN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

watch([searchKeyword, selectedStatus], () => {
  currentPage.value = 0
  loadOrders()
})

onMounted(() => {
  loadOrders()
})
</script>
