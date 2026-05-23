<script setup>
import { ref, onMounted } from 'vue'
import { getBanners } from '../../api/home'

const loading = ref(true)
const banners = ref([])

onMounted(async () => {
  try {
    const res = await getBanners()
    banners.value = res.data || []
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
        <span style="font-weight: 600; font-size: 16px">轮播图管理</span>
        <el-tag type="info">共 {{ banners.length }} 条</el-tag>
      </div>
    </template>
    <el-table :data="banners" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" min-width="160" show-overflow-tooltip />
      <el-table-column label="图片" width="120">
        <template #default="{ row }">
          <el-image
            :src="row.imageUrl"
            style="width: 80px; height: 45px; border-radius: 4px"
            fit="cover"
            :preview-src-list="[row.imageUrl]"
            preview-teleported
          />
        </template>
      </el-table-column>
      <el-table-column prop="linkType" label="链接类型" width="100" />
      <el-table-column prop="linkUrl" label="链接地址" min-width="200" show-overflow-tooltip />
      <el-table-column prop="sortNo" label="排序" width="80" />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.enabled ? 'success' : 'info'" size="small">
            {{ row.enabled ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
