<template>
  <AdminLayout>
    <PageBreadcrumb :pageTitle="currentPageTitle" />
    
    <div class="grid grid-cols-1 lg:grid-cols-4 gap-6">
      <!-- Sidebar -->
      <div class="lg:col-span-1">
        <!-- Profile Card -->
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03] mb-6">
          <div class="text-center">
            <!-- Avatar -->
            <div class="relative inline-block mb-4">
              <div v-if="userData?.avatarUrl" class="w-24 h-24 rounded-full overflow-hidden border-4 border-white dark:border-gray-800 shadow-lg">
                <img :src="userData.avatarUrl" :alt="userData.name" class="w-full h-full object-cover" />
              </div>
              <div v-else class="w-24 h-24 rounded-full bg-gradient-to-br from-blue-500 to-purple-600 flex items-center justify-center text-white text-3xl font-bold border-4 border-white dark:border-gray-800 shadow-lg">
                {{ userInitials }}
              </div>
              <button 
                @click="showAvatarUpload = true"
                class="absolute -bottom-2 -right-2 w-8 h-8 bg-blue-600 hover:bg-blue-700 text-white rounded-full flex items-center justify-center shadow-lg transition-colors duration-200"
                title="Đổi avatar"
              >
                <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.232 5.232l3.536 3.536m-2.036-5.036a2.5 2.5 0 113.536 3.536L6.5 21.036H3v-3.572L16.732 3.732z"></path>
                </svg>
              </button>
            </div>
            
            <!-- User Info -->
            <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-1">{{ userData?.name || 'Người dùng' }}</h3>
            <p class="text-gray-600 dark:text-gray-400 mb-4">{{ userData?.email || '' }}</p>
            <div v-if="userData?.role" class="inline-flex items-center px-3 py-1 rounded-full text-xs font-medium" :class="getRoleBadgeClass(userData.role)">
              {{ getRoleText(userData.role) }}
            </div>
          </div>
        </div>

        <!-- Navigation Tabs -->
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <nav class="space-y-2">
            <button
              v-for="tab in tabs"
              :key="tab.id"
              @click="activeTab = tab.id"
              :class="[
                'w-full flex items-center px-3 py-2 text-sm font-medium rounded-lg transition-colors duration-200',
                activeTab === tab.id
                  ? 'bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300'
                  : 'text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800'
              ]"
            >
              <component :is="tab.icon" class="w-5 h-5 mr-3" />
              {{ tab.name }}
            </button>
          </nav>
        </div>
      </div>

      <!-- Main Content -->
      <div class="lg:col-span-3">
        <!-- Personal Information Tab -->
        <div v-if="activeTab === 'personal'" class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
            <div class="flex items-center justify-between">
              <div>
                <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Thông tin cá nhân</h2>
                <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">Quản lý thông tin cá nhân và tài khoản của bạn</p>
              </div>
              <button 
                @click="editMode = !editMode" 
                :class="[
                  'px-4 py-2 text-sm font-medium rounded-lg transition-colors',
                  editMode 
                    ? 'bg-gray-200 dark:bg-gray-700 text-gray-700 dark:text-gray-300'
                    : 'bg-blue-600 hover:bg-blue-700 text-white'
                ]"
              >
                {{ editMode ? 'Hủy' : 'Chỉnh sửa' }}
              </button>
            </div>
          </div>
          
          <div class="p-6">
            <form @submit.prevent="updateProfile" class="space-y-6">
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ và tên</label>
                <input 
                  v-model="profileForm.name" 
                  :disabled="!editMode"
                  placeholder="Nhập họ và tên"
                  class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                />
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Email</label>
                <input 
                  v-model="profileForm.email" 
                  type="email"
                  :disabled="true"
                  placeholder="Nhập email"
                  class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-gray-100 dark:bg-gray-700 text-gray-900 dark:text-white cursor-not-allowed"
                />
                <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">Email không thể thay đổi</p>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Số điện thoại</label>
                <input 
                  v-model="profileForm.phone" 
                  type="tel"
                  :disabled="!editMode"
                  placeholder="Nhập số điện thoại"
                  class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                />
              </div>
              
              <div v-if="editMode" class="flex justify-end space-x-3">
                <button 
                  type="button" 
                  @click="editMode = false"
                  class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg text-gray-700 dark:text-gray-300 hover:bg-gray-50 dark:hover:bg-gray-800 transition-colors"
                >
                  Hủy
                </button>
                <button 
                  type="submit"
                  class="px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors"
                >
                  Lưu thay đổi
                </button>
              </div>
            </form>
          </div>
        </div>

        <!-- Settings Tab -->
        <div v-if="activeTab === 'settings'" class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
            <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Cài đặt</h2>
          </div>
          
          <div class="p-6 space-y-6">
            <!-- Change Password -->
            <div>
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Đổi mật khẩu</h3>
              <form @submit.prevent="changePassword" class="space-y-4">
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Mật khẩu hiện tại</label>
                  <input 
                    v-model="passwordForm.currentPassword" 
                    type="password"
                    placeholder="Nhập mật khẩu hiện tại"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
                  />
                </div>
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Mật khẩu mới</label>
                  <input 
                    v-model="passwordForm.newPassword" 
                    type="password"
                    placeholder="Nhập mật khẩu mới"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
                  />
                </div>
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Xác nhận mật khẩu mới</label>
                  <input 
                    v-model="passwordForm.confirmPassword" 
                    type="password"
                    placeholder="Nhập lại mật khẩu mới"
                    class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
                  />
                </div>
                <div class="flex justify-end">
                  <button 
                    type="submit"
                    class="px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors"
                  >
                    Đổi mật khẩu
                  </button>
                </div>
              </form>
            </div>

            <!-- Logout -->
            <div class="border-t border-gray-200 dark:border-gray-800 pt-6">
              <button 
                @click="handleLogout"
                class="w-full px-4 py-2 bg-red-600 hover:bg-red-700 text-white rounded-lg transition-colors"
              >
                Đăng xuất
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Avatar Upload Modal -->
    <div v-if="showAvatarUpload" class="fixed inset-0 bg-black/50 dark:bg-black/70 flex items-center justify-center z-[99999]" @click="showAvatarUpload = false">
      <div class="rounded-2xl border border-gray-200 bg-white dark:bg-gray-800 w-96 max-w-full mx-4 p-6" @click.stop>
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Đổi ảnh đại diện</h3>
        
        <div class="mb-6">
          <div v-if="avatarPreview" class="mb-4">
            <img :src="avatarPreview" alt="Preview" class="w-32 h-32 rounded-full object-cover mx-auto border-4 border-gray-200 dark:border-gray-700" />
          </div>
          <div v-else-if="userData?.avatarUrl" class="mb-4">
            <img :src="userData.avatarUrl" alt="Current" class="w-32 h-32 rounded-full object-cover mx-auto border-4 border-gray-200 dark:border-gray-700" />
          </div>
          <div v-else class="mb-4">
            <div class="w-32 h-32 rounded-full bg-gradient-to-br from-blue-500 to-purple-600 flex items-center justify-center text-white text-4xl font-bold mx-auto border-4 border-gray-200 dark:border-gray-700">
              {{ userInitials }}
            </div>
          </div>
          
          <label class="block">
            <input
              type="file"
              ref="avatarInput"
              @change="handleAvatarSelect"
              accept="image/*"
              class="hidden"
            />
            <div class="w-full px-4 py-3 border-2 border-dashed border-gray-300 dark:border-gray-600 rounded-lg text-center cursor-pointer hover:border-blue-500 dark:hover:border-blue-400 transition-colors">
              <svg class="w-8 h-8 text-gray-400 dark:text-gray-500 mx-auto mb-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"></path>
              </svg>
              <p class="text-sm text-gray-600 dark:text-gray-400">Chọn ảnh đại diện</p>
              <p class="text-xs text-gray-500 dark:text-gray-500 mt-1">JPG, PNG (tối đa 5MB)</p>
            </div>
          </label>
        </div>
        
        <div class="flex justify-end space-x-3">
          <button 
            @click="showAvatarUpload = false"
            class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg text-gray-700 dark:text-gray-300 hover:bg-gray-50 dark:hover:bg-gray-800 transition-colors"
          >
            Hủy
          </button>
          <button 
            @click="uploadAvatar" 
            :disabled="!selectedAvatarFile || isUploadingAvatar"
            class="px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {{ isUploadingAvatar ? 'Đang tải...' : 'Lưu' }}
          </button>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import PageBreadcrumb from '@/components/common/PageBreadcrumb.vue'
import { useToast } from '@/composables'
import { authService, userService } from '@/services'
import type { User } from '@/types'
import { UserCircleIcon } from '@/icons'

const router = useRouter()
const toast = useToast()

const currentPageTitle = ref('Hồ sơ')
const activeTab = ref('personal')
const editMode = ref(false)

const userData = ref<User | null>(null)

// Avatar upload
const showAvatarUpload = ref(false)
const selectedAvatarFile = ref<File | null>(null)
const avatarPreview = ref<string | null>(null)
const avatarInput = ref<HTMLInputElement | null>(null)
const isUploadingAvatar = ref(false)

const profileForm = ref({
  name: '',
  email: '',
  phone: ''
})

const passwordForm = ref({
  currentPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const tabs = [
  { id: 'personal', name: 'Thông tin cá nhân', icon: UserCircleIcon },
  { id: 'settings', name: 'Cài đặt', icon: 'svg' }
]

const userInitials = computed(() => {
  if (!userData.value?.name) return 'A'
  const names = userData.value.name.split(' ')
  if (names.length >= 2) {
    return (names[0][0] + names[names.length - 1][0]).toUpperCase()
  }
  return userData.value.name[0].toUpperCase()
})

const getRoleBadgeClass = (role: string) => {
  switch (role) {
    case 'ADMIN':
      return 'bg-red-100 dark:bg-red-900 text-red-700 dark:text-red-300'
    case 'EMPLOYEE':
      return 'bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300'
    default:
      return 'bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300'
  }
}

const getRoleText = (role: string) => {
  switch (role) {
    case 'ADMIN':
      return 'Quản trị viên'
    case 'EMPLOYEE':
      return 'Nhân viên'
    default:
      return 'Khách hàng'
  }
}

const loadUserData = async () => {
  try {
    const user = await userService.getCurrentUser()
    if (!user) {
      toast.error('Không tìm thấy thông tin người dùng')
      return
    }
    
    userData.value = user
    profileForm.value = {
      name: user.name || '',
      email: user.email || '',
      phone: user.phone || ''
    }
  } catch (error: any) {
    console.error('Error loading user data:', error)
    toast.error(error.message || 'Không thể tải thông tin người dùng')
  }
}

const updateProfile = async () => {
  try {
    const updatedUser = await userService.updateProfile({
      name: profileForm.value.name,
      phone: profileForm.value.phone
    })
    
    userData.value = updatedUser
    const token = authService.getToken()
    if (token) {
      authService.saveAuthData(token, updatedUser)
    }
    toast.success('Cập nhật thông tin thành công!')
    editMode.value = false
  } catch (error: any) {
    toast.error(error.message || 'Cập nhật thông tin thất bại')
  }
}

const changePassword = async () => {
  if (passwordForm.value.newPassword !== passwordForm.value.confirmPassword) {
    toast.error('Mật khẩu mới và xác nhận mật khẩu không khớp!')
    return
  }
  
  try {
    await userService.changePassword({
      currentPassword: passwordForm.value.currentPassword,
      newPassword: passwordForm.value.newPassword
    })
    toast.success('Đổi mật khẩu thành công!')
    passwordForm.value = {
      currentPassword: '',
      newPassword: '',
      confirmPassword: ''
    }
  } catch (error: any) {
    toast.error(error.message || 'Đổi mật khẩu thất bại')
  }
}

const handleAvatarSelect = (event: Event) => {
  const target = event.target as HTMLInputElement
  const file = target.files?.[0]
  
  if (file) {
    if (file.size > 5 * 1024 * 1024) {
      toast.error('Kích thước file không được vượt quá 5MB')
      return
    }
    
    if (!file.type.startsWith('image/')) {
      toast.error('File phải là hình ảnh')
      return
    }
    
    selectedAvatarFile.value = file
    const reader = new FileReader()
    reader.onload = (e) => {
      avatarPreview.value = e.target?.result as string
    }
    reader.readAsDataURL(file)
  }
}

const uploadAvatar = async () => {
  if (!selectedAvatarFile.value) return
  
  try {
    isUploadingAvatar.value = true
    const formData = new FormData()
    formData.append('file', selectedAvatarFile.value)
    
    const response = await fetch(`${import.meta.env.VITE_API_URL}/api/upload/avatar`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${authService.getToken()}`
      },
      body: formData
    })
    
    if (!response.ok) {
      const error = await response.json()
      throw new Error(error.message || 'Upload thất bại')
    }
    
    const result = await response.json()
    if (result.success && result.data) {
      userData.value = { ...userData.value!, avatarUrl: result.data.url }
      const token = authService.getToken()
      if (token) {
        authService.saveAuthData(token, userData.value)
      }
      toast.success('Cập nhật ảnh đại diện thành công!')
      showAvatarUpload.value = false
      selectedAvatarFile.value = null
      avatarPreview.value = null
    } else {
      throw new Error('Upload thất bại')
    }
  } catch (error: any) {
    console.error('Error uploading avatar:', error)
    toast.error(error.message || 'Upload ảnh đại diện thất bại')
  } finally {
    isUploadingAvatar.value = false
  }
}

const handleLogout = () => {
  authService.logout()
  router.push('/app/login')
}

onMounted(() => {
  loadUserData()
})
</script>

