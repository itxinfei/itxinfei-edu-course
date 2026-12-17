import { onBeforeMount, onMounted, onUnmounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import { useAppStore } from '@/store/app'

// 原 ResizeHandler mixin 迁移：Layout 挂载时注册 resize 监听，移动端自动收起侧栏
export function useResizeHandler() {
  const appStore = useAppStore()
  const route = useRoute()

  const { body } = document
  const WIDTH = 1024
  const RATIO = 3

  const isMobile = () => {
    const rect = body.getBoundingClientRect()
    return rect.width - RATIO < WIDTH
  }

  const resizeHandler = () => {
    if (!document.hidden) {
      const mobile = isMobile()
      appStore.toggleDevice(mobile ? 'mobile' : 'desktop')

      if (mobile) {
        appStore.closeSideBar(true)
      }
    }
  }

  watch(route, () => {
    if (appStore.device === 'mobile' && appStore.sidebar.opened) {
      appStore.closeSideBar(false)
    }
  })

  onBeforeMount(() => {
    window.addEventListener('resize', resizeHandler)
  })

  onMounted(() => {
    if (isMobile()) {
      appStore.toggleDevice('mobile')
      appStore.closeSideBar(true)
    }
  })

  onUnmounted(() => {
    window.removeEventListener('resize', resizeHandler)
  })
}
