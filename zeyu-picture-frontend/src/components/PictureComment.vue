<template>
  <div class="picture-comment">
    <a-card title="评论区" :bordered="false" class="comment-card">
      <!-- 发表评论 -->
      <div class="comment-input-wrapper">
        <a-textarea
          v-model:value="commentContent"
          placeholder="发表你的看法..."
          :rows="3"
          :maxlength="500"
          show-count
        />
        <a-button
          type="primary"
          :loading="submitting"
          @click="handleSubmitComment"
          style="margin-top: 12px"
        >
          发表评论
        </a-button>
      </div>

      <a-divider />

      <!-- 评论列表 -->
      <div v-if="loading" style="text-align: center; padding: 40px">
        <a-spin />
      </div>
      <div v-else-if="commentList.length === 0" style="text-align: center; padding: 40px; color: #999">
        暂无评论，快来抢沙发吧~
      </div>
      <div v-else class="comment-list">
        <div v-for="comment in commentList" :key="comment.id" class="comment-item">
          <!-- 一级评论 -->
          <div class="comment-main">
            <a-avatar :src="comment.userAvatar" :size="40" />
            <div class="comment-content">
              <div class="comment-header">
                <span class="user-name">{{ comment.userName }}</span>
                <span class="comment-time">{{ formatTime(comment.createTime) }}</span>
              </div>
              <div class="comment-text">{{ comment.content }}</div>
              <div class="comment-actions">
                <a-button type="link" size="small" @click="handleReply(comment)">
                  回复
                </a-button>
                <a-button
                  v-if="canDelete(comment)"
                  type="link"
                  size="small"
                  danger
                  @click="handleDelete(comment.id)"
                >
                  删除
                </a-button>
              </div>

              <!-- 回复输入框 -->
              <div v-if="replyingTo?.id === comment.id" class="reply-input-wrapper">
                <a-textarea
                  v-model:value="replyContent"
                  :placeholder="`回复 ${comment.userName}...`"
                  :rows="2"
                  :maxlength="500"
                  show-count
                />
                <div style="margin-top: 8px">
                  <a-button
                    type="primary"
                    size="small"
                    :loading="submitting"
                    @click="handleSubmitReply"
                  >
                    发表
                  </a-button>
                  <a-button size="small" style="margin-left: 8px" @click="cancelReply">
                    取消
                  </a-button>
                </div>
              </div>

              <!-- 二级评论（回复） -->
              <div v-if="comment.replies && comment.replies.length > 0" class="reply-list">
                <div v-for="reply in comment.replies" :key="reply.id" class="reply-item">
                  <a-avatar :src="reply.userAvatar" :size="32" />
                  <div class="reply-content">
                    <div class="reply-header">
                      <span class="user-name">{{ reply.userName }}</span>
                      <span v-if="reply.replyToUserName" class="reply-to">
                        回复 {{ reply.replyToUserName }}
                      </span>
                      <span class="comment-time">{{ formatTime(reply.createTime) }}</span>
                    </div>
                    <div class="comment-text">{{ reply.content }}</div>
                    <div class="comment-actions">
                      <a-button type="link" size="small" @click="handleReply(reply, comment)">
                        回复
                      </a-button>
                      <a-button
                        v-if="canDelete(reply)"
                        type="link"
                        size="small"
                        danger
                        @click="handleDelete(reply.id)"
                      >
                        删除
                      </a-button>
                    </div>

                    <!-- 回复的回复输入框 -->
                    <div v-if="replyingTo?.id === reply.id" class="reply-input-wrapper">
                      <a-textarea
                        v-model:value="replyContent"
                        :placeholder="`回复 ${reply.userName}...`"
                        :rows="2"
                        :maxlength="500"
                        show-count
                      />
                      <div style="margin-top: 8px">
                        <a-button
                          type="primary"
                          size="small"
                          :loading="submitting"
                          @click="handleSubmitReply"
                        >
                          发表
                        </a-button>
                        <a-button size="small" style="margin-left: 8px" @click="cancelReply">
                          取消
                        </a-button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 分页 -->
      <div v-if="total > pageSize" style="margin-top: 24px; text-align: center">
        <a-pagination
          v-model:current="current"
          v-model:page-size="pageSize"
          :total="total"
          :show-size-changer="false"
          @change="loadComments"
        />
      </div>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { message } from 'ant-design-vue'
import {
  addCommentUsingPost,
  deleteCommentUsingPost,
  listCommentVoByPageUsingPost,
} from '@/api/pictureCommentController'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import dayjs from 'dayjs'
import relativeTime from 'dayjs/plugin/relativeTime'
import 'dayjs/locale/zh-cn'

dayjs.extend(relativeTime)
dayjs.locale('zh-cn')

interface Props {
  pictureId: number | string
}

const props = defineProps<Props>()
const loginUserStore = useLoginUserStore()

// 评论列表
const commentList = ref<API.CommentVO[]>([])
const loading = ref(false)
const current = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 发表评论
const commentContent = ref('')
const submitting = ref(false)

// 回复相关
const replyingTo = ref<API.CommentVO | null>(null)
const replyContent = ref('')
const rootComment = ref<API.CommentVO | null>(null)

// 转换评论数据，映射用户信息字段
const transformComment = (comment: API.CommentVO) => {
  return {
    ...comment,
    userAvatar: comment.user?.userAvatar,
    userName: comment.user?.userName,
    replyToUserName: comment.replyToUser?.userName,
    replies: comment.replyList?.map(transformComment) || []
  }
}

// 加载评论列表
const loadComments = async () => {
  loading.value = true
  try {
    const res = await listCommentVoByPageUsingPost({
      pictureId: props.pictureId as any,
      current: current.value,
      pageSize: pageSize.value,
      sortField: 'createTime',
      sortOrder: 'descend',
    })
    if (res.data.code === 0 && res.data.data) {
      const records = res.data.data.records || []
      commentList.value = records.map(transformComment)
      total.value = res.data.data.total || 0
    } else {
      message.error('加载评论失败：' + res.data.message)
    }
  } catch (e: any) {
    message.error('加载评论失败：' + e.message)
  } finally {
    loading.value = false
  }
}

// 发表评论
const handleSubmitComment = async () => {
  if (!commentContent.value.trim()) {
    message.warning('请输入评论内容')
    return
  }
  submitting.value = true
  try {
    const res = await addCommentUsingPost({
      pictureId: props.pictureId as any,
      content: commentContent.value.trim(),
    })
    if (res.data.code === 0) {
      message.success('评论成功')
      commentContent.value = ''
      current.value = 1
      await loadComments()
    } else {
      message.error('评论失败：' + res.data.message)
    }
  } catch (e: any) {
    message.error('评论失败：' + e.message)
  } finally {
    submitting.value = false
  }
}

// 点击回复按钮
const handleReply = (comment: API.CommentVO, root?: API.CommentVO) => {
  replyingTo.value = comment
  rootComment.value = root || comment
  replyContent.value = ''
}

// 取消回复
const cancelReply = () => {
  replyingTo.value = null
  rootComment.value = null
  replyContent.value = ''
}

// 发表回复
const handleSubmitReply = async () => {
  if (!replyContent.value.trim()) {
    message.warning('请输入回复内容')
    return
  }
  if (!replyingTo.value || !rootComment.value) {
    return
  }
  submitting.value = true
  try {
    const res = await addCommentUsingPost({
      pictureId: props.pictureId as any,
      content: replyContent.value.trim(),
      parentId: rootComment.value.id,
      replyToUserId: replyingTo.value.userId,
    })
    if (res.data.code === 0) {
      message.success('回复成功')
      cancelReply()
      await loadComments()
    } else {
      message.error('回复失败：' + res.data.message)
    }
  } catch (e: any) {
    message.error('回复失败：' + e.message)
  } finally {
    submitting.value = false
  }
}

// 删除评论
const handleDelete = async (commentId: any) => {
  try {
    const res = await deleteCommentUsingPost({ id: commentId })
    if (res.data.code === 0) {
      message.success('删除成功')
      await loadComments()
    } else {
      message.error('删除失败：' + res.data.message)
    }
  } catch (e: any) {
    message.error('删除失败：' + e.message)
  }
}

// 判断是否可以删除（本人或管理员）
const canDelete = (comment: API.CommentVO) => {
  const loginUser = loginUserStore.loginUser
  if (!loginUser || !loginUser.id) {
    return false
  }
  return comment.userId === loginUser.id || loginUser.userRole === 'admin'
}

// 格式化时间
const formatTime = (time?: string) => {
  if (!time) return ''
  return dayjs(time).fromNow()
}

onMounted(() => {
  loadComments()
})
</script>

<style scoped>
.picture-comment {
  margin-top: 24px;
}

.comment-card {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 2px 0 rgba(0, 0, 0, 0.03), 0 1px 6px -1px rgba(0, 0, 0, 0.02), 0 2px 4px 0 rgba(0, 0, 0, 0.02);
}

.comment-card :deep(.ant-card-head) {
  background: #fff;
  border-bottom: 1px solid #f0f0f0;
}

.comment-card :deep(.ant-card-head-title) {
  color: #262626;
  font-weight: 600;
  font-size: 16px;
}

.comment-input-wrapper {
  margin-bottom: 16px;
}

.comment-list {
  margin-top: 24px;
}

.comment-item {
  margin-bottom: 24px;
  padding-bottom: 24px;
  border-bottom: 1px solid #f0f0f0;
}

.comment-item:last-child {
  border-bottom: none;
}

.comment-main {
  display: flex;
  gap: 12px;
}

.comment-content {
  flex: 1;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.user-name {
  font-weight: 600;
  color: #262626;
}

.comment-time {
  font-size: 12px;
  color: #8c8c8c;
}

.comment-text {
  color: #262626;
  line-height: 1.6;
  margin-bottom: 8px;
  word-break: break-word;
}

.comment-actions {
  display: flex;
  gap: 8px;
}

.reply-input-wrapper {
  margin-top: 12px;
  padding: 12px;
  background: #fafafa;
  border-radius: 8px;
  border: 1px solid #f0f0f0;
}

.reply-list {
  margin-top: 16px;
  padding-left: 12px;
  border-left: 2px solid #e8e8e8;
}

.reply-item {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}

.reply-item:last-child {
  margin-bottom: 0;
}

.reply-content {
  flex: 1;
}

.reply-header {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 6px;
}

.reply-to {
  font-size: 12px;
  color: #595959;
}

.reply-to::before {
  content: '→';
  margin-right: 4px;
}
</style>
