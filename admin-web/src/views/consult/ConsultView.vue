<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getConsults, updateConsultStatus } from '../../api/consult'

const loading = ref(true)
const consults = ref([])

const statusMap = {
  booked: { label: '已预约', type: 'warning' },
  processing: { label: '处理中', type: '' },
  completed: { label: '已完成', type: 'success' },
}

const nextStatusMap = {
  booked: { value: 'processing', label: '开始处理' },
  processing: { value: 'completed', label: '标记完成' },
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getConsults()
    consults.value = res.data || []
  } catch (e) {
    ElMessage.error('获取咨询列表失败')
  } finally {
    loading.value = false
  }
}

const handleUpdateStatus = async (row) => {
  const next = nextStatusMap[row.status]
  if (!next) return
  try {
    await updateConsultStatus(row.id, next.value)
    row.status = next.value
    ElMessage.success('状态更新成功')
  } catch (e) {
    ElMessage.error('状态更新失败')
    fetchData()
  }
}

onMounted(fetchData)
</script>

<template>
  <el-card shadow="never">
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center">
        <span style="font-weight: 600; font-size: 16px">咨询预约管理</span>
        <el-tag type="info">共 {{ consults.length }} 条预约</el-tag>
      </div>
    </template>
    <el-table :data="consults" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="姓名" width="100" />
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column prop="company" label="公司" min-width="160" show-overflow-tooltip />
      <el-table-column prop="topic" label="咨询主题" min-width="180" show-overflow-tooltip />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type || 'info'" size="small">
            {{ statusMap[row.status]?.label || row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="预约时间" width="180" />
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="{ row }">
          <el-button
            v-if="nextStatusMap[row.status]"
            type="primary"
            link
            size="small"
            @click="handleUpdateStatus(row)"
          >{{ nextStatusMap[row.status].label }}</el-button>
          <span v-else style="color: #c0c4cc; font-size: 12px">—</span>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
