export interface User {
  id: number
  email: string
  name: string
  phone?: string
  address?: string
  role?: string
  emailVerified?: boolean
  avatarUrl?: string
  createdAt?: string
}

export interface Product {
  id: number
  name: string
  description: string
  price: number
  originalPrice?: number
  discount?: number
  brand: string
  stockQuantity: number
  soldCount?: number
  rating?: number
  reviewCount?: number
  categoryId?: number
  categoryName?: string
  images?: string[]
  specifications?: ProductSpec[]
  variants?: ProductVariant[]
  isActive?: boolean
  createdAt?: string
}

export interface ProductSpec {
  name: string
  value: string
  category?: string
}

export interface ProductVariant {
  id: number
  variantName?: string
  color?: string
  ram?: string
  storage?: string
  price: number
  stockQuantity: number
  sku?: string
  imageUrl?: string
}

export interface CartItem {
  id: number
  productId: number
  productName: string
  productImage?: string
  price: number
  quantity: number
  subtotal: number
  stockQuantity?: number
}

export interface Order {
  id: number
  orderNumber: string
  total: number
  shippingFee: number
  discount: number
  status: string
  shippingAddress?: string
  shippingPhone: string
  shippingName: string
  paymentMethod: string
  paymentStatus: string
  items?: OrderItem[]
  createdAt: string
  updatedAt: string
  // Admin fields
  userId?: number
  userName?: string
  userEmail?: string
}

export interface OrderItem {
  id: number
  productId: number
  productName: string
  productImage?: string
  quantity: number
  price: number
  subtotal: number
}

export type OrderStatus = 'PENDING' | 'PROCESSING' | 'SHIPPED' | 'DELIVERED' | 'CANCELLED'

export interface ApiResponse<T> {
  success: boolean
  data: T
  message?: string
}

export interface DashboardStats {
  totalProducts: number
  totalOrders: number
  totalUsers: number
  monthlyRevenue: number
  totalRevenue: number
  pendingOrders: number
  processingOrders: number
  shippedOrders: number
  deliveredOrders: number
  cancelledOrders: number
  recentOrders: RecentOrder[]
  revenueChartData: RevenueChartData
  orderChartData: OrderChartData
}

export interface RecentOrder {
  id: number
  orderNumber: string
  total: number
  status: string
  createdAt: string
  customerName?: string
}

export interface RevenueChartData {
  labels: string[]
  values: number[]
}

export interface OrderChartData {
  labels: string[]
  values: number[]
}

export interface StatisticsRequest {
  period?: 'day' | 'month' | 'year'
  startDate?: string
  endDate?: string
  year?: number
  month?: number
  day?: number
}

export interface Statistics {
  totalRevenue: number
  totalOrders: number
  totalProducts: number
  totalUsers: number
  averageOrderValue: number
  totalItemsSold: number
  ordersByStatus: Record<string, number>
  revenueByPeriod: Record<string, number>
  ordersByPeriod: Record<string, number>
  topProducts: TopProduct[]
  topBrands: TopBrand[]
  topCategories: TopCategory[]
}

export interface TopProduct {
  id: number
  name: string
  soldCount: number
  revenue: number
  imageUrl?: string
}

export interface TopBrand {
  id: number
  name: string
  orderCount: number
  revenue: number
}

export interface TopCategory {
  id: number
  name: string
  orderCount: number
  revenue: number
}

