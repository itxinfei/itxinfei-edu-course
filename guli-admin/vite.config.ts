import { defineConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

// https://vite.dev/config/
export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), '')
  return {
    plugins: [vue()],
    resolve: {
      alias: {
        '@': fileURLToPath(new URL('./src', import.meta.url))
      }
    },
    css: {
      preprocessorOptions: {
        // vite 自带 sass，编译期不再依赖 node-sass；默认即 modern API
        scss: {}
      }
    },
    server: {
      host: 'localhost',
      port: 9528,
      open: true,
      proxy: {}
    },
    build: {
      outDir: 'dist',
      sourcemap: false,
      assetsInlineLimit: 4096
    },
    define: {
      __VUE_OPTIONS_API__: false,
      __VUE_PROD_DEVTOOLS__: false
    }
  }
})
