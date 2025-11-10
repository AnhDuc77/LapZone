// App Composables
import { ref, computed } from 'vue'
import { cartService } from '../services'
import type { CartItem } from '../types'

export function useCart() {
  const cartItems = ref<CartItem[]>(cartService.getCartItems())
  
  const addToCart = (product: any, quantity: number = 1) => {
    cartService.addToCart(product, quantity)
    cartItems.value = cartService.getCartItems()
  }
  
  const removeFromCart = (itemId: number) => {
    cartService.removeFromCart(itemId)
    cartItems.value = cartService.getCartItems()
  }
  
  const updateQuantity = (itemId: number, quantity: number) => {
    cartService.updateQuantity(itemId, quantity)
    cartItems.value = cartService.getCartItems()
  }
  
  const clearCart = () => {
    cartService.clearCart()
    cartItems.value = cartService.getCartItems()
  }
  
  const totalPrice = computed(() => cartService.getTotalPrice())
  const itemCount = computed(() => cartItems.value.reduce((total, item) => total + item.quantity, 0))
  
  return {
    cartItems,
    addToCart,
    removeFromCart,
    updateQuantity,
    clearCart,
    totalPrice,
    itemCount
  }
}

export function useFormatPrice() {
  return (price: number): string => {
    return new Intl.NumberFormat('vi-VN', {
      style: 'currency',
      currency: 'VND'
    }).format(price)
  }
}

export function useTheme() {
  const isDark = ref(false)
  
  const toggleTheme = () => {
    isDark.value = !isDark.value
    updateTheme()
  }
  
  const updateTheme = () => {
    if (isDark.value) {
      document.documentElement.classList.add('dark')
      localStorage.setItem('theme', 'dark')
    } else {
      document.documentElement.classList.remove('dark')
      localStorage.setItem('theme', 'light')
    }
  }
  
  const initTheme = () => {
    const savedTheme = localStorage.getItem('theme')
    const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches
    
    if (savedTheme === 'dark' || (!savedTheme && prefersDark)) {
      isDark.value = true
      document.documentElement.classList.add('dark')
    } else {
      isDark.value = false
      document.documentElement.classList.remove('dark')
    }
  }
  
  return {
    isDark,
    toggleTheme,
    initTheme
  }
}