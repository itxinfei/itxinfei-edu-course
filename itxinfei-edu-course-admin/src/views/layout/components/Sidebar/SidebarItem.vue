<template>
  <div v-if="!item.hidden && item.children" class="menu-wrapper">

    <template v-if="hasOneShowingChild(item.children, item) && (!onlyOneChild.children || onlyOneChild.noShowingChildren) && !item.alwaysShow">
      <app-link :to="resolvePath(onlyOneChild.path)">
        <el-menu-item :index="resolvePath(onlyOneChild.path)" :class="{ 'submenu-title-noDropdown': !isNest }">
          <item v-if="onlyOneChild.meta" :icon="onlyOneChild.meta.icon || item.meta?.icon" :title="onlyOneChild.meta.title" />
        </el-menu-item>
      </app-link>
    </template>

    <el-submenu v-else :index="resolvePath(item.path)">
      <template #title>
        <item v-if="item.meta" :icon="item.meta.icon" :title="item.meta.title" />
      </template>

      <template v-for="child in item.children" v-show="!child.hidden" :key="child.path">
        <sidebar-item
          v-if="child.children && child.children.length > 0"
          :is-nest="true"
          :item="child"
          :base-path="resolvePath(child.path)"
          class="nest-menu" />
        <app-link v-else :to="resolvePath(child.path)" :key="child.name">
          <el-menu-item :index="resolvePath(child.path)">
            <item v-if="child.meta" :icon="child.meta.icon" :title="child.meta.title" />
          </el-menu-item>
        </app-link>
      </template>
    </el-submenu>

  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { RouteRecordRaw } from 'vue-router'
import { isExternal } from '@/utils'
import Item from './Item.vue'
import AppLink from './Link.vue'

// vue-router 5 的 RouteRecordRaw 是联合类型，用类型别名做交叉而不是 interface extends
type RouteLike = RouteRecordRaw & {
  alwaysShow?: boolean
  noShowingChildren?: boolean
  /** 侧边栏隐藏该路由（若依模板约定写在记录顶层） */
  hidden?: boolean
}

const props = withDefaults(defineProps<{
  item: RouteLike
  isNest?: boolean
  basePath?: string
}>(), {
  isNest: false,
  basePath: ''
})

// 初始为空对象占位，模板 v-if 守卫与原 JS 行为一致（未命中子路由前不渲染）
const onlyOneChild = ref<RouteLike>({} as RouteLike)

// 浏览器内替代 node 的 path.resolve：POSIX 风格拼接
const resolvePath = (routePath: string) => {
  if (isExternal(routePath)) {
    return routePath
  }
  const base = props.basePath || ''
  if (!routePath) {
    return base
  }
  if (routePath.startsWith('/')) {
    return routePath
  }
  const joined = `${base.endsWith('/') ? base.slice(0, -1) : base}/${routePath}`
  return joined.replace(/\/{2,}/g, '/')
}

const hasOneShowingChild = (children: RouteLike[], parent: RouteLike) => {
  const showingChildren = children.filter(item => {
    if (item.hidden) {
      return false
    } else {
      // Temp set(will be used if only has one showing child)
      onlyOneChild.value = item
      return true
    }
  })

  // When there is only one child router, the child router is displayed by default
  if (showingChildren.length === 1) {
    return true
  }

  // Show parent if there are no child router to display
  if (showingChildren.length === 0) {
    onlyOneChild.value = { ...parent, path: '', noShowingChildren: true } as RouteLike
    return true
  }

  return false
}
</script>
