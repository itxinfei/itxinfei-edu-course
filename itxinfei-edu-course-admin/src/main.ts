import { createApp } from 'vue'

import 'normalize.css/normalize.css' // A modern alternative to CSS resets

import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'

import '@/styles/index.scss' // global css
import '@/tokens.css' // 语义 token 入口（品牌色等）
import '@/theme/lib-bridge.css' // Element Plus 覆盖 --el-* 接品牌 token

import App from './App.vue'
import router from './router'
import { setupStore } from './store'

import { registerSvgIcons } from '@/icons' // icon
import '@/permission' // permission control

const app = createApp(App)

app.use(ElementPlus)
app.use(router)
app.use(setupStore())
registerSvgIcons(app)

app.mount('#app')
