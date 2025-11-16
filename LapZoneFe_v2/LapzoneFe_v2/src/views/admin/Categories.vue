<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex items-center justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Quản lý danh mục</h2>
        <button
          @click="showCreateModal = true"
          class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
        >
          + Thêm danh mục
        </button>
      </div>

      <!-- Categories Table -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <!-- Search -->
        <div class="mb-6">
          <input
            v-model="searchKeyword"
            type="text"
            placeholder="Tìm kiếm theo tên..."
            class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
          />
        </div>

        <!-- Loading State -->
        <div v-if="isLoading" class="text-center py-20">
          <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          <p class="mt-4 text-gray-600 dark:text-gray-400">Đang tải danh sách danh mục...</p>
        </div>

        <!-- Categories Table -->
        <div v-else class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-200 dark:border-gray-700">
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">ID</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Hình ảnh</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Tên</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Mô tả</th>
                <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Ngày tạo</th>
                <th class="px-4 py-3 text-right text-sm font-semibold text-gray-900 dark:text-white">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <tr
                v-for="category in filteredCategories"
                :key="category.id"
                class="border-b border-gray-100 dark:border-gray-800 hover:bg-gray-50 dark:hover:bg-gray-800/50"
              >
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">{{ category.id }}</td>
                <td class="px-4 py-3">
                  <img
                    v-if="category.image"
                    :src="category.image"
                    :alt="category.name"
                    class="h-12 w-12 rounded object-cover"
                  />
                  <div
                    v-else
                    class="flex h-12 w-12 items-center justify-center rounded bg-gray-100 text-xs font-medium text-gray-500 dark:bg-gray-800 dark:text-gray-400"
                  >
                    No Image
                  </div>
                </td>
                <td class="px-4 py-3 font-medium text-gray-900 dark:text-white">{{ category.name }}</td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">
                  {{ category.description || 'Chưa có' }}
                </td>
                <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">
                  {{ formatDate(category.createdAt) }}
                </td>
                <td class="px-4 py-3 text-right">
                  <div class="flex items-center justify-end space-x-2">
                    <button
                      @click="editCategory(category)"
                      class="rounded-lg px-3 py-1.5 text-sm text-blue-600 hover:bg-blue-50 dark:text-blue-400 dark:hover:bg-blue-900/20"
                    >
                      Sửa
                    </button>
                    <button
                      @click="handleDeleteCategory(category)"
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
          <div v-if="filteredCategories.length === 0" class="py-16 text-center">
            <p class="text-gray-500 dark:text-gray-400">Không tìm thấy danh mục nào</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Create/Edit Modal -->
    <div
      v-if="showCreateModal || showEditModal"
      class="fixed inset-0 z-[99999] flex items-center justify-center bg-black/30"
      @click.self="closeModal"
    >
      <div class="w-full max-w-md rounded-2xl border border-gray-200 bg-white p-6 dark:border-gray-800 dark:bg-gray-900">
        <div class="mb-4 flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
            {{ showEditModal ? 'Chỉnh sửa danh mục' : 'Thêm danh mục mới' }}
          </h3>
          <button
            @click="closeModal"
            class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
          >
            <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
            </svg>
          </button>
        </div>

        <form @submit.prevent="handleSubmit" class="space-y-4">
          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Tên danh mục <span class="text-red-500">*</span>
            </label>
            <input
              v-model="form.name"
              type="text"
              required
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="Tên danh mục"
            />
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Mô tả
            </label>
            <textarea
              v-model="form.description"
              rows="3"
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="Mô tả danh mục"
            ></textarea>
          </div>

          <div>
            <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
              Hình ảnh URL
            </label>
            <input
              v-model="form.image"
              type="url"
              class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
              placeholder="https://example.com/image.png"
            />
          </div>

          <div class="flex justify-end space-x-3 pt-4">
            <button
              type="button"
              @click="closeModal"
              class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
            >
              Hủy
            </button>
            <button
              type="submit"
              :disabled="isSubmitting"
              class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {{ isSubmitting ? 'Đang lưu...' : (showEditModal ? 'Cập nhật' : 'Tạo mới') }}
            </button>
          </div>
        </form>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import { useToast, useConfirm } from '@/composables'
import { categoryService } from '@/services'
import type { Category } from '@/types'

const toast = useToast()
const confirm = useConfirm()

const isLoading = ref(false)
const isSubmitting = ref(false)
const categories = ref<Category[]>([])
const searchKeyword = ref('')
const showCreateModal = ref(false)
const showEditModal = ref(false)
const editingCategory = ref<Category | null>(null)

const form = ref({
  name: '',
  description: '',
  image: ''
})

const filteredCategories = computed(() => {
  if (!searchKeyword.value) return categories.value
  const keyword = searchKeyword.value.toLowerCase()
  return categories.value.filter(category => category.name.toLowerCase().includes(keyword))
})

const loadCategories = async () => {
  isLoading.value = true
  try {
    categories.value = await categoryService.getAllCategories()
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải danh sách danh mục')
    categories.value = []
  } finally {
    isLoading.value = false
  }
}

const editCategory = (category: Category) => {
  editingCategory.value = category
  form.value = {
    name: category.name,
    description: category.description || '',
    image: category.image || ''
  }
  showEditModal.value = true
}

const handleSubmit = async () => {
  if (!form.value.name) {
    toast.error('Vui lòng nhập tên danh mục')
    return
  }

  isSubmitting.value = true
  try {
    if (showEditModal.value && editingCategory.value) {
      await categoryService.updateCategory(editingCategory.value.id, form.value)
      toast.success('Cập nhật danh mục thành công')
    } else {
      await categoryService.createCategory(form.value)
      toast.success('Tạo danh mục thành công')
    }
    closeModal()
    await loadCategories()
  } catch (error: any) {
    toast.error(error.message || 'Không thể lưu danh mục')
  } finally {
    isSubmitting.value = false
  }
}

const handleDeleteCategory = async (category: Category) => {
  const confirmed = await confirm.confirm({
    title: 'Xác nhận xóa',
    message: `Bạn có chắc chắn muốn xóa danh mục "${category.name}"?`,
    type: 'danger'
  })

  if (!confirmed) return

  try {
    await categoryService.deleteCategory(category.id)
    toast.success('Xóa danh mục thành công')
    await loadCategories()
  } catch (error: any) {
    toast.error(error.message || 'Không thể xóa danh mục')
  }
}

const closeModal = () => {
  showCreateModal.value = false
  showEditModal.value = false
  editingCategory.value = null
  form.value = { name: '', description: '', image: '' }
}

const formatDate = (dateString?: string) => {
  if (!dateString) return 'Chưa có'
  const date = new Date(dateString)
  return date.toLocaleDateString('vi-VN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  })
}

onMounted(() => {
  loadCategories()
})
</script>
