<script setup>
import { ref, onMounted } from 'vue'
import { getCategories } from '../../api/news'

const loading = ref(true)
const categories = ref([])

onMounted(async () => {
  try {
    const res = await getCategories()
    categories.value = res.data || []
  } catch (e) {
    // handled
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <el-card shadow="never">
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center">
        <span style="font-weight: 600; font-size: 16px">资讯分类</span>
        <el-tag type="info">共 {{ categories.length }} 个分类</el-tag>
      </div>
    </template>
    <el-table :data="categories" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="分类名称" min-width="160" />
      <el-table-column prop="type" label="分类类型" width="120" />
      <el-table-column prop="sortNo" label="排序" width="80" />
      <el-table-column label="图标" width="100">
        <template #default="{ row }">
          <el-image
            v-if="row.iconUrl"
            :src="row.iconUrl"
            style="width: 32px; height: 32px"
            fit="contain"
          />
          <span v-else style="color: #c0c4cc">-</span>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
