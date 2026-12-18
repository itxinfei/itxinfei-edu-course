<template>
  <span>
    <svg-icon v-if="icon" :icon-class="icon" />
    <span v-if="title" class="menu-title">{{ title }}</span>
  </span>
</template>

<script setup lang="ts">
defineProps<{
  icon?: string
  title?: string
}>()
</script>
