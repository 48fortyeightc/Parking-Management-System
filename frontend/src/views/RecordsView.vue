<template>
  <div class="page">
    <h2 class="page-title">停车记录</h2>
    <el-card shadow="hover" class="mb-16">
      <template #header>入场登记</template>
      <el-form :model="entryForm" label-width="90px" inline @submit.prevent>
        <el-form-item label="车牌号">
          <el-input v-model="entryForm.plateNumber" placeholder="必填" />
        </el-form-item>
        <el-form-item label="车场">
          <el-select v-model="entryForm.lotId" placeholder="选择车场" style="width: 180px" @change="loadAreas">
            <el-option v-for="lot in lots" :key="lot.id" :label="lot.name" :value="lot.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="区域">
          <el-select v-model="entryForm.areaId" placeholder="选择区域" style="width: 160px" @change="loadSpaces">
            <el-option v-for="area in areas" :key="area.id" :label="area.name" :value="area.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="车位">
          <el-select v-model="entryForm.spaceId" placeholder="可选" style="width: 160px">
            <el-option v-for="space in spaces" :key="space.id" :label="space.spaceCode" :value="space.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="createEntry">确认入场</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="hover">
      <template #header>
        <div class="table-header">
          <span>停车记录</span>
          <div>
            <el-select v-model="filterStatus" placeholder="状态" style="width: 140px" @change="loadRecords">
              <el-option label="全部" value="" />
              <el-option label="进行中" value="IN_PROGRESS" />
              <el-option label="已完成" value="COMPLETED" />
            </el-select>
            <el-button class="ml-8" @click="loadRecords">刷新</el-button>
          </div>
        </div>
      </template>
      <el-table :data="records" size="small">
        <el-table-column prop="plateNumber" label="车牌" width="120" />
        <el-table-column prop="entryTime" label="入场时间" min-width="160" />
        <el-table-column prop="exitTime" label="出场时间" min-width="160" />
        <el-table-column prop="durationMinutes" label="时长(分)" width="110" />
        <el-table-column prop="amountDue" label="应收" width="100" />
        <el-table-column prop="status" label="状态" width="120" />
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button v-if="row.status === 'IN_PROGRESS'" size="small" type="primary" @click="finishRecord(row.id)">
              出场计费
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { parkingApi, recordApi } from '../api/services'

const lots = ref([])
const areas = ref([])
const spaces = ref([])
const records = ref([])
const filterStatus = ref('')

const entryForm = reactive({
  plateNumber: '',
  lotId: null,
  areaId: null,
  spaceId: null
})

const loadLots = async () => {
  lots.value = await parkingApi.listLots()
  if (lots.value.length) {
    entryForm.lotId = lots.value[0].id
  }
}

const loadAreas = async () => {
  if (!entryForm.lotId) {
    areas.value = []
    return
  }
  areas.value = await parkingApi.listAreas(entryForm.lotId)
  if (areas.value.length) {
    entryForm.areaId = areas.value[0].id
  }
  await loadSpaces()
}

const loadSpaces = async () => {
  if (!entryForm.areaId) {
    spaces.value = []
    return
  }
  spaces.value = await parkingApi.listSpaces(entryForm.areaId)
}

const loadRecords = async () => {
  records.value = await recordApi.listRecords(filterStatus.value || undefined)
}

const createEntry = async () => {
  if (!entryForm.plateNumber) {
    ElMessage.warning('请填写车牌号')
    return
  }
  await recordApi.entry({ ...entryForm })
  ElMessage.success('入场已登记')
  Object.assign(entryForm, { ...entryForm, plateNumber: '' })
  await loadRecords()
}

const finishRecord = async (id) => {
  await recordApi.exit(id, {})
  ElMessage.success('出场计费完成')
  await loadRecords()
}

onMounted(async () => {
  await loadLots()
  await loadAreas()
  await loadSpaces()
  await loadRecords()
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
.table-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.mb-16 {
  margin-bottom: 16px;
}
.ml-8 {
  margin-left: 8px;
}
</style>
