<template>
  <AdminLayout>
    <PageBreadcrumb :pageTitle="currentPageTitle" />
    <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
      <!-- Header -->
      <div class="mb-6 flex flex-col gap-4 sm:flex-row sm:items-center sm:justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Danh sách sản phẩm</h2>
        <button
          @click="router.push('/admin/products/new')"
          class="flex items-center gap-2 rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 transition-colors"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path>
          </svg>
          Thêm sản phẩm
        </button>
      </div>

      <!-- Search and Filters -->
      <div class="mb-6 flex flex-col gap-4 sm:flex-row">
        <div class="flex-1">
          <input
            v-model="searchKeyword"
            @keyup.enter="handleSearch"
            type="text"
            placeholder="Tìm kiếm sản phẩm..."
            class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
          />
        </div>
        <div class="flex gap-2">
          <select
            v-model="selectedBrandId"
            @change="handleFilter"
            class="rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
          >
            <option value="">Tất cả thương hiệu</option>
            <option v-for="brand in brands" :key="brand.id" :value="brand.id">{{ brand.name }}</option>
          </select>
          <button
            @click="handleSearch"
            class="rounded-lg bg-gray-100 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-200 dark:bg-gray-800 dark:text-gray-300 dark:hover:bg-gray-700"
          >
            Tìm kiếm
          </button>
          <button
            v-if="searchKeyword || selectedBrandId"
            @click="clearFilters"
            class="rounded-lg bg-gray-100 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-200 dark:bg-gray-800 dark:text-gray-300 dark:hover:bg-gray-700"
          >
            Xóa bộ lọc
          </button>
        </div>
      </div>

      <!-- Table -->
      <div class="overflow-x-auto">
        <table class="w-full">
          <thead>
            <tr class="border-b border-gray-200 dark:border-gray-700">
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">ID</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Tên sản phẩm</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Thương hiệu</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Giá</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Tồn kho</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Trạng thái bán</th>
              <th class="px-4 py-3 text-left text-sm font-semibold text-gray-900 dark:text-white">Thao tác</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="product in products" :key="product.id" class="border-b border-gray-200 dark:border-gray-700 hover:bg-gray-50 dark:hover:bg-gray-800/50">
              <td class="px-4 py-3 text-sm text-gray-900 dark:text-white">{{ product.id }}</td>
              <td class="px-4 py-3 text-sm text-gray-900 dark:text-white">{{ product.name }}</td>
              <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">{{ product.brand }}</td>
              <td class="px-4 py-3 text-sm font-semibold text-gray-900 dark:text-white">{{ formatPriceNumber(product.price) }}</td>
              <td class="px-4 py-3 text-sm text-gray-600 dark:text-gray-400">{{ product.stockQuantity }}</td>
              <td class="px-4 py-3">
                <span
                  :class="[
                    'inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium',
                    (product as any).isActive !== false && product.stockQuantity > 0
                      ? 'bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400'
                      : (product as any).isActive === false
                      ? 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400'
                      : 'bg-red-100 text-red-800 dark:bg-red-900/20 dark:text-red-400'
                  ]"
                >
                  {{ (product as any).isActive === false ? 'Ngừng bán' : product.stockQuantity > 0 ? 'Còn hàng' : 'Hết hàng' }}
                </span>
              </td>
              <td class="px-4 py-3">
                <div class="flex items-center gap-2">
                  <button
                    @click="editProduct(product.id)"
                    class="text-blue-600 hover:text-blue-700 dark:text-blue-400 dark:hover:text-blue-300"
                    title="Chỉnh sửa"
                  >
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"></path>
                    </svg>
                  </button>
                  <button
                    @click="deleteProduct(product.id)"
                    class="text-red-600 hover:text-red-700 dark:text-red-400 dark:hover:text-red-300"
                    title="Xóa"
                  >
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path>
                    </svg>
                  </button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- Pagination -->
      <div class="mt-6 flex items-center justify-between">
        <p class="text-sm text-gray-600 dark:text-gray-400">
          Hiển thị {{ (currentPage - 1) * pageSize + 1 }} - {{ Math.min(currentPage * pageSize, total) }} của {{ total }} sản phẩm
        </p>
        <div class="flex gap-2">
          <button
            @click="currentPage--"
            :disabled="currentPage === 1"
            class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            Trước
          </button>
          <button
            @click="currentPage++"
            :disabled="currentPage >= totalPages"
            class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            Sau
          </button>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, onMounted, computed, watch } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import PageBreadcrumb from '@/components/common/PageBreadcrumb.vue'
import { useFormatPrice, useToast, useConfirm } from '@/composables'
import { productService, brandService } from '@/services'
import type { Product } from '@/types'

const router = useRouter()
const currentPageTitle = ref('Quản lý sản phẩm')
const formatPrice = useFormatPrice()
const formatPriceNumber = (price: number): string => {
  return new Intl.NumberFormat('vi-VN').format(price) + ' đ'
}
const toast = useToast()
const { confirm } = useConfirm()

const products = ref<Product[]>([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showCreateModal = ref(false)

const totalPages = computed(() => Math.ceil(total.value / pageSize.value))

const loadProducts = async () => {
  try {
    let response
    if (searchKeyword.value) {
      response = await productService.searchProducts(searchKeyword.value, currentPage.value - 1, pageSize.value)
    } else if (selectedBrandId.value) {
      response = await productService.filterProducts({
        brandId: Number(selectedBrandId.value),
        page: currentPage.value - 1,
        size: pageSize.value
      })
    } else {
      response = await productService.getProducts(currentPage.value - 1, pageSize.value)
    }
    products.value = response.content || []
    total.value = response.totalElements || 0
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải danh sách sản phẩm')
  }
}

const editProduct = (id: number) => {
  router.push(`/admin/products/${id}`)
}

const deleteProduct = async (id: number) => {
  const confirmed = await confirm({
    title: 'Xác nhận xóa',
    message: 'Bạn có chắc chắn muốn xóa sản phẩm này?',
    type: 'danger',
    confirmText: 'Xóa',
    cancelText: 'Hủy'
  })
  
  if (confirmed) {
    try {
      await productService.deleteProduct(id)
      toast.success('Xóa sản phẩm thành công')
      loadProducts()
    } catch (error: any) {
      toast.error(error.message || 'Không thể xóa sản phẩm')
    }
  }
}

const searchKeyword = ref('')
const selectedBrandId = ref<number | ''>('')
const brands = ref<{ id: number, name: string }[]>([])

const loadBrands = async () => {
  try {
    const brandsList = await brandService.getAllBrands()
    brands.value = brandsList.map(b => ({ id: b.id, name: b.name }))
  } catch (error) {
    console.error('Error loading brands:', error)
  }
}

const handleSearch = async () => {
  currentPage.value = 1
  await loadProducts()
}

const handleFilter = async () => {
  currentPage.value = 1
  await loadProducts()
}

const clearFilters = () => {
  searchKeyword.value = ''
  selectedBrandId.value = ''
  currentPage.value = 1
  loadProducts()
}

// Watch page changes
watch(currentPage, () => {
  loadProducts()
})

onMounted(() => {
  loadProducts()
  loadBrands()
})
</script>

