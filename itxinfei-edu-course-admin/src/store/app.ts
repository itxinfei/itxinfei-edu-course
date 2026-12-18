import { defineStore } from 'pinia'
import { ref } from 'vue'
import Cookies from 'js-cookie'

export const useAppStore = defineStore('app', () => {
  // 原逻辑：opened = !+cookie，cookie 为 '1' 时收起，其余（含无 cookie）展开
  const sidebar = {
    opened: Cookies.get('sidebarStatus') !== '1',
    withoutAnimation: false
  }
  const device = ref<'desktop' | 'mobile'>('desktop')

  const toggleSideBar = () => {
    if (sidebar.opened) {
      Cookies.set('sidebarStatus', '1')
    } else {
      Cookies.set('sidebarStatus', '0')
    }
    sidebar.opened = !sidebar.opened
    sidebar.withoutAnimation = false
  }

  const closeSideBar = (withoutAnimation: boolean) => {
    Cookies.set('sidebarStatus', '1')
    sidebar.opened = false
    sidebar.withoutAnimation = withoutAnimation
  }

  const toggleDevice = (d: 'desktop' | 'mobile') => {
    device.value = d
  }

  return { sidebar, device, toggleSideBar, closeSideBar, toggleDevice }
})
