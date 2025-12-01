<template>
  <div class="page">
    <h2 class="page-title">车主与车辆</h2>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>车主信息</template>
          <el-form :model="ownerForm" label-width="90px" @submit.prevent>
            <el-form-item label="姓名">
              <el-input v-model="ownerForm.name" />
            </el-form-item>
            <el-form-item label="电话">
              <el-input v-model="ownerForm.phone" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="createOwner">保存车主</el-button>
              <el-button @click="loadOwners">刷新</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="owners" size="small" height="260">
            <el-table-column prop="name" label="姓名" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column prop="remark" label="备注" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>车辆信息</template>
          <el-form :model="vehicleForm" label-width="90px" @submit.prevent>
            <el-form-item label="车主">
              <el-select v-model="vehicleForm.ownerId" placeholder="选择车主">
                <el-option v-for="owner in owners" :key="owner.id" :label="owner.name" :value="owner.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="车牌号">
              <el-input v-model="vehicleForm.plateNumber" placeholder="例如 粤A12345" />
            </el-form-item>
            <el-form-item label="类型">
              <el-input v-model="vehicleForm.vehicleType" placeholder="小型车/新能源等" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="createVehicle">保存车辆</el-button>
              <el-button @click="loadVehicles">刷新</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="vehicles" size="small" height="260">
            <el-table-column prop="plateNumber" label="车牌号" />
            <el-table-column prop="vehicleType" label="类型" width="120" />
            <el-table-column prop="ownerId" label="车主ID" width="120" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { vehicleApi } from '../api/services'

const owners = ref([])
const vehicles = ref([])

const ownerForm = reactive({
  name: '',
  phone: ''
})

const vehicleForm = reactive({
  ownerId: null,
  plateNumber: '',
  vehicleType: ''
})

const loadOwners = async () => {
  owners.value = await vehicleApi.listOwners()
}

const loadVehicles = async () => {
  vehicles.value = await vehicleApi.listVehicles()
}

const createOwner = async () => {
  await vehicleApi.createOwner({ ...ownerForm })
  ElMessage.success('车主已保存')
  Object.assign(ownerForm, { name: '', phone: '' })
  await loadOwners()
}

const createVehicle = async () => {
  if (!vehicleForm.ownerId) {
    ElMessage.warning('请选择车主')
    return
  }
  await vehicleApi.createVehicle({ ...vehicleForm })
  ElMessage.success('车辆已保存')
  Object.assign(vehicleForm, { ownerId: vehicleForm.ownerId, plateNumber: '', vehicleType: '' })
  await loadVehicles()
}

onMounted(async () => {
  await loadOwners()
  await loadVehicles()
})
</script>

<style scoped>
.page {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.page-title {
  margin: 0;
  font-weight: 700;
}
</style>
