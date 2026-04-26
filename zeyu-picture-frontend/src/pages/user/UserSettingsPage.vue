<template>
  <div id="userSettingsPage">
    <a-card title="个人设置">
      <a-form :model="formData" layout="vertical">
        <!-- 头像上传 -->
        <a-form-item label="头像">
          <div class="avatar-upload-container">
            <a-avatar :size="100" :src="formData.userAvatar || '../assets/logo.png'" />
            <a-upload
              :before-upload="beforeUpload"
              :custom-request="handleUpload"
              :show-upload-list="false"
              accept="image/*"
            >
              <a-button type="primary" :loading="uploading" style="margin-top: 16px">
                <UploadOutlined />
                上传头像
              </a-button>
            </a-upload>
          </div>
        </a-form-item>

        <!-- 用户名 -->
        <a-form-item label="用户名">
          <a-input v-model:value="formData.userName" placeholder="请输入用户名" />
        </a-form-item>

        <!-- 个人简介 -->
        <a-form-item label="个人简介">
          <a-textarea
            v-model:value="formData.userProfile"
            placeholder="请输入个人简介"
            :rows="4"
          />
        </a-form-item>

        <!-- 保存按钮 -->
        <a-form-item>
          <a-space>
            <a-button type="primary" @click="handleSave" :loading="saving">保存</a-button>
            <a-button @click="handleCancel">取消</a-button>
          </a-space>
        </a-form-item>
      </a-form>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { message } from 'ant-design-vue'
import { UploadOutlined } from '@ant-design/icons-vue'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import { uploadAvatarUsingPost, updateMyInfoUsingPost } from '@/api/userController.ts'
import { useRouter } from 'vue-router'

const loginUserStore = useLoginUserStore()
const router = useRouter()

const formData = reactive({
  userName: '',
  userAvatar: '',
  userProfile: '',
})

const uploading = ref(false)
const saving = ref(false)

// 初始化表单数据
onMounted(() => {
  const loginUser = loginUserStore.loginUser
  if (!loginUser?.id) {
    router.push('/user/login')
    return
  }
  formData.userName = loginUser.userName || ''
  formData.userAvatar = loginUser.userAvatar || ''
  formData.userProfile = loginUser.userProfile || ''
})

// 上传前校验
const beforeUpload = (file: File) => {
  const isImage = file.type.startsWith('image/')
  if (!isImage) {
    message.error('只能上传图片文件！')
    return false
  }
  const isLt5M = file.size / 1024 / 1024 < 5
  if (!isLt5M) {
    message.error('图片大小不能超过 5MB！')
    return false
  }
  return true
}

// 处理头像上传
const handleUpload = async (options: any) => {
  const { file } = options
  uploading.value = true
  try {
    const res = await uploadAvatarUsingPost({}, file)
    if (res.data.code === 0 && res.data.data) {
      formData.userAvatar = res.data.data
      message.success('头像上传成功')
      // 更新登录用户信息
      await loginUserStore.fetchLoginUser()
    } else {
      message.error('头像上传失败，' + res.data.message)
    }
  } catch (e: any) {
    message.error('头像上传失败：' + e.message)
  } finally {
    uploading.value = false
  }
}

// 保存设置
const handleSave = async () => {
  saving.value = true
  try {
    const res = await updateMyInfoUsingPost({
      userName: formData.userName,
      userProfile: formData.userProfile,
    })
    if (res.data.code === 0) {
      message.success('保存成功')
      await loginUserStore.fetchLoginUser()
    } else {
      message.error('保存失败，' + res.data.message)
    }
  } catch (e: any) {
    message.error('保存失败：' + e.message)
  } finally {
    saving.value = false
  }
}

// 取消
const handleCancel = () => {
  router.back()
}
</script>

<style scoped>
#userSettingsPage {
  max-width: 800px;
  margin: 24px auto;
  padding: 0 16px;
}

.avatar-upload-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

#userSettingsPage :deep(.ant-card) {
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
}
</style>
