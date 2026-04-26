<template>
  <div id="userRegisterPage">
    <div class="register-container">
      <div class="promo-section">
        <img src="/show.png" alt="Rain图库宣传图" class="promo-image" />
      </div>
      <div class="form-section">
        <div class="form-wrapper">
          <h2 class="title">Rain图库 - 用户注册</h2>
          <div class="desc">企业级智能协同云图库</div>
          <a-form :model="formState" name="basic" autocomplete="off" @finish="handleSubmit">
            <a-form-item name="userAccount" :rules="[{ required: true, message: '请输入账号' }]">
              <a-input v-model:value="formState.userAccount" placeholder="请输入账号" />
            </a-form-item>
            <a-form-item name="email" :rules="[{ required: true, message: '请输入邮箱' }, { type: 'email', message: '邮箱格式不正确' }]">
              <a-input v-model:value="formState.email" placeholder="请输入邮箱" />
            </a-form-item>
            <a-form-item name="code" :rules="[{ required: true, message: '请输入验证码' }]">
              <div style="display: flex; gap: 8px;">
                <a-input v-model:value="formState.code" placeholder="请输入验证码" style="flex: 1;" />
                <a-button
                  type="default"
                  :disabled="countdown > 0"
                  @click="handleSendCode"
                  style="width: 120px;"
                >
                  {{ countdown > 0 ? `${countdown}秒后重试` : '发送验证码' }}
                </a-button>
              </div>
            </a-form-item>
            <a-form-item
              name="userPassword"
              :rules="[
                { required: true, message: '请输入密码' },
                { min: 8, message: '密码长度不能小于 8 位' },
              ]"
            >
              <a-input-password v-model:value="formState.userPassword" placeholder="请输入密码" />
            </a-form-item>
            <a-form-item
              name="checkPassword"
              :rules="[
                { required: true, message: '请输入确认密码' },
                { min: 8, message: '确认密码长度不能小于 8 位' },
              ]"
            >
              <a-input-password v-model:value="formState.checkPassword" placeholder="请输入确认密码" />
            </a-form-item>
            <div class="tips">
              已有账号？
              <RouterLink to="/user/login">去登录</RouterLink>
            </div>
            <a-form-item>
              <a-button type="primary" html-type="submit" style="width: 100%">注册</a-button>
            </a-form-item>
          </a-form>
        </div>
      </div>
    </div>
  </div>
</template>
<script lang="ts" setup>
import { reactive, onMounted, onUnmounted, ref } from 'vue'
import { userRegisterUsingPost } from '@/api/userController.ts'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import { message } from 'ant-design-vue'
import router from '@/router'
import request from '@/request'

// 用于接受表单输入的值
const formState = reactive<API.UserRegisterRequest>({
  userAccount: '',
  userPassword: '',
  checkPassword: '',
  email: '',
  code: '',
})

const loginUserStore = useLoginUserStore()
const countdown = ref(0)
let timer: number | null = null

/**
 * 发送验证码
 */
const handleSendCode = async () => {
  if (!formState.email) {
    message.error('请先输入邮箱')
    return
  }

  // 验证邮箱格式
  const emailRegex = /^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/
  if (!emailRegex.test(formState.email)) {
    message.error('邮箱格式不正确')
    return
  }

  try {
    const res = await request<API.BaseResponseBoolean_>('/api/user/send/code', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      data: {
        email: formState.email,
        scene: 'register',
      },
    })

    if (res.data.code === 0) {
      message.success('验证码已发送，请查收邮件')
      // 开始倒计时
      countdown.value = 60
      timer = window.setInterval(() => {
        countdown.value--
        if (countdown.value <= 0 && timer) {
          clearInterval(timer)
          timer = null
        }
      }, 1000)
    } else {
      message.error('验证码发送失败，' + res.data.message)
    }
  } catch (e: any) {
    message.error('验证码发送失败：' + e.message)
  }
}

/**
 * 提交表单
 * @param values
 */
const handleSubmit = async (values: any) => {
  // 校验两次输入的密码是否一致
  if (values.userPassword !== values.checkPassword) {
    message.error('两次输入的密码不一致')
    return
  }
  const res = await userRegisterUsingPost(values)
  // 注册成功，跳转到登录页面
  if (res.data.code === 0 && res.data.data) {
    message.success('注册成功')
    router.push({
      path: '/user/login',
      replace: true,
    })
  } else {
    message.error('注册失败，' + res.data.message)
  }
}

// Live2D 看板娘加载
let live2dScript: HTMLScriptElement | null = null

onMounted(() => {
  // 动态加载 Live2D 脚本（使用初音未来模型）
  live2dScript = document.createElement('script')
  live2dScript.src = 'https://fastly.jsdelivr.net/gh/stevenjoezhang/live2d-widget@latest/autoload.js'
  document.body.appendChild(live2dScript)
})

onUnmounted(() => {
  // 清理倒计时
  if (timer) {
    clearInterval(timer)
    timer = null
  }

  // 离开页面时移除 Live2D
  if (live2dScript) {
    document.body.removeChild(live2dScript)
  }
  // 移除 Live2D 相关的 DOM 元素
  const live2dWidget = document.getElementById('waifu')
  if (live2dWidget) {
    live2dWidget.remove()
  }
  const live2dTips = document.getElementById('waifu-tips')
  if (live2dTips) {
    live2dTips.remove()
  }
})
</script>

<style scoped>
#userRegisterPage {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  background: #f5f7fa;
}

.register-container {
  display: flex;
  width: 100%;
  max-width: 1200px;
  min-height: 600px;
  background: white;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  animation: scaleIn 0.5s ease-out;
}

.promo-section {
  flex: 0 0 55%;
  background: #e3f2fd;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 60px 40px;
}

.promo-image {
  width: 100%;
  height: auto;
  object-fit: contain;
  max-height: 700px;
}

.form-section {
  flex: 0 0 45%;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 60px 50px;
  background: white;
}

.form-wrapper {
  width: 100%;
  max-width: 400px;
}

.title {
  text-align: center;
  margin-bottom: 8px;
  font-size: 28px;
  font-weight: 700;
  color: #1890ff;
  letter-spacing: -0.5px;
}

.desc {
  text-align: center;
  color: #8c8c8c;
  margin-bottom: 32px;
  font-size: 14px;
  font-weight: 500;
}

#userRegisterPage :deep(.ant-form-item) {
  margin-bottom: 20px;
}

#userRegisterPage :deep(.ant-input),
#userRegisterPage :deep(.ant-input-password) {
  height: 48px;
  border-radius: 8px;
  border: 1px solid #d9d9d9;
  font-size: 15px;
  transition: all 0.3s;
}

#userRegisterPage :deep(.ant-input:hover),
#userRegisterPage :deep(.ant-input-password:hover) {
  border-color: #40a9ff;
}

#userRegisterPage :deep(.ant-input:focus),
#userRegisterPage :deep(.ant-input-password:focus),
#userRegisterPage :deep(.ant-input-affix-wrapper-focused) {
  border-color: #1890ff;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.1);
}

#userRegisterPage :deep(.ant-btn-primary) {
  height: 48px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 8px;
  margin-top: 8px;
  background: #1890ff;
  border-color: #1890ff;
}

#userRegisterPage :deep(.ant-btn-primary:hover) {
  background: #40a9ff;
  border-color: #40a9ff;
}

.tips {
  color: #8c8c8c;
  text-align: right;
  font-size: 14px;
  margin-bottom: 16px;
  transition: color 0.3s;
}

.tips a {
  color: #1890ff;
  font-weight: 600;
  text-decoration: none;
  transition: all 0.3s;
}

.tips a:hover {
  color: #40a9ff;
  text-decoration: underline;
}

@keyframes scaleIn {
  from {
    opacity: 0;
    transform: scale(0.95);
  }
  to {
    opacity: 1;
    transform: scale(1);
  }
}

/* 响应式适配 - 平板 */
@media (max-width: 1024px) {
  .promo-section {
    flex: 0 0 50%;
    padding: 40px 30px;
  }
  .form-section {
    flex: 0 0 50%;
    padding: 40px 30px;
  }
}

/* 响应式适配 - 移动端 */
@media (max-width: 768px) {
  #userRegisterPage {
    padding: 0;
    background: white;
  }

  .register-container {
    flex-direction: column;
    max-width: 100%;
    border-radius: 0;
    box-shadow: none;
    min-height: auto;
  }

  .promo-section {
    flex: 0 0 auto;
    padding: 20px;
    max-height: 300px;
  }

  .promo-image {
    max-height: 280px;
  }

  .form-section {
    flex: 0 0 auto;
    padding: 20px;
  }

  .form-wrapper {
    max-width: 100%;
  }

  .title {
    font-size: 24px;
  }
}
</style>
