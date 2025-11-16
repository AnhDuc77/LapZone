<template>
  <Teleport to="body">
    <Transition name="modal">
      <div v-if="isVisible" class="fixed inset-0 z-[10000] flex items-center justify-center p-4" @click.self="handleCancel">
        <div class="bg-white dark:bg-gray-800 rounded-xl shadow-2xl max-w-md w-full border border-gray-200 dark:border-gray-700 overflow-hidden">
          <!-- Header -->
          <div class="px-6 py-4 border-b border-gray-200 dark:border-gray-700 bg-gradient-to-r from-blue-50 to-indigo-50 dark:from-blue-900/20 dark:to-indigo-900/20">
            <div class="flex items-center space-x-3">
              <div :class="[
                'flex-shrink-0 w-10 h-10 rounded-full flex items-center justify-center',
                getIconClass()
              ]">
                <svg v-if="confirmOptions.type === 'danger'" class="w-5 h-5 text-red-600 dark:text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path>
                </svg>
                <svg v-else class="w-5 h-5 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
                </svg>
              </div>
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
                {{ confirmOptions.title }}
              </h3>
            </div>
          </div>
          
          <!-- Content -->
          <div class="px-6 py-4">
            <p class="text-sm text-gray-600 dark:text-gray-300 leading-relaxed">
              {{ confirmOptions.message }}
            </p>
          </div>
          
          <!-- Actions -->
          <div class="px-6 py-4 bg-gray-50 dark:bg-gray-900/50 border-t border-gray-200 dark:border-gray-700 flex justify-end space-x-3">
            <button
              @click="handleCancel"
              class="px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 bg-white dark:bg-gray-800 border border-gray-300 dark:border-gray-600 rounded-lg hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors duration-200"
            >
              {{ confirmOptions.cancelText }}
            </button>
            <button
              @click="handleConfirm"
              :class="[
                'px-4 py-2 text-sm font-medium text-white rounded-lg transition-colors duration-200',
                confirmOptions.type === 'danger' 
                  ? 'bg-red-600 hover:bg-red-700 dark:bg-red-500 dark:hover:bg-red-600' 
                  : 'bg-blue-600 hover:bg-blue-700 dark:bg-blue-500 dark:hover:bg-blue-600'
              ]"
            >
              {{ confirmOptions.confirmText }}
            </button>
          </div>
        </div>
      </div>
    </Transition>
    
    <!-- Backdrop -->
    <Transition name="backdrop">
      <div v-if="isVisible" class="fixed inset-0 bg-black/50 dark:bg-black/70 z-[9999]" @click="handleCancel"></div>
    </Transition>
  </Teleport>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'

export interface ConfirmOptions {
  title?: string
  message: string
  type?: 'danger' | 'warning' | 'info'
  confirmText?: string
  cancelText?: string
  onConfirm?: () => void | Promise<void>
  onCancel?: () => void
}

const isVisible = ref(false)
const confirmOptions = ref<ConfirmOptions>({
  title: 'Xác nhận',
  message: '',
  type: 'info',
  confirmText: 'Xác nhận',
  cancelText: 'Hủy'
})

const getIconClass = () => {
  if (confirmOptions.value.type === 'danger') {
    return 'bg-red-100 dark:bg-red-900'
  }
  return 'bg-blue-100 dark:bg-blue-900'
}

const handleConfirm = async () => {
  if (confirmOptions.value.onConfirm) {
    await confirmOptions.value.onConfirm()
  }
  isVisible.value = false
}

const handleCancel = () => {
  if (confirmOptions.value.onCancel) {
    confirmOptions.value.onCancel()
  }
  isVisible.value = false
}

// Listen for confirm events
const handleConfirmEvent = (event: CustomEvent<ConfirmOptions>) => {
  confirmOptions.value = {
    title: event.detail.title || 'Xác nhận',
    message: event.detail.message,
    type: event.detail.type || 'info',
    confirmText: event.detail.confirmText || 'Xác nhận',
    cancelText: event.detail.cancelText || 'Hủy',
    onConfirm: event.detail.onConfirm,
    onCancel: event.detail.onCancel
  }
  isVisible.value = true
}

onMounted(() => {
  window.addEventListener('show-confirm', handleConfirmEvent as EventListener)
})

onUnmounted(() => {
  window.removeEventListener('show-confirm', handleConfirmEvent as EventListener)
})
</script>

<style scoped>
.modal-enter-active,
.modal-leave-active {
  transition: opacity 0.3s ease, transform 0.3s ease;
}

.modal-enter-from,
.modal-leave-to {
  opacity: 0;
  transform: scale(0.95);
}

.backdrop-enter-active,
.backdrop-leave-active {
  transition: opacity 0.3s ease;
}

.backdrop-enter-from,
.backdrop-leave-to {
  opacity: 0;
}
</style>

