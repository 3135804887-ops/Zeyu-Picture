<template>
  <div>
    <a-modal
      v-model:visible="visible"
      :title="title"
      :footer="false"
      @cancel="closeModal"
      :width="480"
      centered
    >
      <div class="share-modal-content">
        <div class="share-section">
          <h4 class="section-title">复制分享链接</h4>
          <div class="link-container">
            <a-typography-link copyable :copyable="{ text: link }">
              {{ link }}
            </a-typography-link>
          </div>
        </div>

        <div class="share-section">
          <h4 class="section-title">手机扫码查看</h4>
          <div class="qrcode-container">
            <a-qrcode :value="link" :size="200" />
          </div>
        </div>
      </div>
    </a-modal>
  </div>
</template>
<script lang="ts" setup>
import { ref } from 'vue'

interface Props {
  title: string;
  link: string;
}

const props = withDefaults(defineProps<Props>(), {
  title: "分享图片",
  link: 'https://www.codefather.cn'
})

// 是否可见
const visible = ref(false)

// 打开弹窗
const openModal = () => {
  visible.value = true
}

// 关闭弹窗
const closeModal = () => {
  visible.value = false;
}

// 暴露函数给父组件
defineExpose({
  openModal,
})
</script>

<style scoped>
.share-modal-content {
  padding: 8px 0;
}

.share-section {
  margin-bottom: 24px;
}

.share-section:last-child {
  margin-bottom: 0;
}

.section-title {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-secondary);
  margin-bottom: 12px;
  display: flex;
  align-items: center;
}

.section-title::before {
  content: '';
  width: 3px;
  height: 14px;
  background: var(--primary-color);
  border-radius: var(--radius-full);
  margin-right: 8px;
}

.link-container {
  background: var(--bg-secondary);
  padding: 16px;
  border-radius: var(--radius-md);
  border: 2px solid var(--border-light);
  transition: all var(--transition-base);
}

.link-container:hover {
  border-color: var(--primary-light);
  box-shadow: var(--shadow-md);
}

.link-container :deep(.ant-typography) {
  word-break: break-all;
  color: var(--text-secondary);
  font-size: 13px;
}

.qrcode-container {
  display: flex;
  justify-content: center;
  padding: 24px;
  background: var(--bg-secondary);
  border-radius: var(--radius-lg);
  border: 2px solid var(--border-light);
}

.qrcode-container :deep(canvas) {
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-lg);
}

/* Modal 样式覆盖 */
:deep(.ant-modal-content) {
  border-radius: var(--radius-xl);
  overflow: hidden;
  box-shadow: var(--shadow-2xl);
}

:deep(.ant-modal-header) {
  background: var(--primary-color);
  border-bottom: none;
  padding: 20px 24px;
}

:deep(.ant-modal-title) {
  color: var(--text-inverse);
  font-size: 18px;
  font-weight: 600;
}

:deep(.ant-modal-close) {
  color: var(--text-inverse);
  top: 16px;
  right: 16px;
}

:deep(.ant-modal-close:hover) {
  background: rgba(255, 255, 255, 0.2);
  border-radius: var(--radius-md);
}

:deep(.ant-modal-body) {
  padding: 24px;
}
</style>
