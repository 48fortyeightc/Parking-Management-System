<template>
  <div class="page">
    <h2 class="page-title">车场与车位</h2>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-card shadow="hover" class="mb-16">
          <template #header>车场</template>
          <el-form :model="lotForm" label-width="90px" @submit.prevent>
            <el-form-item label="名称">
              <el-input v-model="lotForm.name" placeholder="如 A 园区" />
            </el-form-item>
            <el-form-item label="编码">
              <el-input v-model="lotForm.code" placeholder="唯一编码" />
            </el-form-item>
            <el-form-item label="总车位">
              <el-input-number v-model="lotForm.totalSpaces" :min="0" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="createLot">保存车场</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="lots" size="small" height="240">
            <el-table-column prop="name" label="名称" />
            <el-table-column prop="code" label="编码" />
            <el-table-column prop="address" label="地址" />
            <el-table-column prop="totalSpaces" label="总车位" width="90" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="mb-16">
          <template #header>区域 / 楼层</template>
          <el-form :model="areaForm" label-width="90px" @submit.prevent>
            <el-form-item label="车场">
              <el-select v-model="areaForm.lotId" placeholder="选择车场" @change="loadAreas">
                <el-option v-for="lot in lots" :key="lot.id" :label="lot.name" :value="lot.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="名称">
              <el-input v-model="areaForm.name" placeholder="如 B1 层" />
            </el-form-item>
            <el-form-item label="楼层">
              <el-input v-model="areaForm.floor" placeholder="B1 / L1" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="createArea">保存区域</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="areas" size="small" height="240">
            <el-table-column prop="name" label="名称" />
            <el-table-column prop="floor" label="楼层" width="90" />
            <el-table-column prop="status" label="状态" width="90" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="hover">
      <template #header>车位</template>
      <el-form :model="spaceForm" label-width="90px" inline @submit.prevent>
        <el-form-item label="区域">
          <el-select v-model="spaceForm.areaId" placeholder="选择区域" style="width: 200px" @change="loadSpaces">
            <el-option v-for="area in areas" :key="area.id" :label="area.name" :value="area.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="车位编号">
          <el-input v-model="spaceForm.spaceCode" placeholder="如 B1-001" />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="spaceForm.type" style="width: 150px">
            <el-option label="标准" value="STANDARD" />
            <el-option label="VIP" value="VIP" />
            <el-option label="充电" value="EV" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="createSpace">新增车位</el-button>
          <el-button @click="loadSpaces">刷新</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="spaces" size="small" style="margin-top: 8px">
        <el-table-column prop="spaceCode" label="车位编号" />
        <el-table-column prop="type" label="类型" width="100" />
        <el-table-column prop="status" label="状态" width="120" />
        <el-table-column prop="remark" label="备注" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { parkingApi } from '../api/services'
import { useAppStore } from '../stores/app'

const lots = ref([])
const areas = ref([])
const spaces = ref([])
const appStore = useAppStore()

const lotForm = reactive({
  name: '',
  code: '',
  address: '',
  totalSpaces: 0,
  status: 'ENABLED'
})

const areaForm = reactive({
  lotId: null,
  name: '',
  floor: '',
  status: 'ENABLED'
})

const spaceForm = reactive({
  areaId: null,
  spaceCode: '',
  type: 'STANDARD',
  status: 'AVAILABLE'
})

const loadLots = async () => {
  lots.value = await parkingApi.listLots()
  if (!appStore.currentLotId && lots.value.length) {
    appStore.setCurrentLot(lots.value[0].id)
  }
}

const loadAreas = async () => {
  const lotId = areaForm.lotId || appStore.currentLotId
  if (!lotId) {
    areas.value = []
    return
  }
  areas.value = await parkingApi.listAreas(lotId)
  if (areas.value.length && !spaceForm.areaId) {
    spaceForm.areaId = areas.value[0].id
  }
}

const loadSpaces = async () => {
  if (!spaceForm.areaId) {
    spaces.value = []
    return
  }
  spaces.value = await parkingApi.listSpaces(spaceForm.areaId)
}

const createLot = async () => {
  await parkingApi.createLot({ ...lotForm })
  ElMessage.success('车场已保存')
  Object.assign(lotForm, { name: '', code: '', address: '', totalSpaces: 0 })
  await loadLots()
}

const createArea = async () => {
  if (!areaForm.lotId) {
    ElMessage.warning('请选择车场')
    return
  }
  await parkingApi.createArea({ ...areaForm })
  ElMessage.success('区域已保存')
  Object.assign(areaForm, { lotId: areaForm.lotId, name: '', floor: '', status: 'ENABLED' })
  await loadAreas()
}

const createSpace = async () => {
  if (!spaceForm.areaId) {
    ElMessage.warning('请选择区域')
    return
  }
  await parkingApi.createSpace({ ...spaceForm })
  ElMessage.success('车位已保存')
  Object.assign(spaceForm, { ...spaceForm, spaceCode: '' })
  await loadSpaces()
}

onMounted(async () => {
  await loadLots()
  areaForm.lotId = appStore.currentLotId
  await loadAreas()
  await loadSpaces()
})

watch(
  () => appStore.currentLotId,
  async (val) => {
    if (val) {
      areaForm.lotId = val
      await loadAreas()
      await loadSpaces()
    }
  }
)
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
.mb-16 {
  margin-bottom: 16px;
}
</style>
