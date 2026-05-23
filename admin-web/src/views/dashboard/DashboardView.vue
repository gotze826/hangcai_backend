<script setup>
import { ref, onMounted } from 'vue'
import { getDashboard } from '../../api/dashboard'

const loading = ref(true)
const stats = ref({
  users: 0,
  services: 0,
  orders: 0,
  invoices: 0,
  consultBookings: 0
})

const cards = [
  { key: 'users', label: '注册用户', icon: 'User', color: '#409EFF' },
  { key: 'services', label: '服务项目', icon: 'ShoppingCart', color: '#67C23A' },
  { key: 'orders', label: '总订单数', icon: 'List', color: '#E6A23C' },
  { key: 'invoices', label: '发票申请', icon: 'Tickets', color: '#F56C6C' },
  { key: 'consultBookings', label: '咨询预约', icon: 'ChatDotRound', color: '#909399' }
]

onMounted(async () => {
  try {
    const res = await getDashboard()
    stats.value = res.data
  } catch (e) {
    // handled by interceptor
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <div v-loading="loading">
    <el-row :gutter="20">
      <el-col
        v-for="card in cards"
        :key="card.key"
        :xs="24"
        :sm="12"
        :md="8"
        :lg="4"
      >
        <el-card
          class="stat-card"
          :style="{ borderTop: `3px solid ${card.color}` }"
          shadow="hover"
        >
          <div class="stat-content">
            <div class="stat-info">
              <div class="stat-number">{{ stats[card.key] ?? 0 }}</div>
              <div class="stat-label">{{ card.label }}</div>
            </div>
            <el-icon :size="40" :color="card.color">
              <component :is="card.icon" />
            </el-icon>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 24px">
      <el-col :span="24">
        <el-card shadow="never">
          <template #header>
            <span style="font-weight: 600">系统信息</span>
          </template>
          <el-descriptions :column="2" border>
            <el-descriptions-item label="系统名称">航材热工平台管理后台</el-descriptions-item>
            <el-descriptions-item label="技术栈">Vue 3 + Element Plus</el-descriptions-item>
            <el-descriptions-item label="后端框架">Spring Boot</el-descriptions-item>
            <el-descriptions-item label="版本">v1.0.0</el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.stat-card {
  margin-bottom: 20px;
}

.stat-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.stat-number {
  font-size: 28px;
  font-weight: 700;
  color: #303133;
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 4px;
}
</style>
