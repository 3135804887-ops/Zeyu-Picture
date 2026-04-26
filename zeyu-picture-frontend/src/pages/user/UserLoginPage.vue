<template>
  <div id="userLoginPage">
    <div class="login-container">
      <div class="promo-section">
        <img src="/show.png" alt="Rain图库宣传图" class="promo-image" />
      </div>
      <div class="form-section">
        <div class="form-wrapper">
          <h2 class="title">Rain图库 - 用户登录</h2>
          <div class="desc">企业级智能协同云图库</div>
          <a-form :model="formState" name="basic" autocomplete="off" @finish="handleSubmit">
            <a-form-item name="userAccount" :rules="[{ required: true, message: '请输入账号' }]">
              <a-input v-model:value="formState.userAccount" placeholder="请输入账号" />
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
            <div class="tips">
              没有账号？
              <RouterLink to="/user/register">去注册</RouterLink>
              <span style="margin: 0 8px">|</span>
              <RouterLink to="/user/forgot-password">忘记密码？</RouterLink>
            </div>
            <a-form-item>
              <a-button type="primary" html-type="submit" style="width: 100%">登录</a-button>
            </a-form-item>
          </a-form>
        </div>
      </div>
    </div>
  </div>
</template>
<script lang="ts" setup>
import { reactive, onMounted, onUnmounted } from 'vue'
import { userLoginUsingPost } from '@/api/userController.ts'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import { message } from 'ant-design-vue'
import router from '@/router' // 用于接受表单输入的值

// 用于接受表单输入的值
const formState = reactive<API.UserLoginRequest>({
  userAccount: '',
  userPassword: '',
})

const loginUserStore = useLoginUserStore()

/**
 * 提交表单
 * @param values
 */
const handleSubmit = async (values: any) => {
  const res = await userLoginUsingPost(values)
  // 登录成功，把登录态保存到全局状态中
  if (res.data.code === 0 && res.data.data) {
    await loginUserStore.fetchLoginUser()
    message.success('登录成功')
    router.push({
      path: '/',
      replace: true,
    })
  } else {
    message.error('登录失败，' + res.data.message)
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
#userLoginPage {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  background: #f5f7fa;
}

.login-container {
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

#userLoginPage :deep(.ant-form-item) {
  margin-bottom: 20px;
}

#userLoginPage :deep(.ant-input),
#userLoginPage :deep(.ant-input-password) {
  height: 48px;
  border-radius: 8px;
  border: 1px solid #d9d9d9;
  font-size: 15px;
  transition: all 0.3s;
}

#userLoginPage :deep(.ant-input:hover),
#userLoginPage :deep(.ant-input-password:hover) {
  border-color: #40a9ff;
}

#userLoginPage :deep(.ant-input:focus),
#userLoginPage :deep(.ant-input-password:focus),
#userLoginPage :deep(.ant-input-affix-wrapper-focused) {
  border-color: #1890ff;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.1);
}

#userLoginPage :deep(.ant-btn-primary) {
  height: 48px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 8px;
  margin-top: 8px;
  background: #1890ff;
  border-color: #1890ff;
}

#userLoginPage :deep(.ant-btn-primary:hover) {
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
  #userLoginPage {
    padding: 0;
    background: white;
  }

  .login-container {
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
