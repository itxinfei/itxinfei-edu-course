import router from './router'
import { useUserStore } from './store/user'
import NProgress from 'nprogress' // Progress 进度条
import 'nprogress/nprogress.css' // Progress 进度条样式
import { ElMessage } from 'element-plus'
import { getToken } from '@/utils/auth' // 验权

const whiteList = ['/login'] // 不重定向白名单

router.beforeEach((to, _from, next) => {
  NProgress.start()
  const userStore = useUserStore()
  if (getToken()) {
    if (to.path === '/login') {
      next({ path: '/' })
      NProgress.done() // if current page is dashboard will not trigger	afterEach hook, so manually handle it
    } else {
      if (userStore.roles.length === 0) {
        userStore.getInfoAction().then(() => { // 拉取用户信息
          next()
        }).catch((err) => {
          userStore.fedLogOut()
          ElMessage.error(err || 'Verification failed, please login again')
          next({ path: '/' })
        })
      } else {
        next()
      }
    }
  } else {
    if (whiteList.indexOf(to.path) !== -1) {
      next()
    } else {
      next(`/login?redirect=${to.path}`) // 否则全部重定向到登录页
      NProgress.done()
    }
  }
})

router.afterEach(() => {
  NProgress.done() // 结束Progress
})
