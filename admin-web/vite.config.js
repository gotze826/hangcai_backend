import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  base: '/admin/',
  build: {
    outDir: '../src/main/resources/static/admin'
  },
  server: {
    port: 3000,
    proxy: {
      '/admin': { target: 'http://localhost:8080', changeOrigin: true },
      '/home': { target: 'http://localhost:8080', changeOrigin: true },
      '/news': { target: 'http://localhost:8080', changeOrigin: true },
      '/mall': { target: 'http://localhost:8080', changeOrigin: true },
      '/v1': { target: 'http://localhost:8080', changeOrigin: true }
    }
  }
})
