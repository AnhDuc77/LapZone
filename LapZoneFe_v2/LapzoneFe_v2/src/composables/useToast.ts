import { ref } from 'vue'

export interface ToastOptions {
  type?: 'success' | 'error' | 'warning' | 'info'
  title?: string
  message: string
  duration?: number
}

const showToast = (options: ToastOptions) => {
  const event = new CustomEvent('show-toast', {
    detail: {
      type: options.type || 'info',
      title: options.title,
      message: options.message,
      duration: options.duration || 3000
    }
  })
  window.dispatchEvent(event)
}

export const useToast = () => {
  return {
    success: (message: string, title?: string) => {
      showToast({ type: 'success', message, title })
    },
    error: (message: string, title?: string) => {
      showToast({ type: 'error', message, title })
    },
    warning: (message: string, title?: string) => {
      showToast({ type: 'warning', message, title })
    },
    info: (message: string, title?: string) => {
      showToast({ type: 'info', message, title })
    },
    show: (options: ToastOptions) => {
      showToast(options)
    }
  }
}

