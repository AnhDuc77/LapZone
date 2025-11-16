<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex items-center justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Quản lý người dùng</h2>
        <button
          @click="showCreateModal = true"
          class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
        >
          + Thêm người dùng
        </button>
      </div>

      <!-- Users Table -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <!-- Search and Filter -->
        <div class="mb-6 flex flex-col gap-4 sm:flex-row sm:items-center sm:justify-between">
          <div class="flex-1">
            <input
              v-model="searchKeyword"
              type="text"
              placeholder="Tìm kiếm theo email, tên..."
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
            />
          </div>
          <div class="flex items-center gap-2">
            <select
              v-model="selectedRole"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
            >
              <option value="">Tất cả vai trò</option>
              <option value="CUSTOMER">Khách hàng</option>
              <option value="EMPLOYEE">Nhân viên</option>
              <option value="ADMIN">Quản trị viên</option>
            </select>
          </div>
        </div>

        <!-- Loading State -->
        <div v-if="isLoading" class="text-center py-20">
          <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải danh sách người dùng...</p>
        </div>

        <!-- Users Table -->
        <div v-else class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-200 dark:border-gray-700">
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">ID</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Thông tin</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Email</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Vai trò</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Trạng thái</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Ngày tạo</th>
                <th class="px-4 py-3 text-right text-sm font-semibold text-gray-900 dark:text-white">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <tr
                v-for="user in filteredUsers"
                :key="user.id"
                class="border-b border-gray-100 dark:border-gray-800 hover:bg-gray-50 dark:hover:bg-gray-800/50"
              >
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">{{ user.id }}</td>
                <td class="px-4 py-3">
                  <div class="flex items-center space-x-3">
                    <div
                      v-if="user.avatarUrl"
                      class="h-10 w-10 rounded-full bg-cover bg-center"
                      :style="{ backgroundImage: `url(${user.avatarUrl})` }"
                    ></div>
                    <div
                      v-else
                      class="flex h-10 w-10 items-center justify-center rounded-full bg-blue-100 text-sm font-semibold text-blue-600 dark:bg-blue-900/30 dark:text-blue-400"
                    >
                      {{ getUserInitials(user.name) }}
                    </div>
                    <div>
                      <div class="font-medium text-gray-900 dark:text-white">{{ user.name }}</div>
                      <div class="text-xs text-gray-500 dark:text-gray-400">{{ user.phone || 'Chưa có' }}</div>
                    </div>
                  </div>
                </td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">{{ user.email }}</td>
                <td class="px-4 py-3">
                  <span
                    :class="[
                      'inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium',
                      user.role === 'ADMIN' ? 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-400' :
                      user.role === 'EMPLOYEE' ? 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400' :
                      'bg-gray-100 text-gray-800 dark:bg-gray-800 dark:text-gray-300'
                    ]"
                  >
                    {{ getRoleLabel(user.role) }}
                  </span>
                </td>
                <td class="px-4 py-3">
                  <span
                    :class="[
                      'inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium',
                      user.emailVerified ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400' :
                      'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400'
                    ]"
                  >
                    {{ user.emailVerified ? 'Đã xác thực' : 'Chưa xác thực' }}
                  </span>
                </td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">
                  {{ formatDate(user.createdAt) }}
                </td>
                <td class="px-4 py-3 text-right">
                  <div class="flex items-center justify-end space-x-2">
                    <button
                      @click="viewUser(user)"
                      class="rounded-lg px-3 py-1.5 text-sm text-blue-600 hover:bg-blue-50 dark:text-blue-400 dark:hover:bg-blue-900/20"
                    >
                      Xem
                    </button>
                    <button
                      @click="handleDeleteUser(user)"
                      class="rounded-lg px-3 py-1.5 text-sm text-red-600 hover:bg-red-50 dark:text-red-400 dark:hover:bg-red-900/20"
                    >
                      Xóa
                    </button>
                  </div>
                </td>
              </tr>
            </tbody>
          </table>

          <!-- Empty State -->
          <div v-if="filteredUsers.length === 0" class="py-16 text-center">
            <p class="text-gray-500 dark:text-gray-400">Không tìm thấy người dùng nào</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Create User Modal -->
    <div
      v-if="showCreateModal"
      class="fixed inset-0 z-[99999] flex items-center justify-center bg-black/30"
      @click.self="showCreateModal = false"
    >
      <div class="w-full max-w-md rounded-2xl border border-gray-200 bg-white p-6 dark:border-gray-800 dark:bg-gray-900">
        <div class="mb-4 flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Thêm người dùng mới</h3>
          <button
            @click="showCreateModal = false"
            class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
          >
            <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
            </svg>
          </button>
        </div>

        <form @submit.prevent="handleCreateUser" class="space-y-4">
          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Email <span class="text-red-500">*</span>
            </label>
            <input
              v-model="createForm.email"
              type="email"
              required
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="email@example.com"
            />
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Mật khẩu <span class="text-red-500">*</span>
            </label>
            <input
              v-model="createForm.password"
              type="password"
              required
              minlength="6"
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="Mật khẩu (tối thiểu 6 ký tự)"
            />
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Tên <span class="text-red-500">*</span>
            </label>
            <input
              v-model="createForm.name"
              type="text"
              required
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="Họ và tên"
            />
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Số điện thoại
            </label>
            <input
              v-model="createForm.phone"
              type="tel"
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="Số điện thoại"
            />
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Vai trò <span class="text-red-500">*</span>
            </label>
            <select
              v-model="createForm.role"
              required
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
            >
              <option value="">Chọn vai trò</option>
              <option value="ADMIN">Quản trị viên</option>
              <option value="EMPLOYEE">Nhân viên</option>
            </select>
          </div>

          <div class="flex justify-end space-x-3 pt-4">
            <button
              type="button"
              @click="showCreateModal = false"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Hủy
            </button>
            <button
              type="submit"
              :disabled="isCreating"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {{ isCreating ? 'Đang tạo...' : 'Tạo người dùng' }}
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- View User Modal -->
    <div
      v-if="selectedUser"
      class="fixed inset-0 z-[99999] flex items-center justify-center bg-black/30"
      @click.self="selectedUser = null"
    >
      <div class="w-full max-w-2xl rounded-2xl border border-gray-200 bg-white p-6 dark:border-gray-800 dark:bg-gray-900">
        <div class="mb-4 flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Chi tiết người dùng</h3>
          <button
            @click="selectedUser = null"
            class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
          >
            <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
            </svg>
          </button>
        </div>

        <div v-if="selectedUser" class="space-y-4">
          <div class="flex items-center space-x-4">
            <div
              v-if="selectedUser.avatarUrl"
              class="h-20 w-20 rounded-full bg-cover bg-center"
              :style="{ backgroundImage: `url(${selectedUser.avatarUrl})` }"
            ></div>
            <div
              v-else
              class="flex h-20 w-20 items-center justify-center rounded-full bg-blue-100 text-2xl font-semibold text-blue-600 dark:bg-blue-900/30 dark:text-blue-400"
            >
              {{ getUserInitials(selectedUser.name) }}
            </div>
            <div>
              <h4 class="text-xl font-semibold text-gray-900 dark:text-white">{{ selectedUser.name }}</h4>
              <p class="text-sm text-gray-600 dark:text-gray-400">{{ selectedUser.email }}</p>
            </div>
          </div>

          <div class="grid grid-cols-2 gap-4">
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">ID</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedUser.id }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Vai trò</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ getRoleLabel(selectedUser.role) }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Số điện thoại</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedUser.phone || 'Chưa có' }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Trạng thái email</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ selectedUser.emailVerified ? 'Đã xác thực' : 'Chưa xác thực' }}
              </p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Địa chỉ</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ selectedUser.address || 'Chưa có' }}</p>
            </div>
            <div>
              <label class="text-sm font-medium text-gray-700 dark:text-gray-300">Ngày tạo</label>
              <p class="mt-1 text-sm text-gray-900 dark:text-white">{{ formatDate(selectedUser.createdAt) }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import { useToast, useConfirm } from '@/composables'
import { userService } from '@/services'
import type { User } from '@/types'

const toast = useToast()
const confirm = useConfirm()

const isLoading = ref(false)
const isCreating = ref(false)
const users = ref<User[]>([])
const searchKeyword = ref('')
const selectedRole = ref('')
const showCreateModal = ref(false)
const selectedUser = ref<User | null>(null)

const createForm = ref({
  email: '',
  password: '',
  name: '',
  phone: '',
  role: ''
})

const filteredUsers = computed(() => {
  let filtered = users.value

  // Filter by search keyword
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    filtered = filtered.filter(user =>
      user.email.toLowerCase().includes(keyword) ||
      user.name.toLowerCase().includes(keyword) ||
      (user.phone && user.phone.includes(keyword))
    )
  }

  // Filter by role
  if (selectedRole.value) {
    filtered = filtered.filter(user => user.role === selectedRole.value)
  }

  return filtered
})

const loadUsers = async () => {
  isLoading.value = true
  try {
    users.value = await userService.getAllUsers()
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải danh sách người dùng')
    users.value = []
  } finally {
    isLoading.value = false
  }
}

const handleCreateUser = async () => {
  if (!createForm.value.email || !createForm.value.password || !createForm.value.name || !createForm.value.role) {
    toast.error('Vui lòng điền đầy đủ thông tin bắt buộc')
    return
  }

  if (createForm.value.role !== 'ADMIN' && createForm.value.role !== 'EMPLOYEE') {
    toast.error('Chỉ được tạo người dùng với vai trò ADMIN hoặc EMPLOYEE')
    return
  }

  isCreating.value = true
  try {
    await userService.createUser({
      email: createForm.value.email,
      password: createForm.value.password,
      name: createForm.value.name,
      phone: createForm.value.phone || undefined,
      role: createForm.value.role
    })
    
    toast.success('Tạo người dùng thành công')
    showCreateModal.value = false
    createForm.value = { email: '', password: '', name: '', phone: '', role: '' }
    await loadUsers()
  } catch (error: any) {
    toast.error(error.message || 'Không thể tạo người dùng')
  } finally {
    isCreating.value = false
  }
}

const viewUser = async (user: User) => {
  try {
    selectedUser.value = await userService.getUserById(user.id)
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải thông tin người dùng')
  }
}

const handleDeleteUser = async (user: User) => {
  const confirmed = await confirm.confirm({
    title: 'Xác nhận xóa',
    message: `Bạn có chắc chắn muốn xóa người dùng "${user.name}" (${user.email})?`,
    type: 'danger'
  })

  if (!confirmed) return

  try {
    await userService.deleteUser(user.id)
    toast.success('Xóa người dùng thành công')
    await loadUsers()
  } catch (error: any) {
    toast.error(error.message || 'Không thể xóa người dùng')
  }
}

const getRoleLabel = (role: string) => {
  switch (role) {
    case 'ADMIN':
      return 'Quản trị viên'
    case 'EMPLOYEE':
      return 'Nhân viên'
    case 'CUSTOMER':
      return 'Khách hàng'
    default:
      return role
  }
}

const getUserInitials = (name: string) => {
  if (!name) return 'U'
  const parts = name.trim().split(' ')
  if (parts.length >= 2) {
    return (parts[0][0] + parts[parts.length - 1][0]).toUpperCase()
  }
  return name.substring(0, 2).toUpperCase()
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

onMounted(() => {
  loadUsers()
})
</script>
