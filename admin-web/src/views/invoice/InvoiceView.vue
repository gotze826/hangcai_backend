<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getInvoices, updateInvoiceStatus } from '../../api/invoice'

const loading = ref(true)
const invoices = ref([])

const statusMap = {
  pending: { label: '待审核', type: 'warning' },
  reviewing: { label: '审核中', type: '' },
  issued: { label: '已开票', type: 'success' },
  rejected: { label: '已驳回', type: 'danger' },
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getInvoices()
    invoices.value = res.data || []
  } catch (e) {
    ElMessage.error('获取发票列表失败')
  } finally {
    loading.value = false
  }
}

const handleUpdateStatus = async (row, status) => {
  try {
    await updateInvoiceStatus(row.id, status)
    row.status = status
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
        <span style="font-weight: 600; font-size: 16px">发票管理</span>
        <el-tag type="info">共 {{ invoices.length }} 条记录</el-tag>
      </div>
    </template>
    <el-table :data="invoices" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="发票抬头" min-width="180" show-overflow-tooltip />
      <el-table-column prop="type" label="发票类型" width="120" />
      <el-table-column prop="taxNo" label="税号" width="180" show-overflow-tooltip />
      <el-table-column prop="orderId" label="关联订单" width="100" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type || 'info'" size="small">
            {{ statusMap[row.status]?.label || row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="申请时间" width="180" />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <template v-if="row.status === 'reviewing'">
            <el-button
              type="success"
              link
              size="small"
              @click="handleUpdateStatus(row, 'issued')"
            >开票</el-button>
            <el-button
              type="danger"
              link
              size="small"
              @click="handleUpdateStatus(row, 'rejected')"
            >驳回</el-button>
          </template>
          <span v-else style="color: #c0c4cc; font-size: 12px">—</span>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
