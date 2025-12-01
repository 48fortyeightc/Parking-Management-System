<template>
  <div class="page">
    <h2 class="page-title">计费与支付</h2>
    <el-row :gutter="16">
      <el-col :span="14">
        <el-card shadow="hover" class="mb-16">
          <template #header>
            <div class="table-header">
              <span>账单 / 订单</span>
              <el-button @click="loadOrders">刷新</el-button>
            </div>
          </template>
          <el-table :data="orders" size="small">
            <el-table-column prop="orderNo" label="订单号" min-width="140" />
            <el-table-column prop="parkingRecordId" label="记录ID" width="100" />
            <el-table-column prop="amountDue" label="应收" width="100" />
            <el-table-column prop="amountPaid" label="已收" width="100" />
            <el-table-column prop="status" label="状态" width="100" />
            <el-table-column label="操作" width="140">
              <template #default="{ row }">
                <el-button size="small" type="primary" plain @click="selectOrder(row)">去支付</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="10">
        <el-card shadow="hover" class="mb-16">
          <template #header>录入支付</template>
          <el-form :model="payForm" label-width="90px" @submit.prevent>
            <el-form-item label="订单">
              <el-select v-model="payForm.orderId" placeholder="选择订单">
                <el-option v-for="order in orders" :key="order.id" :label="order.orderNo || ('订单' + order.id)" :value="order.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="金额">
              <el-input-number v-model="payForm.amount" :min="0" :step="1" />
            </el-form-item>
            <el-form-item label="方式">
              <el-select v-model="payForm.payType">
                <el-option label="现金" value="CASH" />
                <el-option label="微信" value="WECHAT" />
                <el-option label="支付宝" value="ALIPAY" />
                <el-option label="银行卡" value="CARD" />
              </el-select>
            </el-form-item>
            <el-form-item label="操作人">
              <el-input v-model="payForm.operatorName" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="createPayment">确认支付</el-button>
            </el-form-item>
          </el-form>
        </el-card>

        <el-card shadow="hover">
          <template #header>
            <div class="table-header">
              <span>支付记录</span>
              <el-button @click="loadPayments">刷新</el-button>
            </div>
          </template>
          <el-table :data="payments" size="small" height="240">
            <el-table-column prop="orderId" label="订单ID" width="100" />
            <el-table-column prop="amount" label="金额" width="90" />
            <el-table-column prop="payType" label="方式" width="100" />
            <el-table-column prop="payTime" label="时间" min-width="140" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { billingApi } from '../api/services'

const orders = ref([])
const payments = ref([])

const payForm = reactive({
  orderId: null,
  amount: 0,
  payType: 'CASH',
  operatorName: 'admin'
})

const loadOrders = async () => {
  orders.value = await billingApi.listOrders()
  if (orders.value.length && !payForm.orderId) {
    payForm.orderId = orders.value[0].id
    payForm.amount = orders.value[0].amountDue
  }
}

const loadPayments = async () => {
  payments.value = await billingApi.listPayments()
}

const selectOrder = (row) => {
  payForm.orderId = row.id
  payForm.amount = row.amountDue
}

const createPayment = async () => {
  if (!payForm.orderId) {
    ElMessage.warning('请选择订单')
    return
  }
  await billingApi.pay({ ...payForm })
  ElMessage.success('支付已记录')
  await loadOrders()
  await loadPayments()
}

onMounted(async () => {
  await loadOrders()
  await loadPayments()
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
</style>
