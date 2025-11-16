import { ref, onMounted } from 'vue'

declare global {
  interface Window {
    grecaptcha: {
      ready: (callback: () => void) => void
      execute: (siteKey: string, options: { action: string }) => Promise<string>
    }
  }
}

const SITE_KEY = import.meta.env.VITE_RECAPTCHA_SITE_KEY || ''
const RECAPTCHA_ENABLED = import.meta.env.VITE_RECAPTCHA_ENABLED === 'true'

let scriptLoaded = false
let scriptLoading = false

const loadRecaptchaScript = (): Promise<void> => {
  return new Promise((resolve, reject) => {
    if (window.grecaptcha) {
      resolve()
      return
    }

    if (scriptLoaded) {
      resolve()
      return
    }

    if (scriptLoading) {
      // Wait for existing load
      const checkInterval = setInterval(() => {
        if (window.grecaptcha) {
          clearInterval(checkInterval)
          resolve()
        }
      }, 100)
      return
    }

    scriptLoading = true
    const script = document.createElement('script')
    script.src = 'https://www.google.com/recaptcha/api.js?render=' + SITE_KEY
    script.async = true
    script.defer = true
    script.onload = () => {
      scriptLoaded = true
      scriptLoading = false
      resolve()
    }
    script.onerror = () => {
      scriptLoading = false
      reject(new Error('Failed to load reCAPTCHA script'))
    }
    document.head.appendChild(script)
  })
}

export const useRecaptcha = () => {
  const isReady = ref(false)

  onMounted(async () => {
    if (!RECAPTCHA_ENABLED || !SITE_KEY) {
      isReady.value = true
      return
    }

    try {
      await loadRecaptchaScript()
      isReady.value = true
    } catch (error) {
      console.error('Error loading reCAPTCHA:', error)
      isReady.value = true // Continue anyway
    }
  })

  const executeRecaptcha = async (action: string = 'submit'): Promise<string | null> => {
    if (!RECAPTCHA_ENABLED || !SITE_KEY) {
      // In development, return null if not configured
      return null
    }

    if (!window.grecaptcha) {
      await loadRecaptchaScript()
    }

    try {
      return new Promise((resolve) => {
        window.grecaptcha.ready(() => {
          window.grecaptcha
            .execute(SITE_KEY, { action })
            .then((token) => {
              resolve(token)
            })
            .catch((error) => {
              console.error('reCAPTCHA execution error:', error)
              resolve(null)
            })
        })
      })
    } catch (error) {
      console.error('Error executing reCAPTCHA:', error)
      return null
    }
  }

  return {
    isReady,
    executeRecaptcha
  }
}

