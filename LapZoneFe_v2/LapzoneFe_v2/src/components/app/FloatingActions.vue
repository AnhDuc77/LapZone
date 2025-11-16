<template>
  <div class="fixed bottom-6 right-6 z-50 flex flex-col gap-3">
    <!-- Phone Button -->
    <a
      href="tel:19001234"
      class="group relative flex items-center justify-center w-14 h-14 bg-green-500 hover:bg-green-600 text-white rounded-full shadow-lg hover:shadow-xl transition-all duration-300 transform hover:scale-110 animate-bounce"
      title="Gọi hotline: 1900 1234"
    >
      <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"></path>
      </svg>
      <span class="absolute -left-2 top-1/2 -translate-y-1/2 -translate-x-full mr-2 px-3 py-1.5 bg-gray-900 text-white text-sm rounded-lg opacity-0 group-hover:opacity-100 transition-opacity duration-200 whitespace-nowrap">
        1900 1234
      </span>
    </a>

    <!-- Zalo Button -->
    <a
      href="https://zalo.me/lapzone"
      target="_blank"
      rel="noopener noreferrer"
      class="group relative flex items-center justify-center w-14 h-14 bg-[#0068FF] hover:bg-[#0052CC] text-white rounded-full shadow-lg hover:shadow-xl transition-all duration-300 transform hover:scale-110"
      title="Chat Zalo"
    >
      <MessageSquare class="w-7 h-7" />
      <span class="absolute -left-2 top-1/2 -translate-y-1/2 -translate-x-full mr-2 px-3 py-1.5 bg-gray-900 text-white text-sm rounded-lg opacity-0 group-hover:opacity-100 transition-opacity duration-200 whitespace-nowrap">
        Chat Zalo
      </span>
    </a>

    <!-- Messenger Button -->
    <a
      href="https://m.me/lapzone"
      target="_blank"
      rel="noopener noreferrer"
      class="group relative flex items-center justify-center w-14 h-14 bg-[#0084FF] hover:bg-[#0066CC] text-white rounded-full shadow-lg hover:shadow-xl transition-all duration-300 transform hover:scale-110"
      title="Chat Messenger"
    >
      <MessageCircle class="w-7 h-7" />
      <span class="absolute -left-2 top-1/2 -translate-y-1/2 -translate-x-full mr-2 px-3 py-1.5 bg-gray-900 text-white text-sm rounded-lg opacity-0 group-hover:opacity-100 transition-opacity duration-200 whitespace-nowrap">
        Chat Messenger
      </span>
    </a>
  </div>
</template>

<script setup lang="ts">
import { MessageCircle, MessageSquare } from 'lucide-vue-next'
</script>

<style scoped>
@keyframes bounce {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

.animate-bounce {
  animation: bounce 2s infinite;
}
</style>

