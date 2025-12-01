<template>
  <div class="login-page">
    <div class="login-card">
      <div class="brand">
        <span class="dot" />
        Parking System
      </div>
      <div class="subtitle">轻盈的小清新风格 · 管理停车更简单</div>
      <el-form :model="form" label-position="top" @submit.prevent>
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="输入用户名" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="输入密码（演示可随意）" />
        </el-form-item>
        <el-button type="primary" class="login-btn" @click="doLogin" round>登录</el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const auth = useAuthStore()

const form = reactive({
  username: 'admin',
  password: ''
})

const doLogin = () => {
  if (!form.username) return
  auth.login(form.username)
  router.push('/')
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #f0f8ff 0%, #e6fffa 50%, #fdf6ff 100%);
  padding: 24px;
}
.login-card {
  width: 380px;
  background: #ffffffcc;
  backdrop-filter: blur(10px);
  border-radius: 16px;
  padding: 24px 24px 28px;
  box-shadow: 0 12px 40px rgba(15, 23, 42, 0.08);
}
.brand {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 700;
  font-size: 20px;
  color: #0f172a;
}
.dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: linear-gradient(135deg, #34d399, #22c55e);
}
.subtitle {
  margin: 8px 0 16px;
  color: #475569;
  font-size: 14px;
}
.login-btn {
  width: 100%;
  margin-top: 8px;
  background: linear-gradient(135deg, #34d399, #22c55e);
  border: none;
  box-shadow: 0 10px 30px rgba(34, 197, 94, 0.28);
}
</style>
