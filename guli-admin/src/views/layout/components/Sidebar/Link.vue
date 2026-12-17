<template>
  <!-- eslint-disable vue/require-component-is -->
  <component :is="linkProps(to)">
    <slot />
  </component>
</template>

<script setup lang="ts">
import { isExternal } from '@/utils'
import { computed } from 'vue'

const props = defineProps<{
  to: string
}>()

const isExternalLink = (routePath?: string) => isExternal(routePath)

const linkProps = computed(() => {
  const url = props.to
  if (isExternalLink(url)) {
    return {
      is: 'a',
      href: url,
      target: '_blank',
      rel: 'noopener'
    }
  }
  return {
    is: 'router-link',
    to: url
  }
})
</script>
