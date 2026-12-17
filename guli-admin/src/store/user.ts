import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, logout, getInfo } from '@/api/login'
import { getToken, setToken, removeToken } from '@/utils/auth'

export interface UserInfo {
  token: string
  name: string
  avatar: string
}

export const useUserStore = defineStore('user', () => {
  const token = ref(getToken() || '')
  const name = ref('')
  const avatar = ref('')
  const roles = ref<string[]>([])

  // 登录
  const loginAction = (userInfo: { username: string; password: string }) => {
    const username = userInfo.username.trim()
    return login(username, userInfo.password).then((response: any) => {
      const data = response.data
      setToken(data.token)
      token.value = data.token
    })
  }

  // 获取用户信息
  const getInfoAction = () => {
    return getInfo(token.value).then((response: any) => {
      const data = response.data
      if (data.roles && data.roles.length > 0) { // 验证返回的roles是否是一个非空数组
        roles.value = data.roles
      } else {
        return Promise.reject(new Error('getInfo: roles must be a non-null array !'))
      }
      name.value = data.name
      avatar.value = data.avatar
      return response
    })
  }

  // 登出
  const logoutAction = () => {
    return logout().then(() => {
      token.value = ''
      roles.value = []
      removeToken()
    })
  }

  // 前端 登出
  const fedLogOut = () => {
    token.value = ''
    removeToken()
  }

  return { token, name, avatar, roles, loginAction, getInfoAction, logoutAction, fedLogOut }
})
