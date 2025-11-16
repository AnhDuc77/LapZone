<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex items-center justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Quản lý thông báo</h2>
        <button
          @click="showCreateModal = true"
          class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
        >
          + Tạo thông báo
        </button>
      </div>

      <!-- Notifications List -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <!-- Loading State -->
        <div v-if="isLoading" class="text-center py-20">
          <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải thông báo...</p>
        </div>

        <!-- Notifications Table -->
        <div v-else class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-200 dark:border-gray-700">
                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 dark:text-gray-300">Tiêu đề</th>
                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 dark:text-gray-300">Loại</th>
                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 dark:text-gray-300">Phạm vi</th>
                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 dark:text-gray-300">Ngày tạo</th>
                <th class="px-4 py-3 text-right text-sm font-medium text-gray-700 dark:text-gray-300">Thao tác</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-200 dark:divide-gray-700">
              <tr v-for="notification in notifications" :key="notification.id" class="hover:bg-gray-50 dark:hover:bg-gray-800/50">
                <td class="px-4 py-3">
                  <div class="font-medium text-gray-900 dark:text-white">{{ notification.title }}</div>
                  <div class="text-sm text-gray-600 dark:text-gray-400 mt-1">{{ notification.message }}</div>
                </td>
                <td class="px-4 py-3">
                  <span class="inline-flex px-2 py-1 text-xs font-medium rounded-full bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300">
                    {{ notification.type }}
                  </span>
                </td>
                <td class="px-4 py-3">
                  <span v-if="notification.isGlobal" class="inline-flex px-2 py-1 text-xs font-medium rounded-full bg-purple-100 dark:bg-purple-900 text-purple-700 dark:text-purple-300">
                    Toàn bộ người dùng
                  </span>
                  <span v-else class="inline-flex px-2 py-1 text-xs font-medium rounded-full bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300">
                    Người dùng cụ thể
                  </span>
                </td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">
                  {{ formatDate(notification.createdAt) }}
                </td>
                <td class="px-4 py-3 text-right">
                  <button
                    @click="viewNotification(notification)"
                    class="text-blue-600 hover:text-blue-700 dark:text-blue-400 dark:hover:text-blue-300 text-sm font-medium"
                  >
                    Xem chi tiết
                  </button>
                </td>
              </tr>
            </tbody>
          </table>

          <!-- Empty State -->
          <div v-if="notifications.length === 0" class="text-center py-20">
            <p class="text-gray-600 dark:text-gray-400">Chưa có thông báo nào</p>
          </div>
        </div>
      </div>

      <!-- Create Notification Modal -->
      <div v-if="showCreateModal" class="fixed inset-0 z-[99999] flex items-center justify-center p-4 overflow-y-auto" @click.self="closeCreateModal">
        <div class="fixed inset-0 bg-black/30 transition-opacity" @click="closeCreateModal"></div>
        
        <div class="relative bg-white dark:bg-gray-800 rounded-lg text-left overflow-hidden shadow-xl transform transition-all max-w-2xl w-full my-auto">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-700 flex items-center justify-between">
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white">Tạo thông báo mới</h3>
              <button @click="closeCreateModal" class="text-gray-400 hover:text-gray-500 dark:hover:text-gray-300">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                </svg>
              </button>
            </div>
            
            <form @submit.prevent="handleCreateNotification" class="px-6 py-4">
              <div class="space-y-4">
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                    Loại thông báo <span class="text-red-500">*</span>
                  </label>
                  <select
                    v-model="notificationForm.type"
                    required
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  >
                    <option value="">-- Chọn loại --</option>
                    <option value="ORDER">Đơn hàng</option>
                    <option value="PROMOTION">Khuyến mãi</option>
                    <option value="SYSTEM">Hệ thống</option>
                    <option value="ANNOUNCEMENT">Thông báo</option>
                  </select>
                </div>

                <div>
                  <label class="flex items-center space-x-2 cursor-pointer">
                    <input 
                      type="checkbox" 
                      v-model="notificationForm.isGlobal"
                      class="w-4 h-4 text-blue-600 rounded focus:ring-blue-500"
                    />
                    <span class="text-sm font-medium text-gray-700 dark:text-gray-300">Gửi cho toàn bộ người dùng</span>
                  </label>
                </div>

                <div v-if="!notificationForm.isGlobal">
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                    Người dùng (để trống nếu gửi cho tất cả)
                  </label>
                  <input
                    v-model.number="notificationForm.userId"
                    type="number"
                    placeholder="ID người dùng (tùy chọn)"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  />
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                    Tiêu đề <span class="text-red-500">*</span>
                  </label>
                  <input
                    v-model="notificationForm.title"
                    type="text"
                    required
                    placeholder="Nhập tiêu đề thông báo"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  />
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                    Nội dung <span class="text-red-500">*</span>
                  </label>
                  <textarea
                    v-model="notificationForm.message"
                    required
                    rows="4"
                    placeholder="Nhập nội dung thông báo"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  ></textarea>
                </div>

                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                    Link hành động (tùy chọn)
                  </label>
                  <input
                    v-model="notificationForm.actionUrl"
                    type="text"
                    placeholder="/app/products hoặc /admin/orders"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  />
                </div>
              </div>

              <div class="flex justify-end space-x-3 pt-6 border-t border-gray-200 dark:border-gray-700 mt-6">
                <button
                  type="button"
                  @click="closeCreateModal"
                  class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
                >
                  Hủy
                </button>
                <button
                  type="submit"
                  :disabled="isCreating"
                  class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  {{ isCreating ? 'Đang tạo...' : 'Tạo thông báo' }}
                </button>
              </div>
            </form>
          </div>
        </div>

      <!-- View Notification Modal -->
      <div v-if="selectedNotification" class="fixed inset-0 z-[99999] flex items-center justify-center p-4 overflow-y-auto" @click.self="closeViewModal">
        <div class="fixed inset-0 bg-black/30 transition-opacity" @click="closeViewModal"></div>
        
        <div class="relative bg-white dark:bg-gray-800 rounded-lg text-left overflow-hidden shadow-xl transform transition-all max-w-2xl w-full my-auto">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-700 flex items-center justify-between">
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white">Chi tiết thông báo</h3>
              <button @click="closeViewModal" class="text-gray-400 hover:text-gray-500 dark:hover:text-gray-300">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                </svg>
              </button>
            </div>
            
            <div class="px-6 py-4">
              <div class="space-y-4">
                <div>
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Tiêu đề</label>
                  <p class="text-gray-900 dark:text-white font-medium">{{ selectedNotification.title }}</p>
                </div>
                <div>
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Nội dung</label>
                  <p class="text-gray-900 dark:text-white">{{ selectedNotification.message }}</p>
                </div>
                <div>
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Loại</label>
                  <p class="text-gray-900 dark:text-white">{{ selectedNotification.type }}</p>
                </div>
                <div>
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Phạm vi</label>
                  <p class="text-gray-900 dark:text-white">{{ selectedNotification.isGlobal ? 'Toàn bộ người dùng' : 'Người dùng cụ thể' }}</p>
                </div>
                <div v-if="selectedNotification.actionUrl">
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Link hành động</label>
                  <p class="text-gray-900 dark:text-white">{{ selectedNotification.actionUrl }}</p>
                </div>
                <div>
                  <label class="text-sm font-medium text-gray-500 dark:text-gray-400">Ngày tạo</label>
                  <p class="text-gray-900 dark:text-white">{{ formatDate(selectedNotification.createdAt) }}</p>
                </div>
              </div>
            </div>
            
            <div class="px-6 py-4 border-t border-gray-200 dark:border-gray-700 flex justify-end">
              <button
                @click="closeViewModal"
                class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
              >
                Đóng
              </button>
            </div>
          </div>
        </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import { useToast } from '@/composables'
import { notificationService } from '@/services'
import type { Notification, CreateNotificationRequest } from '@/services'

const toast = useToast()

const isLoading = ref(false)
const isCreating = ref(false)
const showCreateModal = ref(false)
const selectedNotification = ref<Notification | null>(null)
const notifications = ref<Notification[]>([])

const notificationForm = ref<CreateNotificationRequest>({
  type: '',
  title: '',
  message: '',
  actionUrl: '',
  isGlobal: false,
  userId: undefined
})

const loadNotifications = async () => {
  isLoading.value = true
  try {
    // Load all notifications for admin view (grouped to avoid duplicates)
    const response = await notificationService.getUserNotifications(0, 100, true)
    notifications.value = response.content || []
  } catch (error: any) {
    console.error('Error loading notifications:', error)
    toast.error(error.message || 'Không thể tải danh sách thông báo')
  } finally {
    isLoading.value = false
  }
}

const handleCreateNotification = async () => {
  if (!notificationForm.value.title || !notificationForm.value.message || !notificationForm.value.type) {
    toast.error('Vui lòng điền đầy đủ thông tin')
    return
  }

  isCreating.value = true
  try {
    const result = await notificationService.createNotification(notificationForm.value)
    // Global notification returns null, which is expected
    if (result || notificationForm.value.isGlobal) {
      toast.success(notificationForm.value.isGlobal ? 'Đã tạo thông báo cho toàn bộ người dùng' : 'Đã tạo thông báo thành công')
      closeCreateModal()
      await loadNotifications()
    } else {
      throw new Error('Không thể tạo thông báo')
    }
  } catch (error: any) {
    console.error('Error creating notification:', error)
    toast.error(error.message || 'Không thể tạo thông báo')
  } finally {
    isCreating.value = false
  }
}

const viewNotification = (notification: Notification) => {
  selectedNotification.value = notification
}

const closeCreateModal = () => {
  showCreateModal.value = false
  notificationForm.value = {
    type: '',
    title: '',
    message: '',
    actionUrl: '',
    isGlobal: false,
    userId: undefined
  }
}

const closeViewModal = () => {
  selectedNotification.value = null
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

onMounted(async () => {
  await loadNotifications()
})
</script>

