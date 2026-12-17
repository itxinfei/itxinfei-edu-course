<template>
  <div class="app-container">
    <el-table
      v-loading="listLoading"
      :data="list"
      element-loading-text="Loading"
      border
      fit
      highlight-current-row>
      <el-table-column align="center" label="ID" width="95">
        <template #default="scope">
          {{ scope.$index }}
        </template>
      </el-table-column>
      <el-table-column label="Title">
        <template #default="scope">
          {{ scope.row.title }}
        </template>
      </el-table-column>
      <el-table-column label="Author" width="110" align="center">
        <template #default="scope">
          <span>{{ scope.row.author }}</span>
        </template>
      </el-table-column>
      <el-table-column label="Pageviews" width="110" align="center">
        <template #default="scope">
          {{ scope.row.pageviews }}
        </template>
      </el-table-column>
      <el-table-column class-name="status-col" label="Status" width="110" align="center">
        <template #default="scope">
          <el-tag :type="statusFilter(scope.row.status)">{{ scope.row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column align="center" prop="created_at" label="Display_time" width="200">
        <template #default="scope">
          <el-icon><Clock /></el-icon>
          <span>{{ scope.row.display_time }}</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { Clock } from '@element-plus/icons-vue'
import { getList } from '@/api/table'

interface Row {
  title: string
  author: string
  pageviews: number
  status: string
  display_time: number | string
}

// Vue 3 移除过滤器，改为普通函数
const statusFilter = (status: string) => {
  const statusMap: Record<string, string> = {
    published: 'success',
    draft: 'gray',
    deleted: 'danger'
  }
  return statusMap[status]
}

const list = ref<Row[]>([])
const listLoading = ref(true)

const fetchData = () => {
  listLoading.value = true
  getList({}).then((response: any) => {
    list.value = response.data.items
    listLoading.value = false
  })
}

fetchData()
</script>
