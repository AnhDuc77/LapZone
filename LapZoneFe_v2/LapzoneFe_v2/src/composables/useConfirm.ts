export interface ConfirmOptions {
  title?: string
  message: string
  type?: 'danger' | 'warning' | 'info'
  confirmText?: string
  cancelText?: string
}

export const useConfirm = () => {
  const showConfirm = (options: ConfirmOptions): Promise<boolean> => {
    return new Promise((resolve) => {
      const event = new CustomEvent('show-confirm', {
        detail: {
          ...options,
          onConfirm: () => {
            resolve(true)
          },
          onCancel: () => {
            resolve(false)
          }
        }
      })
      
      window.dispatchEvent(event)
    })
  }
  
  return {
    confirm: showConfirm
  }
}

