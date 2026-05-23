<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getOrders, updateOrderStatus } from '../../api/order'

const loading = ref(true)
const orders = ref([])

const statusMap = {
  pending: { label: '待处理', type: 'warning' },
  processing: { label: '处理中', type: '' },
  completed: { label: '已完成', type: 'success' },
  refund: { label: '退款', type: 'danger' },
}

const statusOptions = [
  { label: '待处理', value: 'pending' },
  { label: '处理中', value: 'processing' },
  { label: '已完成', value: 'completed' },
  { label: '退款', value: 'refund' },
]

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getOrders()
    orders.value = res.data || []
  } catch (e) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

const handleStatusChange = async (row, newStatus) => {
  try {
    await updateOrderStatus(row.id, newStatus)
    row.status = newStatus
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
        <span style="font-weight: 600; font-size: 16px">订单管理</span>
        <el-tag type="info">共 {{ orders.length }} 条订单</el-tag>
      </div>
    </template>
    <el-table :data="orders" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="orderNo" label="订单号" min-width="180" show-overflow-tooltip />
      <el-table-column label="状态" width="140">
        <template #default="{ row }">
          <el-select
            :model-value="row.status"
            size="small"
            style="width: 110px"
            @change="(val) => handleStatusChange(row, val)"
          >
            <el-option
              v-for="opt in statusOptions"
              :key="opt.value"
              :label="opt.label"
              :value="opt.value"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="状态标签" width="100">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type || 'info'" size="small">
            {{ statusMap[row.status]?.label || row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="总金额" width="120">
        <template #default="{ row }">
          <span style="font-weight: 600">¥{{ row.totalAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180" />
    </el-table>
  </el-card>
</template>
