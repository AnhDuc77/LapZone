// App Types
export interface Product {
  id: number
  name: string
  description: string
  price: number
  image: string
  category: string
  brand: string
  specifications: ProductSpec[]
}

export interface ProductSpec {
  name: string
  value: string
}

export interface CartItem {
  id: number
  productId: number
  name: string
  description: string
  price: number
  quantity: number
  image: string
}

export interface User {
  id: number
  name: string
  email: string
  phone: string
  address: string
}

export interface Order {
  id: string
  userId: number
  items: CartItem[]
  total: number
  status: OrderStatus
  createdAt: string
  updatedAt: string
}

export type OrderStatus = 'pending' | 'processing' | 'shipped' | 'delivered' | 'cancelled'

export interface ApiResponse<T> {
  success: boolean
  data: T
  message?: string
}

