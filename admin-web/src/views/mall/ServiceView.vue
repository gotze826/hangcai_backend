<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getServiceList,
  createService,
  updateService,
  deleteService,
  getCategories,
} from '../../api/mall'

const loading = ref(true)
const services = ref([])
const categories = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增服务')
const formRef = ref(null)
const submitting = ref(false)

const defaultForm = {
  name: '',
  categoryId: '',
  desc: '',
  imageUrl: '',
  price: 0,
  priceType: 'fixed',
  badge: '',
  contentHtml: '',
  status: 'enabled',
}
const form = reactive({ ...defaultForm })
let editingId = null

const statusMap = {
  enabled: { label: '上架', type: 'success' },
  disabled: { label: '下架', type: 'info' },
}

const priceTypeMap = {
  fixed: '固定价',
  negotiable: '面议',
  range: '区间价',
}

const rules = {
  name: [{ required: true, message: '请输入服务名称', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择分类', trigger: 'change' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }],
}

const fetchData = async () => {
  loading.value = true
  try {
    const [servicesRes, catsRes] = await Promise.all([getServiceList(), getCategories()])
    services.value = servicesRes.data || []
    categories.value = catsRes.data || []
  } catch (e) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const getCategoryName = (id) => {
  const cat = categories.value.find((c) => c.id === id)
  return cat ? cat.name : '-'
}

const openAdd = () => {
  editingId = null
  dialogTitle.value = '新增服务'
  Object.assign(form, defaultForm)
  dialogVisible.value = true
}

const openEdit = (row) => {
  editingId = row.id
  dialogTitle.value = '编辑服务'
  Object.assign(form, {
    name: row.name,
    categoryId: row.categoryId,
    desc: row.desc || '',
    imageUrl: row.imageUrl || '',
    price: row.price ?? 0,
    priceType: row.priceType || 'fixed',
    badge: row.badge || '',
    contentHtml: row.contentHtml || '',
    status: row.status || 'enabled',
  })
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate()
  submitting.value = true
  try {
    if (editingId) {
      await updateService(editingId, { ...form })
      ElMessage.success('更新成功')
    } else {
      await createService({ ...form })
      ElMessage.success('创建成功')
    }
    dialogVisible.value = false
    fetchData()
  } catch (e) {
    ElMessage.error(editingId ? '更新失败' : '创建失败')
  } finally {
    submitting.value = false
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm(`确认删除服务「${row.name}」？`, '删除确认', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    try {
      await deleteService(row.id)
      ElMessage.success('删除成功')
      fetchData()
    } catch (e) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

onMounted(fetchData)
</script>

<template>
  <el-card shadow="never">
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center">
        <span style="font-weight: 600; font-size: 16px">服务管理</span>
        <el-button type="primary" @click="openAdd">新增服务</el-button>
      </div>
    </template>
    <el-table :data="services" v-loading="loading" stripe border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="服务名称" min-width="160" show-overflow-tooltip />
      <el-table-column label="分类" width="120">
        <template #default="{ row }">{{ getCategoryName(row.categoryId) }}</template>
      </el-table-column>
      <el-table-column label="价格" width="100">
        <template #default="{ row }">
          ¥{{ row.price }}
        </template>
      </el-table-column>
      <el-table-column label="价格类型" width="100">
        <template #default="{ row }">
          {{ priceTypeMap[row.priceType] || row.priceType }}
        </template>
      </el-table-column>
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type || 'info'" size="small">
            {{ statusMap[row.status]?.label || row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="sales" label="销量" width="80" />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link size="small" @click="openEdit(row)">编辑</el-button>
          <el-button type="danger" link size="small" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="680px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="服务名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入服务名称" />
        </el-form-item>
        <el-form-item label="分类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
            <el-option
              v-for="cat in categories"
              :key="cat.id"
              :label="cat.name"
              :value="cat.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.desc" type="textarea" :rows="2" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="封面图">
          <el-input v-model="form.imageUrl" placeholder="请输入图片URL" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="价格类型">
          <el-select v-model="form.priceType" style="width: 100%">
            <el-option label="固定价" value="fixed" />
            <el-option label="面议" value="negotiable" />
            <el-option label="区间价" value="range" />
          </el-select>
        </el-form-item>
        <el-form-item label="角标">
          <el-input v-model="form.badge" placeholder="如：热门、推荐" />
        </el-form-item>
        <el-form-item label="详情内容">
          <el-input
            v-model="form.contentHtml"
            type="textarea"
            :rows="6"
            placeholder="请输入HTML内容"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="上架" value="enabled" />
            <el-option label="下架" value="disabled" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit">确认</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>
