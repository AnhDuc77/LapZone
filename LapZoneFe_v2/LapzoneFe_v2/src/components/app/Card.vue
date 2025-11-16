<template>
  <div :class="cardClasses">
    <slot />
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'

interface Props {
  padding?: 'none' | 'sm' | 'md' | 'lg'
  shadow?: 'none' | 'sm' | 'md' | 'lg'
  rounded?: 'none' | 'sm' | 'md' | 'lg' | 'xl' | '2xl'
  hover?: boolean
  className?: string
}

const props = withDefaults(defineProps<Props>(), {
  padding: 'md',
  shadow: 'none',
  rounded: '2xl',
  hover: false
})

const cardClasses = computed(() => {
  const baseClasses = [
    'border border-gray-200 bg-white dark:border-gray-800 dark:bg-white/[0.03]'
  ]

  // Padding classes
  const paddingClasses = {
    none: '',
    sm: 'p-4',
    md: 'p-6',
    lg: 'p-8'
  }

  // Shadow classes
  const shadowClasses = {
    none: '',
    sm: 'shadow-sm',
    md: 'shadow-md',
    lg: 'shadow-lg'
  }

  // Rounded classes
  const roundedClasses = {
    none: '',
    sm: 'rounded-sm',
    md: 'rounded-md',
    lg: 'rounded-lg',
    xl: 'rounded-xl',
    '2xl': 'rounded-2xl'
  }

  // Hover effect
  const hoverClasses = props.hover ? 'hover:shadow-lg transition-all duration-300 hover:scale-[1.02]' : ''

  return [
    ...baseClasses,
    paddingClasses[props.padding],
    shadowClasses[props.shadow],
    roundedClasses[props.rounded],
    hoverClasses,
    props.className || ''
  ].join(' ')
})
</script>

