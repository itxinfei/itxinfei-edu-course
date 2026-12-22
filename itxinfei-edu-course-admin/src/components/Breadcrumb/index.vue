<template>
  <el-breadcrumb class="app-breadcrumb" separator="/">
    <transition-group name="breadcrumb">
      <template v-for="(item, index) in levelList" :key="item.path">
        <el-breadcrumb-item v-if="item.meta?.title">
        <span v-if="item.redirect === 'noredirect' || index === levelList.length - 1" class="no-redirect">{{ item.meta.title }}</span>
        <a v-else @click.prevent="handleLink(item)">{{ item.meta.title }}</a>
        </el-breadcrumb-item>
      </template>
    </transition-group>
  </el-breadcrumb>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import pathToRegexp from 'path-to-regexp'

interface RouteLike {
  path: string
  name?: string
  redirect?: string
  meta?: { title?: string; icon?: string }
  params?: Record<string, unknown>
}

const route = useRoute()
const router = useRouter()
const levelList = ref<RouteLike[]>([])

const getBreadcrumb = () => {
  let matched = route.matched.filter(item => !!item.name) as RouteLike[]
  const first = matched[0]
  if (first && first.name !== 'dashboard') {
    matched = [{ path: '/dashboard', meta: { title: 'Dashboard' } } as RouteLike].concat(matched)
  }
  levelList.value = matched
}

const pathCompile = (path: string) => {
  // To solve this problem https://github.com/PanJiaChen/vue-element-admin/issues/561
  const { params } = route
  const toPath = (pathToRegexp as any).compile(path)
  return toPath(params)
}

const handleLink = (item: RouteLike) => {
  const { redirect, path } = item
  if (redirect) {
    router.push(redirect)
    return
  }
  router.push(pathCompile(path))
}

watch(() => route, getBreadcrumb, { immediate: true })
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.app-breadcrumb.el-breadcrumb {
  display: inline-block;
  font-size: 14px;
  line-height: 50px;
  margin-left: 10px;
  .no-redirect {
    color: #97a8be;
    cursor: text;
  }
}
</style>
