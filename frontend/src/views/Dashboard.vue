<template>
  <div class="page">
    <h2 class="page-title">停车管理系统 · 快速上手</h2>
    <el-row :gutter="16" class="mb-16">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>后端状态</template>
          <p>API 基地址：<code>{{ apiBase }}</code></p>
          <p>本地 MySQL：用户 <code>root</code> / 密码 <code>123123</code> / 库名 <code>parking_mgmt</code></p>
          <p>Swagger 文档：启动后访问 <code>http://localhost:8080/swagger-ui.html</code></p>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>前端入口</template>
          <p>本地启动：<code>npm run dev -- --host</code>（在 <code>frontend</code> 目录）</p>
          <p>页面导航：左侧菜单覆盖车场、车辆、停车记录、计费支付。</p>
          <p>数据：和后端共享 API，无额外 Mock。</p>
        </el-card>
      </el-col>
    </el-row>
    <el-card shadow="never">
      <template #header>推荐操作顺序</template>
      <ol class="steps">
        <li>新增车场、区域与车位。</li>
        <li>录入车主与车辆信息（可选）。</li>
        <li>配置一条收费规则（启用状态）。</li>
        <li>登记车辆入场，完成出场计费。</li>
        <li>在计费支付中查看订单、录入支付。</li>
      </ol>
    </el-card>
  </div>
</template>

<script setup>
const apiBase = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api'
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
.steps {
  margin: 0;
  padding-left: 20px;
  line-height: 1.8;
}
.mb-16 {
  margin-bottom: 16px;
}
</style>
