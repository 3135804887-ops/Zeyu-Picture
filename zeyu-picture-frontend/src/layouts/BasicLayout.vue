<template>
  <div id="basicLayout">
    <a-layout style="min-height: 100vh">
      <a-layout-header class="header">
        <GlobalHeader />
      </a-layout-header>
      <a-layout>
        <GlobalSider class="sider" />
        <a-layout-content class="content">
          <router-view />
        </a-layout-content>
      </a-layout>
      <a-layout-footer class="footer">
        <div class="footer-content">
          <span>Rain图库</span>
          <span class="separator">|</span>
          <span>让图片管理更简单</span>
        </div>
      </a-layout-footer>
    </a-layout>
  </div>
</template>

<script setup lang="ts">
import GlobalHeader from '@/components/GlobalHeader.vue'
import GlobalSider from "@/components/GlobalSider.vue";
</script>

<style scoped>
#basicLayout .header {
  padding-inline: 20px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(var(--blur-lg));
  -webkit-backdrop-filter: blur(var(--blur-lg));
  color: unset;
  margin-bottom: 0;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
  position: sticky;
  top: 0;
  z-index: 100;
  border-bottom: 1px solid var(--border-light);
}

#basicLayout .sider {
  background: var(--bg-elevated);
  border-right: 1px solid var(--border-light);
  padding-top: 24px;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.02);
  animation: slideInRight 0.4s ease-out;
}

#basicLayout :deep(.ant-menu-root) {
  border-bottom: none !important;
  border-inline-end: none !important;
}

#basicLayout .content {
  padding: 32px;
  background: #fafafa;
  min-height: calc(100vh - 64px - 60px);
  animation: fadeIn 0.5s ease-out;
}

#basicLayout .footer {
  background: #001529;
  padding: 20px;
  text-align: center;
  color: rgba(255, 255, 255, 0.85);
  font-size: 14px;
  font-weight: 500;
  box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.08);
}

#basicLayout .footer .footer-content {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
}

#basicLayout .footer .separator {
  color: rgba(255, 255, 255, 0.45);
}

#basicLayout .footer a {
  color: var(--text-inverse);
  text-decoration: none;
  transition: all var(--transition-base);
  padding: 4px 8px;
  border-radius: var(--radius-sm);
}

#basicLayout .footer a:hover {
  background: rgba(255, 255, 255, 0.15);
  transform: translateY(-1px);
}
</style>
