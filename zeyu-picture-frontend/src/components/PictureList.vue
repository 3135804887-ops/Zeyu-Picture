<template>
  <div class="picture-list">
    <!-- 图片列表 -->
    <a-list
      :grid="{ gutter: 16, xs: 1, sm: 2, md: 3, lg: 4, xl: 5, xxl: 6 }"
      :data-source="dataList"
      :loading="loading"
    >
      <template #renderItem="{ item: picture }">
        <a-list-item style="padding: 0">
          <!-- 单张图片 -->
          <a-card hoverable @click="doClickPicture(picture)">
            <template #cover>
              <img
                :alt="picture.name"
                :src="picture.thumbnailUrl ?? picture.url"
                style="height: 180px; object-fit: cover"
              />
            </template>
            <a-card-meta :title="picture.name">
              <template #description>
                <a-flex>
                  <a-tag color="green">
                    {{ picture.category ?? '默认' }}
                  </a-tag>
                  <a-tag v-for="tag in picture.tags" :key="tag">
                    {{ tag }}
                  </a-tag>
                </a-flex>
              </template>
            </a-card-meta>
            <template v-if="showOp" #actions>
              <ShareAltOutlined @click="(e) => doShare(picture, e)" />
              <SearchOutlined @click="(e) => doSearch(picture, e)" />
              <EditOutlined v-if="canEdit" @click="(e) => doEdit(picture, e)" />
              <DeleteOutlined v-if="canDelete" @click="(e) => doDelete(picture, e)" />
            </template>
          </a-card>
        </a-list-item>
      </template>
    </a-list>
    <ShareModal ref="shareModalRef" :link="shareLink" />
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import {
  DeleteOutlined,
  EditOutlined,
  SearchOutlined,
  ShareAltOutlined,
} from '@ant-design/icons-vue'
import { deletePictureUsingPost } from '@/api/pictureController.ts'
import { message } from 'ant-design-vue'
import ShareModal from '@/components/ShareModal.vue'
import { ref } from 'vue'

interface Props {
  dataList?: API.PictureVO[]
  loading?: boolean
  showOp?: boolean
  canEdit?: boolean
  canDelete?: boolean
  onReload?: () => void
}

const props = withDefaults(defineProps<Props>(), {
  dataList: () => [],
  loading: false,
  showOp: false,
  canEdit: false,
  canDelete: false,
})

const router = useRouter()
// 跳转至图片详情页
const doClickPicture = (picture: API.PictureVO) => {
  router.push({
    path: `/picture/${picture.id}`,
  })
}

// 搜索
const doSearch = (picture, e) => {
  // 阻止冒泡
  e.stopPropagation()
  // 打开新的页面
  window.open(`/search_picture?pictureId=${picture.id}`)
}

// 编辑
const doEdit = (picture, e) => {
  // 阻止冒泡
  e.stopPropagation()
  // 跳转时一定要携带 spaceId
  router.push({
    path: '/add_picture',
    query: {
      id: picture.id,
      spaceId: picture.spaceId,
    },
  })
}

// 删除数据
const doDelete = async (picture, e) => {
  // 阻止冒泡
  e.stopPropagation()
  const id = picture.id
  if (!id) {
    return
  }
  const res = await deletePictureUsingPost({ id })
  if (res.data.code === 0) {
    message.success('删除成功')
    props.onReload?.()
  } else {
    message.error('删除失败')
  }
}

// ----- 分享操作 ----
const shareModalRef = ref()
// 分享链接
const shareLink = ref<string>()
// 分享
const doShare = (picture, e) => {
  // 阻止冒泡
  e.stopPropagation()
  shareLink.value = `${window.location.protocol}//${window.location.host}/picture/${picture.id}`
  if (shareModalRef.value) {
    shareModalRef.value.openModal()
  }
}
</script>

<style scoped>
.picture-list {
  animation: fadeIn 0.6s ease-out;
}

/* 列表项动画 */
.picture-list :deep(.ant-list-item) {
  animation: fadeInUp 0.5s ease-out backwards;
  transition: all var(--transition-base);
}

.picture-list :deep(.ant-list-item:nth-child(1)) { animation-delay: 0.05s; }
.picture-list :deep(.ant-list-item:nth-child(2)) { animation-delay: 0.1s; }
.picture-list :deep(.ant-list-item:nth-child(3)) { animation-delay: 0.15s; }
.picture-list :deep(.ant-list-item:nth-child(4)) { animation-delay: 0.2s; }
.picture-list :deep(.ant-list-item:nth-child(5)) { animation-delay: 0.25s; }
.picture-list :deep(.ant-list-item:nth-child(6)) { animation-delay: 0.3s; }

/* 卡片美化 */
.picture-list :deep(.ant-card) {
  border-radius: var(--radius-lg);
  overflow: hidden;
  border: 2px solid var(--border-light);
  box-shadow: var(--shadow-md);
  transition: all var(--transition-base);
  cursor: pointer;
  background: var(--bg-elevated);
}

.picture-list :deep(.ant-card:hover) {
  transform: translateY(-8px) scale(1.02);
  box-shadow: var(--shadow-2xl);
  border-color: var(--primary-light);
}

/* 图片封面美化 */
.picture-list :deep(.ant-card-cover) {
  position: relative;
  overflow: hidden;
  background: var(--bg-tertiary);
}

.picture-list :deep(.ant-card-cover::after) {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.05);
  opacity: 0;
  transition: opacity var(--transition-base);
}

.picture-list :deep(.ant-card:hover .ant-card-cover::after) {
  opacity: 1;
}

.picture-list :deep(.ant-card-cover img) {
  transition: all var(--transition-slow);
  object-fit: cover;
  height: 200px;
  width: 100%;
}

.picture-list :deep(.ant-card:hover .ant-card-cover img) {
  transform: scale(1.1);
}

/* 卡片内容美化 */
.picture-list :deep(.ant-card-body) {
  padding: 16px;
  background: var(--bg-elevated);
}

.picture-list :deep(.ant-card-meta-title) {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  transition: color var(--transition-base);
}

.picture-list :deep(.ant-card:hover .ant-card-meta-title) {
  color: var(--primary-color);
}

.picture-list :deep(.ant-card-meta-description) {
  margin-top: 8px;
}

/* 标签美化 */
.picture-list :deep(.ant-tag) {
  border-radius: var(--radius-full);
  border: none;
  padding: 4px 12px;
  font-size: 12px;
  font-weight: 500;
  margin: 2px 4px 2px 0;
  transition: all var(--transition-fast);
  box-shadow: var(--shadow-sm);
}

.picture-list :deep(.ant-tag:hover) {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

/* 操作按钮美化 */
.picture-list :deep(.ant-card-actions) {
  background: var(--bg-secondary);
  border-top: 1px solid var(--border-light);
}

.picture-list :deep(.ant-card-actions > li) {
  margin: 8px 0;
  transition: all var(--transition-base);
}

.picture-list :deep(.ant-card-actions > li > span) {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 32px;
  height: 32px;
  border-radius: var(--radius-md);
  color: var(--text-secondary);
  font-size: 16px;
  transition: all var(--transition-base);
}

.picture-list :deep(.ant-card-actions > li > span:hover) {
  background: var(--primary-color);
  color: var(--text-inverse);
  transform: translateY(-2px) scale(1.1);
  box-shadow: var(--shadow-colored);
}

.picture-list :deep(.ant-card-actions > li:not(:last-child)) {
  border-right: 1px solid var(--border-light);
}

/* 加载状态美化 */
.picture-list :deep(.ant-spin) {
  margin: 48px auto;
}

.picture-list :deep(.ant-spin-dot-item) {
  background: var(--primary-color);
}

/* 空状态美化 */
.picture-list :deep(.ant-empty) {
  padding: 64px 24px;
}

.picture-list :deep(.ant-empty-description) {
  color: var(--text-tertiary);
  font-size: 14px;
}
</style>
