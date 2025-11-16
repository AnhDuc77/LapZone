import { ref, computed } from 'vue'
import type { CartItem } from '../types'
import apiService, { authService } from '../services'

// Global cart store
const cartItems = ref<CartItem[]>([])
const isLoading = ref(false)

export function useCartStore() {
  const loadCart = async () => {
    if (!authService.isAuthenticated()) {
      cartItems.value = []
      return
    }
    
    try {
      isLoading.value = true
      const response = await apiService.get<CartItem[]>('/cart')
      cartItems.value = response.data || []
    } catch (error) {
      console.error('Error loading cart:', error)
      cartItems.value = []
    } finally {
      isLoading.value = false
    }
  }
  
  const addToCart = async (productId: number, variantId: number | null = null, quantity: number = 1) => {
    try {
      await apiService.post(`/cart/add?productId=${productId}&variantId=${variantId || ''}&quantity=${quantity}`)
      await loadCart() // Reload cart after adding
    } catch (error) {
      console.error('Error adding to cart:', error)
      throw error
    }
  }
  
  const removeFromCart = async (cartId: number) => {
    try {
      await apiService.delete(`/cart/${cartId}`)
      await loadCart()
    } catch (error) {
      console.error('Error removing from cart:', error)
      throw error
    }
  }
  
  const updateQuantity = async (cartId: number, quantity: number) => {
    try {
      const response = await apiService.put<CartItem>(`/cart/${cartId}?quantity=${quantity}`)
      // Update local state instead of reloading entire cart
      if (response.success && response.data) {
        const index = cartItems.value.findIndex(item => item.id === cartId)
        if (index !== -1) {
          cartItems.value[index] = response.data
        }
      } else {
        // Fallback to reload if response format is unexpected
        await loadCart()
      }
    } catch (error) {
      console.error('Error updating quantity:', error)
      throw error
    }
  }
  
  const clearCart = async () => {
    try {
      await apiService.delete('/cart/clear')
      await loadCart()
    } catch (error) {
      console.error('Error clearing cart:', error)
      throw error
    }
  }
  
  const getCartCount = async (): Promise<number> => {
    if (!authService.isAuthenticated()) return 0
    try {
      const response = await apiService.get<number>('/cart/count')
      return response.data || 0
    } catch (error) {
      return 0
    }
  }
  
  const totalPrice = computed(() => {
    return cartItems.value.reduce((total, item) => total + (item.price * item.quantity), 0)
  })
  
  const itemCount = computed(() => {
    return cartItems.value.reduce((total, item) => total + item.quantity, 0)
  })
  
  return {
    cartItems,
    isLoading,
    addToCart,
    removeFromCart,
    updateQuantity,
    clearCart,
    loadCart,
    getCartCount,
    totalPrice,
    itemCount
  }
}

