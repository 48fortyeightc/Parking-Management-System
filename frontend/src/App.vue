<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from './stores/auth'

const route = useRoute()
const router = useRouter()
const activeMenu = computed(() => route.path)
const apiBase = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api'

const goto = (path) => router.push(path)
const auth = useAuthStore()
const onLogout = () => {
  auth.logout()
  router.push('/login')
}
</script>

<template>
  <div class="app-shell">
    <header class="topbar" v-if="auth.isAuthenticated">
      <div class="logo" @click="goto('/')">
        <span class="logo-dot" />
        Parking System
      </div>
      <div class="top-meta">
        <span class="api">API: {{ apiBase }}</span>
        <div class="user">
          <el-avatar size="small">{{ auth.user?.username?.[0]?.toUpperCase() || 'U' }}</el-avatar>
          <span class="username">{{ auth.user?.username || 'Guest' }}</span>
          <el-button link type="primary" @click="onLogout">退出</el-button>
        </div>
      </div>
    </header>
    <div class="body">
      <aside class="sidebar" v-if="auth.isAuthenticated">
        <el-menu :default-active="activeMenu" router class="menu">
          <el-menu-item index="/">概览</el-menu-item>
          <el-menu-item index="/parking">车场与车位</el-menu-item>
          <el-menu-item index="/vehicles">车主与车辆</el-menu-item>
          <el-menu-item index="/records">停车记录</el-menu-item>
          <el-menu-item index="/billing">计费与支付</el-menu-item>
        </el-menu>
      </aside>
      <main class="content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<style scoped>
.app-shell {
  min-height: 100vh;
  background: linear-gradient(180deg, #f7fbff 0%, #f7fff9 100%);
  display: flex;
  flex-direction: column;
}
.topbar {
  height: 64px;
  padding: 0 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  backdrop-filter: blur(12px);
  background: #ffffffcc;
  border-bottom: 1px solid #e2e8f0;
  position: sticky;
  top: 0;
  z-index: 10;
}
.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  font-weight: 800;
  font-size: 18px;
  color: #0f172a;
  cursor: pointer;
}
.logo-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: linear-gradient(135deg, #34d399, #22c55e);
  box-shadow: 0 0 0 4px rgba(34, 197, 94, 0.1);
}
.top-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  color: #475569;
}
.api {
  padding: 6px 12px;
  border-radius: 999px;
  background: #ecfeff;
  color: #0ea5e9;
  font-size: 13px;
}
.user {
  display: flex;
  align-items: center;
  gap: 8px;
}
.username {
  font-weight: 600;
  color: #0f172a;
}
.body {
  display: flex;
  flex: 1;
  padding: 16px 20px 20px;
  gap: 16px;
}
.sidebar {
  width: 220px;
  background: #ffffffcc;
  backdrop-filter: blur(12px);
  border-radius: 16px;
  padding: 12px 0;
  box-shadow: 0 12px 30px rgba(15, 23, 42, 0.06);
  border: 1px solid #e2e8f0;
}
.menu {
  border: none;
}
.content {
  flex: 1;
  min-height: calc(100vh - 120px);
  background: #ffffffcc;
  backdrop-filter: blur(12px);
  border-radius: 16px;
  padding: 16px;
  box-shadow: 0 12px 30px rgba(15, 23, 42, 0.06);
  border: 1px solid #e2e8f0;
}
</style>
