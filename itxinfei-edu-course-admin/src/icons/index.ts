import { createApp, type App } from 'vue'
import SvgIcon from '@/components/SvgIcon/index.vue' // svg组件

// 用 import.meta.glob 替代 webpack 的 require.context，按文件名注册 symbol
const modules = import.meta.glob('./svg/*.svg', {
  query: '?raw',
  import: 'default',
  eager: true
})

// 注入 symbol sprite，替代 svg-sprite-loader 的 <use xlink:href="#icon-xxx"> 引用
function buildSprite(): string {
  return Object.keys(modules).map(key => {
    const name = key.replace('./svg/', '').replace('.svg', '')
    const content = modules[key] as string
    const width = content.match(/width="(\d+)"/)?.[1] ?? '0'
    const height = content.match(/height="(\d+)"/)?.[1] ?? '0'
    const inner = content.replace(/^<\/?svg[^>]*>/, '')
    return `<symbol id="icon-${name}" viewBox="0 0 ${width} ${height}">${inner}</symbol>`
  }).join('')
}

export function registerSvgIcons(app: App) {
  app.component('svg-icon', SvgIcon)
  const el = document.createElement('div')
  el.style.display = 'none'
  el.innerHTML = buildSprite()
  document.body.insertBefore(el, document.body.firstChild)
}

export default registerSvgIcons
