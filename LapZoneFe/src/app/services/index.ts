// App Services
import type { Product, CartItem, User, Order, ApiResponse } from '../types'

class ProductService {
  async getProducts(): Promise<Product[]> {
    // Mock data for now
    return [
      {
        id: 1,
        name: 'MacBook Pro M3',
        description: 'Laptop Apple MacBook Pro 14 inch với chip M3',
        price: 45000000,
        image: '/images/product/product-01.jpg',
        category: 'laptop',
        brand: 'Apple',
        specifications: [
          { name: 'CPU', value: 'Apple M3' },
          { name: 'RAM', value: '16GB' },
          { name: 'Storage', value: '512GB SSD' },
          { name: 'Display', value: '14 inch Retina' }
        ]
      },
      {
        id: 2,
        name: 'Dell XPS 13',
        description: 'Laptop Dell XPS 13 Ultrabook cao cấp',
        price: 25000000,
        image: '/images/product/product-02.jpg',
        category: 'laptop',
        brand: 'Dell',
        specifications: [
          { name: 'CPU', value: 'Intel Core i7' },
          { name: 'RAM', value: '16GB' },
          { name: 'Storage', value: '512GB SSD' },
          { name: 'Display', value: '13.4 inch 4K' }
        ]
      }
    ]
  }

  async getProductById(id: number): Promise<Product | null> {
    const products = await this.getProducts()
    return products.find(p => p.id === id) || null
  }
}

class CartService {
  private cartItems: CartItem[] = []

  getCartItems(): CartItem[] {
    return this.cartItems
  }

  addToCart(product: Product, quantity: number = 1): void {
    const existingItem = this.cartItems.find(item => item.productId === product.id)
    
    if (existingItem) {
      existingItem.quantity += quantity
    } else {
      this.cartItems.push({
        id: Date.now(),
        productId: product.id,
        name: product.name,
        description: product.description,
        price: product.price,
        quantity,
        image: product.image
      })
    }
  }

  removeFromCart(itemId: number): void {
    this.cartItems = this.cartItems.filter(item => item.id !== itemId)
  }

  updateQuantity(itemId: number, quantity: number): void {
    const item = this.cartItems.find(item => item.id === itemId)
    if (item) {
      item.quantity = quantity
    }
  }

  clearCart(): void {
    this.cartItems = []
  }

  getTotalPrice(): number {
    return this.cartItems.reduce((total, item) => total + (item.price * item.quantity), 0)
  }
}

class UserService {
  async getCurrentUser(): Promise<User> {
    // Mock user data
    return {
      id: 1,
      name: 'Nguyễn Văn A',
      email: 'nguyenvana@email.com',
      phone: '0123456789',
      address: '123 Đường ABC, Quận XYZ, TP.HCM'
    }
  }

  async updateUser(userData: Partial<User>): Promise<User> {
    // Mock update
    const currentUser = await this.getCurrentUser()
    return { ...currentUser, ...userData }
  }
}

class OrderService {
  async createOrder(cartItems: CartItem[], userId: number): Promise<Order> {
    // Mock order creation
    const order: Order = {
      id: `ORD${Date.now()}`,
      userId,
      items: [...cartItems],
      total: cartItems.reduce((total, item) => total + (item.price * item.quantity), 0),
      status: 'pending',
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString()
    }
    
    return order
  }

  async getUserOrders(userId: number): Promise<Order[]> {
    // Mock orders
    return [
      {
        id: 'ORD001',
        userId,
        items: [],
        total: 70000000,
        status: 'delivered',
        createdAt: '2024-10-15T00:00:00Z',
        updatedAt: '2024-10-15T00:00:00Z'
      }
    ]
  }
}

// Export service instances
export const productService = new ProductService()
export const cartService = new CartService()
export const userService = new UserService()
export const orderService = new OrderService()

