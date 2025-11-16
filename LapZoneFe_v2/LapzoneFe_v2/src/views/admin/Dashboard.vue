<template>
  <AdminLayout>
    <PageBreadcrumb :pageTitle="currentPageTitle" />
    <div class="grid grid-cols-12 gap-4 md:gap-6">
      <!-- Stats Cards -->
      <div class="col-span-12 sm:col-span-6 lg:col-span-3">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">Tổng sản phẩm</p>
              <h3 class="mt-2 text-2xl font-semibold text-gray-900 dark:text-white">{{ stats.totalProducts || 0 }}</h3>
            </div>
            <div class="flex h-12 w-12 items-center justify-center rounded-full bg-blue-100 dark:bg-blue-900/20">
              <svg class="w-6 h-6 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-10L4 7m8 4v10M4 7v10l8 4"></path>
              </svg>
            </div>
          </div>
        </div>
      </div>

      <div class="col-span-12 sm:col-span-6 lg:col-span-3">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">Tổng đơn hàng</p>
              <h3 class="mt-2 text-2xl font-semibold text-gray-900 dark:text-white">{{ stats.totalOrders || 0 }}</h3>
            </div>
            <div class="flex h-12 w-12 items-center justify-center rounded-full bg-green-100 dark:bg-green-900/20">
              <svg class="w-6 h-6 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z"></path>
              </svg>
            </div>
          </div>
        </div>
      </div>

      <div class="col-span-12 sm:col-span-6 lg:col-span-3">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">Tổng người dùng</p>
              <h3 class="mt-2 text-2xl font-semibold text-gray-900 dark:text-white">{{ stats.totalUsers || 0 }}</h3>
            </div>
            <div class="flex h-12 w-12 items-center justify-center rounded-full bg-purple-100 dark:bg-purple-900/20">
              <svg class="w-6 h-6 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z"></path>
              </svg>
            </div>
          </div>
        </div>
      </div>

      <div class="col-span-12 sm:col-span-6 lg:col-span-3">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <div class="flex items-center justify-between">
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">Doanh thu tháng</p>
              <h3 class="mt-2 text-2xl font-semibold text-gray-900 dark:text-white">{{ formatPrice(stats.monthlyRevenue || 0) }}</h3>
            </div>
            <div class="flex h-12 w-12 items-center justify-center rounded-full bg-orange-100 dark:bg-orange-900/20">
              <svg class="w-6 h-6 text-orange-600 dark:text-orange-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
          </div>
        </div>
      </div>

      <!-- Order Status Cards -->
      <div class="col-span-12 grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-5 gap-4">
        <div class="rounded-2xl border border-gray-200 bg-white px-4 py-5 dark:border-gray-800 dark:bg-white/[0.03]">
          <p class="text-xs text-gray-500 dark:text-gray-400 mb-1">Chờ xử lý</p>
          <h3 class="text-xl font-semibold text-gray-900 dark:text-white">{{ stats.pendingOrders || 0 }}</h3>
        </div>
        <div class="rounded-2xl border border-gray-200 bg-white px-4 py-5 dark:border-gray-800 dark:bg-white/[0.03]">
          <p class="text-xs text-gray-500 dark:text-gray-400 mb-1">Đang xử lý</p>
          <h3 class="text-xl font-semibold text-gray-900 dark:text-white">{{ stats.processingOrders || 0 }}</h3>
        </div>
        <div class="rounded-2xl border border-gray-200 bg-white px-4 py-5 dark:border-gray-800 dark:bg-white/[0.03]">
          <p class="text-xs text-gray-500 dark:text-gray-400 mb-1">Đang giao</p>
          <h3 class="text-xl font-semibold text-gray-900 dark:text-white">{{ stats.shippedOrders || 0 }}</h3>
        </div>
        <div class="rounded-2xl border border-gray-200 bg-white px-4 py-5 dark:border-gray-800 dark:bg-white/[0.03]">
          <p class="text-xs text-gray-500 dark:text-gray-400 mb-1">Đã giao</p>
          <h3 class="text-xl font-semibold text-gray-900 dark:text-white">{{ stats.deliveredOrders || 0 }}</h3>
        </div>
        <div class="rounded-2xl border border-gray-200 bg-white px-4 py-5 dark:border-gray-800 dark:bg-white/[0.03]">
          <p class="text-xs text-gray-500 dark:text-gray-400 mb-1">Đã hủy</p>
          <h3 class="text-xl font-semibold text-gray-900 dark:text-white">{{ stats.cancelledOrders || 0 }}</h3>
        </div>
      </div>

      <!-- Charts Section -->
      <div class="col-span-12 xl:col-span-8">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Doanh thu theo tháng (6 tháng gần đây)</h3>
          <div id="dashboardRevenueChart" class="h-80"></div>
        </div>
      </div>

      <div class="col-span-12 xl:col-span-4">
        <div class="rounded-2xl border border-gray-200 bg-white px-5 py-7 dark:border-gray-800 dark:bg-white/[0.03]">
          <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng gần đây</h3>
          <div class="space-y-4">
            <div v-if="stats.recentOrders && stats.recentOrders.length > 0">
              <div v-for="order in stats.recentOrders" :key="order.id" class="flex items-center justify-between p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50 mb-2">
                <div>
                  <p class="text-sm font-medium text-gray-900 dark:text-white">#{{ order.orderNumber }}</p>
                  <p class="text-xs text-gray-500 dark:text-gray-400">{{ formatDate(order.createdAt) }}</p>
                  <p v-if="order.customerName" class="text-xs text-gray-500 dark:text-gray-400">{{ order.customerName }}</p>
                </div>
                <div class="text-right">
                  <span class="text-sm font-semibold text-gray-900 dark:text-white">{{ formatPrice(order.total) }}</span>
                  <p :class="['text-xs mt-1', getStatusClass(order.status)]">
                    {{ getStatusText(order.status) }}
                  </p>
                </div>
              </div>
            </div>
            <div v-else class="text-center py-8 text-gray-400 dark:text-gray-500">
              <p>Chưa có đơn hàng</p>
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
import type { DashboardStats } from '@/types'
import ApexCharts from 'apexcharts'

const currentPageTitle = ref('Dashboard')
const formatPrice = useFormatPrice()
const toast = useToast()
let dashboardRevenueChart: ApexCharts | null = null

const stats = ref<DashboardStats>({
  totalProducts: 0,
  totalOrders: 0,
  totalUsers: 0,
  monthlyRevenue: 0,
  totalRevenue: 0,
  pendingOrders: 0,
  processingOrders: 0,
  shippedOrders: 0,
  deliveredOrders: 0,
  cancelledOrders: 0,
  recentOrders: [],
  revenueChartData: { labels: [], values: [] },
  orderChartData: { labels: [], values: [] }
})

const formatDate = (dateString?: string) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleDateString('vi-VN', {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  })
}

const getStatusClass = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'text-yellow-600 dark:text-yellow-400'
    case 'PROCESSING':
      return 'text-blue-600 dark:text-blue-400'
    case 'SHIPPED':
      return 'text-purple-600 dark:text-purple-400'
    case 'DELIVERED':
      return 'text-green-600 dark:text-green-400'
    case 'CANCELLED':
      return 'text-red-600 dark:text-red-400'
    default:
      return 'text-gray-600 dark:text-gray-400'
  }
}

const getStatusText = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'Chờ xử lý'
    case 'PROCESSING':
      return 'Đang xử lý'
    case 'SHIPPED':
      return 'Đang giao'
    case 'DELIVERED':
      return 'Đã giao'
    case 'CANCELLED':
      return 'Đã hủy'
    default:
      return status
  }
}

const renderDashboardRevenueChart = () => {
  if (!stats.value.revenueChartData || stats.value.revenueChartData.values.length === 0) return
  
  if (dashboardRevenueChart) {
    dashboardRevenueChart.destroy()
  }
  
  const chartData = stats.value.revenueChartData
  
  const options: ApexCharts.ApexOptions = {
    series: [{
      name: 'Doanh thu',
      data: chartData.values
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
      categories: chartData.labels,
      labels: {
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
  
  dashboardRevenueChart = new ApexCharts(document.querySelector('#dashboardRevenueChart'), options)
  dashboardRevenueChart.render()
}

const loadStats = async () => {
  try {
    const data = await statsService.getDashboardStats()
    stats.value = data
    
    await nextTick()
    renderDashboardRevenueChart()
  } catch (error: any) {
    console.error('Error loading stats:', error)
    toast.error(error.message || 'Không thể tải thống kê dashboard')
  }
}

onMounted(() => {
  loadStats()
})
</script>
