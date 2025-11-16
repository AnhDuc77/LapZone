<template>
  <AdminLayout>
    <div class="space-y-6">
      <!-- Header -->
      <div class="flex items-center justify-between">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
          {{ isNewProduct ? 'Thêm sản phẩm mới' : 'Chỉnh sửa sản phẩm' }}
        </h2>
        <div class="flex gap-2">
          <button
            @click="router.push('/admin/products')"
            class="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50 dark:border-gray-600 dark:text-gray-300 dark:hover:bg-gray-800"
          >
            Hủy
          </button>
          <button
            @click="handleSave"
            :disabled="isSaving"
            class="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {{ isSaving ? 'Đang lưu...' : 'Lưu sản phẩm' }}
          </button>
        </div>
      </div>

      <div class="grid grid-cols-1 gap-6 lg:grid-cols-3">
        <!-- Main Form -->
        <div class="lg:col-span-2 space-y-6">
          <!-- Basic Information -->
          <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
            <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Thông tin cơ bản</h3>
            <div class="space-y-4">
              <div>
                <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                  Tên sản phẩm <span class="text-red-500">*</span>
                </label>
                <input
                  v-model="formData.name"
                  type="text"
                  required
                  class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  placeholder="Nhập tên sản phẩm"
                />
              </div>

              <div>
                <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                  Mô tả
                </label>
                <textarea
                  v-model="formData.description"
                  rows="4"
                  class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  placeholder="Nhập mô tả sản phẩm"
                ></textarea>
              </div>

              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Giá <span class="text-red-500">*</span>
                  </label>
                  <input
                    v-model.number="formData.price"
                    type="number"
                    min="0"
                    step="1000"
                    required
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="0"
                  />
                </div>
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Giá gốc
                  </label>
                  <input
                    v-model.number="formData.originalPrice"
                    type="number"
                    min="0"
                    step="1000"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="0"
                  />
                </div>
              </div>

              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Thương hiệu <span class="text-red-500">*</span>
                  </label>
                  <select
                    v-model.number="formData.brandId"
                    required
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  >
                    <option value="">Chọn thương hiệu</option>
                    <option v-for="brand in brands" :key="brand.id" :value="brand.id">
                      {{ brand.name }}
                    </option>
                  </select>
                </div>
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Danh mục
                  </label>
                  <select
                    v-model.number="formData.categoryId"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                  >
                    <option value="">Chọn danh mục</option>
                    <option v-for="category in categories" :key="category.id" :value="category.id">
                      {{ category.name }}
                    </option>
                  </select>
                </div>
              </div>

              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Tồn kho <span class="text-red-500">*</span>
                  </label>
                  <input
                    v-model.number="formData.stockQuantity"
                    type="number"
                    min="0"
                    required
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="0"
                  />
                </div>
                <div>
                  <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                    Giảm giá (%)
                  </label>
                  <input
                    v-model.number="formData.discount"
                    type="number"
                    min="0"
                    max="100"
                    class="w-full rounded-lg border border-gray-300 px-4 py-2 text-sm focus:border-blue-500 focus:outline-none focus:ring-2 focus:ring-blue-500/20 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="0"
                  />
                </div>
              </div>

              <div>
                <label class="mb-2 flex items-center gap-2">
                  <input
                    v-model="formData.isActive"
                    type="checkbox"
                    class="h-4 w-4 rounded border-gray-300 text-blue-600 focus:ring-blue-500"
                  />
                  <span class="text-sm font-medium text-gray-700 dark:text-gray-300">Đang bán</span>
                </label>
                <p class="mt-1 text-xs text-gray-500 dark:text-gray-400">
                  Bỏ chọn để ngừng bán sản phẩm này
                </p>
              </div>
            </div>
          </div>

          <!-- Product Variants -->
          <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
            <div class="mb-4 flex items-center justify-between">
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Biến thể sản phẩm</h3>
              <button
                @click="addVariant"
                class="rounded-lg bg-blue-600 px-3 py-1.5 text-sm font-medium text-white hover:bg-blue-700"
              >
                + Thêm biến thể
              </button>
            </div>
            <div v-if="formData.variants.length === 0" class="text-center py-8 text-gray-500 dark:text-gray-400">
              Chưa có biến thể nào. Nhấn "Thêm biến thể" để thêm.
            </div>
            <div v-else class="space-y-4">
              <div
                v-for="(variant, index) in formData.variants"
                :key="index"
                class="rounded-lg border border-gray-200 p-4 dark:border-gray-700"
              >
                <div class="mb-3 flex items-center justify-between">
                  <span class="text-sm font-medium text-gray-700 dark:text-gray-300">Biến thể #{{ index + 1 }}</span>
                  <button
                    @click="removeVariant(index)"
                    class="text-red-600 hover:text-red-700 dark:text-red-400"
                  >
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path>
                    </svg>
                  </button>
                </div>
                <div class="grid grid-cols-2 gap-4">
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Màu sắc</label>
                    <input
                      v-model="variant.color"
                      type="text"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="Ví dụ: Đen, Bạc"
                    />
                  </div>
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">RAM</label>
                    <input
                      v-model="variant.ram"
                      type="text"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="Ví dụ: 8GB, 16GB"
                    />
                  </div>
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Ổ cứng</label>
                    <input
                      v-model="variant.storage"
                      type="text"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="Ví dụ: 256GB, 512GB"
                    />
                  </div>
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">SKU</label>
                    <input
                      v-model="variant.sku"
                      type="text"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="Mã SKU"
                    />
                  </div>
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Giá (nếu khác giá gốc)</label>
                    <input
                      v-model.number="variant.price"
                      type="number"
                      min="0"
                      step="1000"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="0"
                    />
                  </div>
                  <div>
                    <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Tồn kho</label>
                    <input
                      v-model.number="variant.stockQuantity"
                      type="number"
                      min="0"
                      class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                      placeholder="0"
                    />
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Product Specifications -->
          <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
            <div class="mb-4 flex items-center justify-between">
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Thông số kỹ thuật</h3>
              <button
                @click="addSpec"
                class="rounded-lg bg-blue-600 px-3 py-1.5 text-sm font-medium text-white hover:bg-blue-700"
              >
                + Thêm thông số
              </button>
            </div>
            <div v-if="formData.specifications.length === 0" class="text-center py-8 text-gray-500 dark:text-gray-400">
              Chưa có thông số nào. Nhấn "Thêm thông số" để thêm.
            </div>
            <div v-else class="space-y-4">
              <div
                v-for="(spec, index) in formData.specifications"
                :key="index"
                class="flex gap-4 rounded-lg border border-gray-200 p-4 dark:border-gray-700"
              >
                <div class="flex-1">
                  <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Tên thông số</label>
                  <input
                    v-model="spec.name"
                    type="text"
                    class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="Ví dụ: CPU, RAM, Màn hình"
                  />
                </div>
                <div class="flex-1">
                  <label class="mb-1 block text-xs font-medium text-gray-600 dark:text-gray-400">Giá trị</label>
                  <input
                    v-model="spec.value"
                    type="text"
                    class="w-full rounded-lg border border-gray-300 px-3 py-1.5 text-sm focus:border-blue-500 focus:outline-none dark:border-gray-600 dark:bg-gray-800 dark:text-white"
                    placeholder="Ví dụ: Intel Core i7, 16GB DDR4"
                  />
                </div>
                <div class="flex items-end">
                  <button
                    @click="removeSpec(index)"
                    class="text-red-600 hover:text-red-700 dark:text-red-400"
                  >
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path>
                    </svg>
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Sidebar -->
        <div class="space-y-6">
          <!-- Product Images -->
          <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
            <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Hình ảnh sản phẩm</h3>
            <div class="space-y-4">
              <div>
                <label class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">
                  Upload hình ảnh
                </label>
                <input
                  ref="imageInput"
                  type="file"
                  multiple
                  accept="image/*"
                  @change="handleImageUpload"
                  class="hidden"
                />
                <button
                  @click="imageInput?.click()"
                  class="w-full rounded-lg border-2 border-dashed border-gray-300 px-4 py-8 text-center text-sm text-gray-600 hover:border-blue-500 hover:text-blue-600 dark:border-gray-600 dark:text-gray-400"
                >
                  <svg class="mx-auto mb-2 h-8 w-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path>
                  </svg>
                  Chọn hình ảnh
                </button>
              </div>

              <div v-if="formData.images.length > 0" class="space-y-2">
                <div
                  v-for="(image, index) in formData.images"
                  :key="index"
                  class="relative group"
                >
                  <img
                    :src="image"
                    :alt="`Product image ${index + 1}`"
                    class="h-32 w-full rounded-lg object-cover"
                  />
                  <button
                    @click="removeImage(index)"
                    class="absolute right-2 top-2 rounded-full bg-red-500 p-1.5 text-white opacity-0 transition-opacity group-hover:opacity-100"
                  >
                    <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                    </svg>
                  </button>
                  <button
                    v-if="index !== 0"
                    @click="setPrimaryImage(index)"
                    class="absolute left-2 top-2 rounded-full bg-blue-500 px-2 py-1 text-xs text-white opacity-0 transition-opacity group-hover:opacity-100 hover:bg-blue-600"
                  >
                    Đặt làm ảnh chính
                  </button>
                  <span
                    v-if="index === 0"
                    class="absolute left-2 top-2 rounded-full bg-green-500 px-2 py-1 text-xs font-medium text-white"
                  >
                    Ảnh chính
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import { useToast } from '@/composables'
import { productService, brandService, categoryService } from '@/services'
import type { Product, ProductVariant, ProductSpec } from '@/types'

const route = useRoute()
const router = useRouter()
const toast = useToast()
const imageInput = ref<HTMLInputElement | null>(null)

const productId = computed(() => {
  const id = route.params.id
  if (id === 'new') return null
  if (typeof id === 'string' && !isNaN(Number(id))) return Number(id)
  return null
})

const isNewProduct = computed(() => {
  return productId.value === null
})

const isSaving = ref(false)
const brands = ref<{ id: number, name: string }[]>([])
const categories = ref<{ id: number, name: string }[]>([])

const formData = ref<{
  name: string
  description: string
  price: number
  originalPrice?: number
  discount?: number
  brandId: number | ''
  categoryId: number | ''
  stockQuantity: number
  isActive: boolean
  variants: Partial<ProductVariant>[]
  specifications: Partial<ProductSpec>[]
  images: string[]
}>({
  name: '',
  description: '',
  price: 0,
  originalPrice: undefined,
  discount: undefined,
  brandId: '',
  categoryId: '',
  stockQuantity: 0,
  isActive: true,
  variants: [],
  specifications: [],
  images: []
})

const loadBrands = async () => {
  try {
    const brandsList = await brandService.getAllBrands()
    brands.value = brandsList.map(b => ({ id: b.id, name: b.name }))
  } catch (error) {
    console.error('Error loading brands:', error)
  }
}

const loadCategories = async () => {
  try {
    const categoriesList = await categoryService.getAllCategories()
    categories.value = categoriesList.map(c => ({ id: c.id, name: c.name }))
  } catch (error) {
    console.error('Error loading categories:', error)
  }
}

const loadProduct = async () => {
  if (!productId.value) return

  try {
    // Ensure brands are loaded first
    if (brands.value.length === 0) {
      await loadBrands()
    }
    
    const product = await productService.getProductById(productId.value)
    
    formData.value = {
      name: product.name || '',
      description: product.description || '',
      price: product.price || 0,
      originalPrice: product.originalPrice,
      discount: product.discount,
      brandId: brands.value.find(b => b.name === product.brand)?.id || '',
      categoryId: product.categoryId || '',
      stockQuantity: product.stockQuantity || 0,
      isActive: (product as any).isActive !== false,
      variants: (product.variants || []).map((v: any) => ({
        color: v.color || '',
        ram: v.ram || '',
        storage: v.storage || '',
        sku: v.sku || '',
        price: v.price,
        stockQuantity: v.stockQuantity || 0
      })),
      specifications: (product.specifications || []).map((s: any) => ({
        name: s.name || '',
        value: s.value || '',
        category: s.category || ''
      })),
      images: product.images || []
    }
  } catch (error: any) {
    toast.error(error.message || 'Không thể tải thông tin sản phẩm')
    router.push('/admin/products')
  }
}

const addVariant = () => {
  formData.value.variants.push({
    color: '',
    ram: '',
    storage: '',
    sku: '',
    price: undefined,
    stockQuantity: 0
  })
}

const removeVariant = (index: number) => {
  formData.value.variants.splice(index, 1)
}

const addSpec = () => {
  formData.value.specifications.push({
    name: '',
    value: '',
    category: ''
  })
}

const removeSpec = (index: number) => {
  formData.value.specifications.splice(index, 1)
}

const handleImageUpload = async (event: Event) => {
  const target = event.target as HTMLInputElement
  const files = target.files
  if (!files || files.length === 0) return

  try {
    if (productId.value) {
      // Upload images for existing product
      const urls = await productService.uploadProductImages(productId.value, Array.from(files))
      formData.value.images.push(...urls)
      // Reload product to get correct image order
      await loadProduct()
      toast.success('Upload hình ảnh thành công')
    } else {
      // For new product, create File objects and store for later upload
      const fileUrls = Array.from(files).map(file => URL.createObjectURL(file))
      formData.value.images.push(...fileUrls)
      // Store files for later upload
      ;(formData.value as any).imageFiles = [
        ...((formData.value as any).imageFiles || []),
        ...Array.from(files)
      ]
      toast.success('Đã thêm hình ảnh (sẽ upload khi lưu sản phẩm)')
    }
    // Reset input
    if (target) {
      target.value = ''
    }
  } catch (error: any) {
    toast.error(error.message || 'Không thể upload hình ảnh')
  }
}

const removeImage = (index: number) => {
  formData.value.images.splice(index, 1)
  if ((formData.value as any).imageFiles) {
    ;(formData.value as any).imageFiles.splice(index, 1)
  }
}

const setPrimaryImage = async (index: number) => {
  if (!productId.value) {
    // For new product, just reorder in UI
    const images = formData.value.images
    const primary = images[0]
    images[0] = images[index]
    images[index] = primary
    toast.success('Đã đặt làm ảnh chính')
    return
  }

  // For existing product, use API to set primary image
  try {
    const imageUrl = formData.value.images[index]
    if (!imageUrl) {
      toast.error('Không tìm thấy ảnh')
      return
    }

    await productService.setPrimaryImageByUrl(productId.value, imageUrl)
    
    // Reload product to get updated image order
    await loadProduct()
    
    toast.success('Đã đặt làm ảnh chính')
  } catch (error: any) {
    toast.error(error.message || 'Không thể đặt ảnh chính')
  }
}

const handleSave = async () => {
  if (!formData.value.name || !formData.value.price || !formData.value.brandId) {
    toast.error('Vui lòng điền đầy đủ thông tin bắt buộc')
    return
  }

  isSaving.value = true
  try {
    const productData: any = {
      name: formData.value.name,
      description: formData.value.description || '',
      price: formData.value.price,
      originalPrice: formData.value.originalPrice || undefined,
      discount: formData.value.discount || undefined,
      brandId: Number(formData.value.brandId),
      categoryId: formData.value.categoryId ? Number(formData.value.categoryId) : undefined,
      stockQuantity: formData.value.stockQuantity,
      isActive: formData.value.isActive,
      variants: formData.value.variants.map(v => ({
        color: v.color || '',
        ram: v.ram || '',
        storage: v.storage || '',
        sku: v.sku || '',
        price: v.price || undefined,
        stockQuantity: v.stockQuantity || 0,
        isActive: true
      })),
      specifications: formData.value.specifications.map(s => ({
        name: s.name || '',
        value: s.value || '',
        category: s.category || ''
      }))
    }

    let savedProduct: Product
    if (productId.value) {
      savedProduct = await productService.updateProduct(productId.value, productData)
      // Upload new images if any
      if ((formData.value as any).imageFiles && (formData.value as any).imageFiles.length > 0) {
        await productService.uploadProductImages(savedProduct.id, (formData.value as any).imageFiles)
      }
    } else {
      savedProduct = await productService.createProduct(productData)
      // Upload images after product is created
      if ((formData.value as any).imageFiles && (formData.value as any).imageFiles.length > 0) {
        await productService.uploadProductImages(savedProduct.id, (formData.value as any).imageFiles)
      }
    }

    toast.success(isNewProduct.value ? 'Tạo sản phẩm thành công' : 'Cập nhật sản phẩm thành công')
    router.push('/admin/products')
  } catch (error: any) {
    toast.error(error.message || 'Không thể lưu sản phẩm')
  } finally {
    isSaving.value = false
  }
}

onMounted(async () => {
  await Promise.all([loadBrands(), loadCategories()])
  if (productId.value) {
    await loadProduct()
  }
})
</script>
