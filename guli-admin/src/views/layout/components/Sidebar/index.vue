<template>
  <el-scrollbar wrap-class="scrollbar-wrapper">
    <el-menu
      :show-timeout="200"
      :default-active="route.path"
      :collapse="isCollapse"
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF">
      <sidebar-item v-for="routeItem in routes" :key="routeItem.path" :item="routeItem" :base-path="routeItem.path" />
    </el-menu>
  </el-scrollbar>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { storeToRefs } from 'pinia'
import { useRoute, useRouter } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import { useAppStore } from '@/store/app'
import SidebarItem from './SidebarItem.vue'

const appStore = useAppStore()
const { sidebar } = storeToRefs(appStore)
const route = useRoute()
const router = useRouter()

const routes = computed<readonly RouteRecordRaw[]>(() => router.options.routes)

const isCollapse = computed(() => !sidebar.value.opened)
</script>
