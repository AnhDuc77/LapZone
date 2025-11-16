<template>
  <AdminLayout>
    <PageBreadcrumb :pageTitle="currentPageTitle" />
    
    <!-- Filter Section -->
    <div class="mb-6 rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
      <div class="flex flex-wrap items-center gap-4">
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Khoảng thời gian</label>
          <select 
            v-model="selectedPeriod"
            @change="handlePeriodChange"
            class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            <option value="day">Theo ngày</option>
            <option value="month">Theo tháng</option>
            <option value="year">Theo năm</option>
          </select>
        </div>
        
        <div v-if="selectedPeriod === 'day'">
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Ngày</label>
          <input 
            v-model="selectedDay"
            type="number"
            min="1"
            max="31"
            placeholder="Ngày"
            class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 w-20"
          />
        </div>
        
        <div v-if="selectedPeriod === 'day' || selectedPeriod === 'month'">
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Tháng</label>
          <input 
            v-model="selectedMonth"
            type="number"
            min="1"
            max="12"
            placeholder="Tháng"
            class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 w-20"
          />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Năm</label>
          <input 
            v-model="selectedYear"
            type="number"
            :min="new Date().getFullYear() - 5"
            :max="new Date().getFullYear()"
            placeholder="Năm"
            class="px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 w-24"
          />
        </div>
        
        <div class="flex items-end pt-6">
          <button 
            @click="loadStatistics"
            class="px-6 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-colors"
          >
            Xem thống kê
          </button>
        </div>
      </div>
    </div>

    <!-- Stats Overview -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4 mb-6">
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <p class="text-sm text-gray-500 dark:text-gray-400 mb-2">Tổng doanh thu</p>
        <h3 class="text-2xl font-semibold text-gray-900 dark:text-white">{{ formatPrice(statistics.totalRevenue || 0) }}</h3>
      </div>
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <p class="text-sm text-gray-500 dark:text-gray-400 mb-2">Tổng đơn hàng</p>
        <h3 class="text-2xl font-semibold text-gray-900 dark:text-white">{{ statistics.totalOrders || 0 }}</h3>
      </div>
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <p class="text-sm text-gray-500 dark:text-gray-400 mb-2">Giá trị đơn hàng trung bình</p>
        <h3 class="text-2xl font-semibold text-gray-900 dark:text-white">{{ formatPrice(statistics.averageOrderValue || 0) }}</h3>
      </div>
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <p class="text-sm text-gray-500 dark:text-gray-400 mb-2">Tổng sản phẩm đã bán</p>
        <h3 class="text-2xl font-semibold text-gray-900 dark:text-white">{{ statistics.totalItemsSold || 0 }}</h3>
      </div>
    </div>

    <!-- Charts -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-6">
      <!-- Revenue Chart -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Doanh thu theo {{ selectedPeriod === 'day' ? 'ngày' : selectedPeriod === 'month' ? 'tháng' : 'năm' }}</h3>
        <div id="revenueChart" class="h-80"></div>
      </div>

      <!-- Orders Chart -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng theo {{ selectedPeriod === 'day' ? 'ngày' : selectedPeriod === 'month' ? 'tháng' : 'năm' }}</h3>
        <div id="ordersChart" class="h-80"></div>
      </div>
    </div>

    <!-- Orders by Status -->
    <div class="mb-6 rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
      <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng theo trạng thái</h3>
      <div class="grid grid-cols-2 md:grid-cols-5 gap-4">
        <div v-for="(count, status) in statistics.ordersByStatus" :key="status" class="text-center p-4 rounded-lg bg-gray-50 dark:bg-gray-800/50">
          <p class="text-sm text-gray-500 dark:text-gray-400 mb-1">{{ getStatusText(status) }}</p>
          <p class="text-xl font-semibold text-gray-900 dark:text-white">{{ count }}</p>
        </div>
      </div>
    </div>

    <!-- Top Products -->
    <div class="mb-6 rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
      <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Top 10 sản phẩm bán chạy</h3>
      <div class="overflow-x-auto">
        <table class="w-full">
          <thead>
            <tr class="border-b border-gray-200 dark:border-gray-700">
              <th class="text-left py-3 px-4 text-sm font-medium text-gray-700 dark:text-gray-300">Sản phẩm</th>
              <th class="text-right py-3 px-4 text-sm font-medium text-gray-700 dark:text-gray-300">Đã bán</th>
              <th class="text-right py-3 px-4 text-sm font-medium text-gray-700 dark:text-gray-300">Doanh thu</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="product in statistics.topProducts" :key="product.id" class="border-b border-gray-100 dark:border-gray-800">
              <td class="py-3 px-4">
                <div class="flex items-center space-x-3">
                  <img v-if="product.imageUrl" :src="product.imageUrl" :alt="product.name" class="w-10 h-10 rounded object-cover" />
                  <span class="text-sm text-gray-900 dark:text-white">{{ product.name }}</span>
                </div>
              </td>
              <td class="text-right py-3 px-4 text-sm text-gray-900 dark:text-white">{{ product.soldCount }}</td>
              <td class="text-right py-3 px-4 text-sm font-semibold text-gray-900 dark:text-white">{{ formatPrice(product.revenue) }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- Top Brands and Categories -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
      <!-- Top Brands -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Top 10 thương hiệu</h3>
        <div class="space-y-3">
          <div v-for="brand in statistics.topBrands" :key="brand.id" class="flex items-center justify-between p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50">
            <span class="text-sm text-gray-900 dark:text-white">{{ brand.name }}</span>
            <div class="text-right">
              <p class="text-sm font-semibold text-gray-900 dark:text-white">{{ formatPrice(brand.revenue) }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">{{ brand.orderCount }} đơn</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Top Categories -->
      <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
        <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Top 10 danh mục</h3>
        <div class="space-y-3">
          <div v-for="category in statistics.topCategories" :key="category.id" class="flex items-center justify-between p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50">
            <span class="text-sm text-gray-900 dark:text-white">{{ category.name }}</span>
            <div class="text-right">
              <p class="text-sm font-semibold text-gray-900 dark:text-white">{{ formatPrice(category.revenue) }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">{{ category.orderCount }} đơn</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup lang="ts">
import { ref, onMounted, nextTick } from 'vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'
import PageBreadcrumb from '@/components/common/PageBreadcrumb.vue'
import { useFormatPrice, useToast } from '@/composables'
import { statsService } from '@/services'
import type { Statistics } from '@/types'
import ApexCharts from 'apexcharts'

const currentPageTitle = ref('Thống kê')
const formatPrice = useFormatPrice()
const toast = useToast()
let revenueChart: ApexCharts | null = null
let ordersChart: ApexCharts | null = null

const selectedPeriod = ref<'day' | 'month' | 'year'>('month')
const selectedYear = ref<number>(new Date().getFullYear())
const selectedMonth = ref<number>(new Date().getMonth() + 1)
const selectedDay = ref<number>(new Date().getDate())

const statistics = ref<Statistics>({
  totalRevenue: 0,
  totalOrders: 0,
  totalProducts: 0,
  totalUsers: 0,
  averageOrderValue: 0,
  totalItemsSold: 0,
  ordersByStatus: {},
  revenueByPeriod: {},
  ordersByPeriod: {},
  topProducts: [],
  topBrands: [],
  topCategories: []
})

const getStatusText = (status: string) => {
  const statusMap: Record<string, string> = {
    'PENDING': 'Chờ xử lý',
    'PROCESSING': 'Đang xử lý',
    'SHIPPED': 'Đang giao',
    'DELIVERED': 'Đã giao',
    'CANCELLED': 'Đã hủy'
  }
  return statusMap[status] || status
}

const renderRevenueChart = (data: Record<string, number>) => {
  const labels = Object.keys(data)
  const values = Object.values(data)
  
  if (revenueChart) {
    revenueChart.destroy()
  }
  
  if (labels.length === 0) return
  
  const options: ApexCharts.ApexOptions = {
    series: [{
      name: 'Doanh thu',
      data: values
    }],
    chart: {
      type: 'line',
      height: 320,
      toolbar: {
        show: false
      },
      zoom: {
        enabled: false
      }
    },
    dataLabels: {
      enabled: false
    },
    stroke: {
      curve: 'smooth',
      width: 3,
      colors: ['#3b82f6']
    },
    xaxis: {
      categories: labels,
      labels: {
        rotate: -45,
        rotateAlways: labels.length > 10,
        style: {
          colors: '#6b7280',
          fontSize: '12px'
        }
      }
    },
    yaxis: {
      labels: {
        formatter: (value: number) => {
          return formatPrice(value)
        },
        style: {
          colors: '#6b7280',
          fontSize: '12px'
        }
      }
    },
    grid: {
      borderColor: '#e5e7eb',
      strokeDashArray: 4
    },
    colors: ['#3b82f6'],
    tooltip: {
      y: {
        formatter: (value: number) => formatPrice(value)
      }
    },
    theme: {
      mode: document.documentElement.classList.contains('dark') ? 'dark' : 'light'
    }
  }
  
  revenueChart = new ApexCharts(document.querySelector('#revenueChart'), options)
  revenueChart.render()
}

const renderOrdersChart = (data: Record<string, number>) => {
  const labels = Object.keys(data)
  const values = Object.values(data)
  
  if (ordersChart) {
    ordersChart.destroy()
  }
  
  if (labels.length === 0) return
  
  const options: ApexCharts.ApexOptions = {
    series: [{
      name: 'Đơn hàng',
      data: values
    }],
    chart: {
      type: 'line',
      height: 320,
      toolbar: {
        show: false
      },
      zoom: {
        enabled: false
      }
    },
    dataLabels: {
      enabled: false
    },
    stroke: {
      curve: 'smooth',
      width: 3,
      colors: ['#10b981']
    },
    xaxis: {
      categories: labels,
      labels: {
        rotate: -45,
        rotateAlways: labels.length > 10,
        style: {
          colors: '#6b7280',
          fontSize: '12px'
        }
      }
    },
    yaxis: {
      labels: {
        style: {
          colors: '#6b7280',
          fontSize: '12px'
        }
      }
    },
    grid: {
      borderColor: '#e5e7eb',
      strokeDashArray: 4
    },
    colors: ['#10b981'],
    tooltip: {
      y: {
        formatter: (value: number) => `${value} đơn`
      }
    },
    theme: {
      mode: document.documentElement.classList.contains('dark') ? 'dark' : 'light'
    }
  }
  
  ordersChart = new ApexCharts(document.querySelector('#ordersChart'), options)
  ordersChart.render()
}

const handlePeriodChange = () => {
  // Reset to current date when period changes
  const now = new Date()
  selectedYear.value = now.getFullYear()
  selectedMonth.value = now.getMonth() + 1
  selectedDay.value = now.getDate()
}

const loadStatistics = async () => {
  try {
    const data = await statsService.getStatisticsByParams(
      selectedPeriod.value,
      selectedYear.value,
      selectedMonth.value,
      selectedDay.value
    )
    statistics.value = data
    
    await nextTick()
    renderRevenueChart(statistics.value.revenueByPeriod)
    renderOrdersChart(statistics.value.ordersByPeriod)
  } catch (error: any) {
    console.error('Error loading statistics:', error)
    toast.error(error.message || 'Không thể tải thống kê')
  }
}

onMounted(() => {
  loadStatistics()
})
</script>
