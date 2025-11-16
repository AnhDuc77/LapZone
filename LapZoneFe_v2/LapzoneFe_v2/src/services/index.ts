// Services Layer
import type { Product, CartItem, User, Order, ApiResponse, DashboardStats, Statistics, StatisticsRequest } from '../types'

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

class ApiService {
  private getAuthToken(): string | null {
    return localStorage.getItem('token')
  }

  private async request<T>(
    endpoint: string,
    options: RequestInit = {}
  ): Promise<ApiResponse<T>> {
    const token = this.getAuthToken()
    const headers: HeadersInit = {
      'Content-Type': 'application/json',
      ...options.headers,
    }

    if (token) {
      headers['Authorization'] = `Bearer ${token}`
    }

    try {
      const response = await fetch(`${API_BASE_URL}${endpoint}`, {
        ...options,
        headers,
      })

      const data = await response.json()

      if (!response.ok) {
        if (response.status === 403) {
          throw new Error('Bạn không có quyền truy cập. Vui lòng đăng nhập lại.')
        } else if (response.status === 401) {
          throw new Error('Phiên đăng nhập đã hết hạn. Vui lòng đăng nhập lại.')
        }
        throw new Error(data.message || `Request failed with status ${response.status}`)
      }

      return data
    } catch (error) {
      console.error('API Error:', error)
      throw error
    }
  }

  async get<T>(endpoint: string): Promise<ApiResponse<T>> {
    return this.request<T>(endpoint, { method: 'GET' })
  }

  async post<T>(endpoint: string, body?: any): Promise<ApiResponse<T>> {
    return this.request<T>(endpoint, {
      method: 'POST',
      body: JSON.stringify(body),
    })
  }

  async put<T>(endpoint: string, body?: any): Promise<ApiResponse<T>> {
    return this.request<T>(endpoint, {
      method: 'PUT',
      body: JSON.stringify(body),
    })
  }

  async delete<T>(endpoint: string): Promise<ApiResponse<T>> {
    return this.request<T>(endpoint, { method: 'DELETE' })
  }

  async uploadFile<T>(endpoint: string, file: File, additionalData?: Record<string, any>): Promise<ApiResponse<T>> {
    const token = this.getAuthToken()
    const formData = new FormData()
    formData.append('file', file)
    
    if (additionalData) {
      Object.keys(additionalData).forEach(key => {
        formData.append(key, additionalData[key])
      })
    }

    const headers: HeadersInit = {}
    if (token) {
      headers['Authorization'] = `Bearer ${token}`
    }

    try {
      const response = await fetch(`${API_BASE_URL}${endpoint}`, {
        method: 'POST',
        headers,
        body: formData,
      })

      const data = await response.json()

      if (!response.ok) {
        throw new Error(data.message || 'Upload failed')
      }

      return data
    } catch (error) {
      console.error('Upload Error:', error)
      throw error
    }
  }
}

const apiService = new ApiService()

class AuthService {
  async login(email: string, password: string): Promise<{ token: string, user: User }> {
    const response = await apiService.post<{ token: string, type: string, user: User }>(`/auth/login`, { email, password })
    if (response.data.token) {
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.user))
      localStorage.setItem('isLoggedIn', 'true')
    }
    return { token: response.data.token, user: response.data.user }
  }

  async register(data: {
    email: string
    password: string
    name: string
    phone?: string
  }): Promise<{ token: string, user: User }> {
    const response = await apiService.post<{ token: string, type: string, user: User }>(`/auth/register`, data)
    if (response.data.token) {
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.user))
      localStorage.setItem('isLoggedIn', 'true')
    }
    return { token: response.data.token, user: response.data.user }
  }

  async forgotPassword(email: string): Promise<void> {
    await apiService.post(`/auth/forgot-password`, { email })
  }

  async resetPassword(token: string, password: string): Promise<void> {
    await apiService.post(`/auth/reset-password`, { token, password })
  }

  async verifyEmail(token: string): Promise<void> {
    await apiService.post(`/auth/verify-email?token=${token}`)
  }

  logout(): void {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    localStorage.setItem('isLoggedIn', 'false')
  }

  isAuthenticated(): boolean {
    return !!localStorage.getItem('token')
  }

  getToken(): string | null {
    return localStorage.getItem('token')
  }

  getCurrentUser(): User | null {
    const userStr = localStorage.getItem('user')
    return userStr ? JSON.parse(userStr) : null
  }

  saveAuthData(token: string, user: User): void {
    localStorage.setItem('token', token)
    localStorage.setItem('user', JSON.stringify(user))
    localStorage.setItem('isLoggedIn', 'true')
  }
}

class ProductService {
  async getProducts(page: number = 0, size: number = 12): Promise<{ content: Product[], totalPages: number, totalElements: number }> {
    const response = await apiService.get<{ content: Product[], totalPages: number, totalElements: number }>(`/products?page=${page}&size=${size}`)
    // Backend returns ApiResponse<Page<ProductDto>>, so data is nested
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load products')
  }

  async getProductById(id: number): Promise<Product> {
    const response = await apiService.get<Product>(`/products/${id}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load product')
  }

  async searchProducts(keyword: string, page: number = 0, size: number = 12): Promise<{ content: Product[], totalPages: number, totalElements: number }> {
    const response = await apiService.get<{ content: Product[], totalPages: number, totalElements: number }>(`/products/search?keyword=${encodeURIComponent(keyword)}&page=${page}&size=${size}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to search products')
  }

  async filterProducts(filters: {
    brandId?: number
    minPrice?: number
    maxPrice?: number
    categoryId?: number
    page?: number
    size?: number
  }): Promise<{ content: Product[], totalPages: number, totalElements: number }> {
    const params = new URLSearchParams()
    if (filters.brandId) params.append('brandId', filters.brandId.toString())
    if (filters.minPrice) params.append('minPrice', filters.minPrice.toString())
    if (filters.maxPrice) params.append('maxPrice', filters.maxPrice.toString())
    if (filters.categoryId) params.append('categoryId', filters.categoryId.toString())
    params.append('page', (filters.page || 0).toString())
    params.append('size', (filters.size || 12).toString())

    const response = await apiService.get<{ content: Product[], totalPages: number, totalElements: number }>(`/products/filter?${params.toString()}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to filter products')
  }

  async getFeaturedProducts(): Promise<Product[]> {
    const response = await apiService.get<Product[]>(`/products/featured`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load featured products')
  }

  async getBestSellingProducts(): Promise<Product[]> {
    const response = await apiService.get<Product[]>(`/products/bestselling`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load best selling products')
  }

  async createProduct(product: Partial<Product>): Promise<Product> {
    const response = await apiService.post<Product>(`/products`, product)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create product')
  }

  async updateProduct(id: number, product: Partial<Product>): Promise<Product> {
    const response = await apiService.put<Product>(`/products/${id}`, product)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update product')
  }

  async deleteProduct(id: number): Promise<void> {
    await apiService.delete(`/products/${id}`)
  }

  async uploadProductImage(productId: number, file: File): Promise<string> {
    const response = await apiService.uploadFile<{ url: string }>(`/upload/product-image?productId=${productId}`, file)
    return response.data.url
  }

  async uploadProductImages(productId: number, files: File[]): Promise<string[]> {
    const formData = new FormData()
    files.forEach(file => formData.append('files', file))
    formData.append('productId', productId.toString())

    const token = authService.getToken()
    const headers: HeadersInit = {}
    if (token) {
      headers['Authorization'] = `Bearer ${token}`
    }

    try {
      const response = await fetch(`${API_BASE_URL}/upload/product-images`, {
        method: 'POST',
        headers,
        body: formData,
      })

      const data = await response.json()

      if (!response.ok) {
        throw new Error(data.message || 'Upload failed')
      }

      return data.data || []
    } catch (error) {
      console.error('Upload Error:', error)
      throw error
    }
  }

  async setPrimaryImage(imageId: number): Promise<string> {
    const response = await apiService.put<string>(`/upload/product-images/${imageId}/primary`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to set primary image')
  }

  async setPrimaryImageByUrl(productId: number, imageUrl: string): Promise<string> {
    const response = await apiService.put<string>(`/upload/product-images/set-primary?productId=${productId}&imageUrl=${encodeURIComponent(imageUrl)}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to set primary image')
  }
}

interface Brand {
  id: number
  name: string
  description?: string
  logo?: string
  website?: string
  createdAt?: string
  updatedAt?: string
}

class BrandService {
  async getAllBrands(limit?: number): Promise<Brand[]> {
    const url = limit ? `/brands?limit=${limit}` : `/brands`
    const response = await apiService.get<Brand[]>(url)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load brands')
  }

  async getBrandById(id: number): Promise<Brand> {
    const response = await apiService.get<Brand>(`/brands/${id}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load brand')
  }

  async getBrandByName(name: string): Promise<Brand> {
    const response = await apiService.get<Brand>(`/brands/name/${encodeURIComponent(name)}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load brand')
  }

  async createBrand(brandData: { name: string, description?: string, logo?: string, website?: string }): Promise<Brand> {
    const response = await apiService.post<Brand>(`/brands`, brandData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create brand')
  }

  async updateBrand(id: number, brandData: { name: string, description?: string, logo?: string, website?: string }): Promise<Brand> {
    const response = await apiService.put<Brand>(`/brands/${id}`, brandData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update brand')
  }

  async deleteBrand(id: number): Promise<void> {
    const response = await apiService.delete(`/brands/${id}`)
    if (!response.success) {
      throw new Error(response.message || 'Failed to delete brand')
    }
  }
}

interface Category {
  id: number
  name: string
  description?: string
  image?: string
  createdAt?: string
  updatedAt?: string
}

class CategoryService {
  async getAllCategories(): Promise<Category[]> {
    const response = await apiService.get<Category[]>(`/categories`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load categories')
  }

  async getCategoryById(id: number): Promise<Category> {
    const response = await apiService.get<Category>(`/categories/${id}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load category')
  }

  async createCategory(categoryData: { name: string, description?: string, image?: string }): Promise<Category> {
    const response = await apiService.post<Category>(`/categories`, categoryData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create category')
  }

  async updateCategory(id: number, categoryData: { name: string, description?: string, image?: string }): Promise<Category> {
    const response = await apiService.put<Category>(`/categories/${id}`, categoryData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update category')
  }

  async deleteCategory(id: number): Promise<void> {
    const response = await apiService.delete(`/categories/${id}`)
    if (!response.success) {
      throw new Error(response.message || 'Failed to delete category')
    }
  }
}

class CartService {
  async getCartItems(): Promise<CartItem[]> {
    const response = await apiService.get<CartItem[]>(`/cart`)
    return response.data || []
  }

  async addToCart(productId: number, variantId: number | null = null, quantity: number = 1): Promise<CartItem> {
    const url = variantId 
      ? `/cart/add?productId=${productId}&variantId=${variantId}&quantity=${quantity}`
      : `/cart/add?productId=${productId}&quantity=${quantity}`
    const response = await apiService.post<CartItem>(url)
    return response.data
  }

  async removeFromCart(cartId: number): Promise<void> {
    await apiService.delete(`/cart/${cartId}`)
  }

  async updateQuantity(cartId: number, quantity: number): Promise<CartItem> {
    const response = await apiService.put<CartItem>(`/cart/${cartId}?quantity=${quantity}`)
    return response.data
  }

  async clearCart(): Promise<void> {
    await apiService.delete(`/cart/clear`)
  }

  async getCartCount(): Promise<number> {
    const response = await apiService.get<number>(`/cart/count`)
    return response.data || 0
  }

  async getTotalPrice(): Promise<number> {
    const items = await this.getCartItems()
    return items.reduce((total, item) => total + (item.price * item.quantity), 0)
  }
}

class ReviewService {
  async getProductReviews(productId: number, page: number = 0, size: number = 10): Promise<{ content: any[], totalPages: number, totalElements: number }> {
    const response = await apiService.get<{ content: any[], totalPages: number, totalElements: number }>(`/reviews/product/${productId}?page=${page}&size=${size}`)
    return response.data
  }

  async createReview(productId: number, rating: number, comment: string): Promise<any> {
    const response = await apiService.post(`/reviews/product/${productId}`, { rating, comment })
    return response.data
  }

  async markHelpful(reviewId: number): Promise<void> {
    await apiService.post(`/reviews/${reviewId}/helpful`)
  }
}

class QuestionService {
  async getProductQuestions(productId: number, page: number = 0, size: number = 10): Promise<{ content: any[], totalPages: number }> {
    const response = await apiService.get<{ content: any[], totalPages: number }>(`/questions/product/${productId}?page=${page}&size=${size}`)
    return response.data
  }

  async createQuestion(productId: number, question: string): Promise<any> {
    const response = await apiService.post(`/questions`, { productId, question })
    return response.data
  }

  async answerQuestion(questionId: number, answer: string): Promise<any> {
    const response = await apiService.post(`/questions/${questionId}/answer`, { answer })
    return response.data
  }

  async markHelpful(questionId: number): Promise<void> {
    await apiService.post(`/questions/${questionId}/helpful`)
  }
}

class OrderService {
  async createOrder(orderData: any): Promise<Order> {
    const response = await apiService.post<Order>(`/orders`, orderData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create order')
  }

  async getUserOrders(page: number = 0, size: number = 10): Promise<{ content: Order[], totalPages: number, totalElements: number }> {
    const response = await apiService.get<{ content: Order[], totalPages: number, totalElements: number }>(`/orders?page=${page}&size=${size}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load orders')
  }

  async getOrders(): Promise<Order[]> {
    const response = await apiService.get<Order[]>(`/orders`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async getOrderById(id: number): Promise<Order> {
    const response = await apiService.get<Order>(`/orders/${id}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load order')
  }

  async getOrderByOrderNumber(orderNumber: string): Promise<Order> {
    const response = await apiService.get<Order>(`/orders/track/${orderNumber}`)
    return response.data
  }

  // Admin methods
  async getAllOrders(page: number = 0, size: number = 20, status?: string, search?: string): Promise<{ content: Order[], totalPages: number, totalElements: number }> {
    let url = `/orders/admin/all?page=${page}&size=${size}`
    if (status) url += `&status=${status}`
    if (search) url += `&search=${encodeURIComponent(search)}`
    
    const response = await apiService.get<{ content: Order[], totalPages: number, totalElements: number }>(url)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load orders')
  }

  async updateOrderStatus(orderId: number, status: string): Promise<Order> {
    const response = await apiService.put<Order>(`/orders/admin/${orderId}/status`, { status })
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update order status')
  }

  async cancelOrder(orderId: number): Promise<Order> {
    const response = await apiService.put<Order>(`/orders/${orderId}/cancel`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to cancel order')
  }
}

class UserService {
  async getCurrentUser(): Promise<User> {
    const response = await apiService.get<User>(`/users/me`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load user data')
  }

  async updateUser(userData: Partial<User>): Promise<User> {
    const response = await apiService.put<User>(`/users/me`, userData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update user')
  }

  async updateProfile(userData: Partial<User>): Promise<User> {
    return this.updateUser(userData)
  }

  async uploadAvatar(file: File): Promise<string> {
    const formData = new FormData()
    formData.append('file', file)
    
    const token = authService.getToken()
    const headers: HeadersInit = {}
    if (token) {
      headers['Authorization'] = `Bearer ${token}`
    }

    try {
      const response = await fetch(`${API_BASE_URL}/upload/avatar`, {
        method: 'POST',
        headers,
        body: formData,
      })

      const data = await response.json()

      if (!response.ok) {
        throw new Error(data.message || 'Upload failed')
      }

      return data.data.url
    } catch (error) {
      console.error('Upload Error:', error)
      throw error
    }
  }

  async getAllUsers(): Promise<User[]> {
    const response = await apiService.get<User[]>(`/users`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load users')
  }

  async getUserById(id: number): Promise<User> {
    const response = await apiService.get<User>(`/users/${id}`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load user')
  }

  async createUser(userData: { email: string, password: string, name: string, phone?: string, role: string }): Promise<User> {
    const response = await apiService.post<User>(`/users`, userData)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create user')
  }

  async deleteUser(id: number): Promise<void> {
    const response = await apiService.delete(`/users/${id}`)
    if (!response.success) {
      throw new Error(response.message || 'Failed to delete user')
    }
  }
}

interface AddressDto {
  id?: number
  provinceCode: string
  provinceName: string
  districtCode: string
  districtName: string
  wardCode: string
  wardName: string
  streetAddress?: string
  recipientName?: string
  recipientPhone?: string
  isDefault?: boolean
}

interface CreateAddressRequest {
  provinceCode: string
  provinceName: string
  districtCode: string
  districtName: string
  wardCode: string
  wardName: string
  streetAddress?: string
  isDefault?: boolean
}

class AddressService {
  async getProvinces(): Promise<AddressDto[]> {
    const response = await apiService.get<AddressDto[]>(`/addresses/provinces`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async getDistricts(provinceCode: string): Promise<AddressDto[]> {
    const response = await apiService.get<AddressDto[]>(`/addresses/districts/${provinceCode}`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async getWards(districtCode: string): Promise<AddressDto[]> {
    const response = await apiService.get<AddressDto[]>(`/addresses/wards/${districtCode}`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async createAddress(data: CreateAddressRequest): Promise<AddressDto> {
    const response = await apiService.post<AddressDto>(`/addresses`, data)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to create address')
  }

  async getUserAddresses(): Promise<AddressDto[]> {
    const response = await apiService.get<AddressDto[]>(`/addresses/my-addresses`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async updateAddress(addressId: number, data: CreateAddressRequest): Promise<AddressDto> {
    const response = await apiService.put<AddressDto>(`/addresses/${addressId}`, data)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to update address')
  }

  async deleteAddress(addressId: number): Promise<void> {
    await apiService.delete(`/addresses/${addressId}`)
  }
}

interface Notification {
  id: number
  userId?: number
  type: string
  title: string
  message: string
  isRead: boolean
  readAt?: string
  actionUrl?: string
  isGlobal?: boolean
  createdAt: string
}

interface CreateNotificationRequest {
  userId?: number
  type: string
  title: string
  message: string
  actionUrl?: string
  isGlobal?: boolean
}

class NotificationService {
  async createNotification(data: CreateNotificationRequest): Promise<Notification | null> {
    const response = await apiService.post<Notification | null>(`/notifications`, data)
    if (response.success) {
      // Global notification returns null data, which is OK
      return response.data || null
    }
    throw new Error(response.message || 'Failed to create notification')
  }

  async getUserNotifications(page: number = 0, size: number = 20, adminView: boolean = false): Promise<{ content: Notification[], totalPages: number, totalElements: number }> {
    const url = adminView 
      ? `/notifications?page=${page}&size=${size}&adminView=true`
      : `/notifications?page=${page}&size=${size}`
    const response = await apiService.get<{ content: Notification[], totalPages: number, totalElements: number }>(url)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load notifications')
  }

  async getUnreadNotifications(): Promise<Notification[]> {
    const response = await apiService.get<Notification[]>(`/notifications/unread`)
    if (response.success && response.data) {
      return response.data
    }
    return []
  }

  async getUnreadCount(): Promise<number> {
    const response = await apiService.get<number>(`/notifications/unread-count`)
    if (response.success && response.data) {
      return response.data
    }
    return 0
  }

  async markAsRead(notificationId: number): Promise<Notification> {
    const response = await apiService.put<Notification>(`/notifications/${notificationId}/read`)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to mark notification as read')
  }

  async markAllAsRead(): Promise<void> {
    const response = await apiService.put(`/notifications/read-all`)
    if (!response.success) {
      throw new Error(response.message || 'Failed to mark all as read')
    }
  }
}

// Export service instances
class StatsService {
  async getDashboardStats(): Promise<DashboardStats> {
    const response = await apiService.get<DashboardStats>('/stats/dashboard')
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load dashboard stats')
  }

  async getStatistics(params: StatisticsRequest): Promise<Statistics> {
    const response = await apiService.post<Statistics>('/stats/statistics', params)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load statistics')
  }

  async getStatisticsByParams(period?: string, year?: number, month?: number, day?: number): Promise<Statistics> {
    const params = new URLSearchParams()
    if (period) params.append('period', period)
    if (year) params.append('year', year.toString())
    if (month) params.append('month', month.toString())
    if (day) params.append('day', day.toString())
    
    const url = `/stats/statistics${params.toString() ? '?' + params.toString() : ''}`
    const response = await apiService.get<Statistics>(url)
    if (response.success && response.data) {
      return response.data
    }
    throw new Error(response.message || 'Failed to load statistics')
  }
}

class ContactService {
  async submitContact(data: {
    name: string
    email: string
    phone?: string
    subject?: string
    message: string
    recaptchaToken?: string | null
  }): Promise<void> {
    await apiService.post('/contact', data)
  }
}

class SupportService {
  async submitSupport(data: {
    name: string
    email: string
    type: string
    subject: string
    message: string
    recaptchaToken?: string | null
  }): Promise<void> {
    await apiService.post('/support', data)
  }
}

export const authService = new AuthService()
export const productService = new ProductService()
export const brandService = new BrandService()
export const categoryService = new CategoryService()
export const cartService = new CartService()
export const reviewService = new ReviewService()
export const questionService = new QuestionService()
export const orderService = new OrderService()
export const userService = new UserService()
export const addressService = new AddressService()
export const notificationService = new NotificationService()
export const statsService = new StatsService()
export const contactService = new ContactService()
export const supportService = new SupportService()
export type { AddressDto, CreateAddressRequest, Brand, Category, Notification, CreateNotificationRequest }
export default apiService
