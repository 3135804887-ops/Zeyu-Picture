<template>
  <div class="forgot-password-page">
    <a-card class="forgot-password-card" title="找回密码">
      <a-form
        :model="form"
        :rules="rules"
        @finish="handleSubmit"
        layout="vertical"
      >
        <a-form-item label="邮箱" name="email">
          <a-input
            v-model:value="form.email"
            placeholder="请输入注册时使用的邮箱"
            size="large"
          />
        </a-form-item>

        <a-form-item label="验证码" name="code">
          <a-space style="width: 100%">
            <a-input
              v-model:value="form.code"
              placeholder="请输入验证码"
              size="large"
              style="flex: 1"
            />
            <a-button
              :disabled="countdown > 0"
              :loading="sendingCode"
              size="large"
              @click="handleSendCode"
            >
              {{ countdown > 0 ? `${countdown}秒后重试` : '发送验证码' }}
            </a-button>
          </a-space>
        </a-form-item>

        <a-form-item label="新密码" name="newPassword">
          <a-input-password
            v-model:value="form.newPassword"
            placeholder="请输入新密码（至少8位）"
            size="large"
          />
        </a-form-item>

        <a-form-item label="确认密码" name="checkPassword">
          <a-input-password
            v-model:value="form.checkPassword"
            placeholder="请再次输入新密码"
            size="large"
          />
        </a-form-item>

        <a-form-item>
          <a-button
            type="primary"
            html-type="submit"
            size="large"
            :loading="submitting"
            block
          >
            重置密码
          </a-button>
        </a-form-item>

        <a-form-item>
          <a-space style="width: 100%; justify-content: center">
            <router-link to="/user/login">返回登录</router-link>
          </a-space>
        </a-form-item>
      </a-form>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import { message } from 'ant-design-vue';
import { useRouter } from 'vue-router';
import { sendVerificationCodeUsingPost, resetPasswordUsingPost } from '@/api/userController';

const router = useRouter();

const form = reactive({
  email: '',
  code: '',
  newPassword: '',
  checkPassword: '',
});

const rules = {
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入有效的邮箱地址', trigger: 'blur' },
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 8, message: '密码至少8位', trigger: 'blur' },
  ],
  checkPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    {
      validator: (_rule: any, value: string) => {
        if (value !== form.newPassword) {
          return Promise.reject('两次输入的密码不一致');
        }
        return Promise.resolve();
      },
      trigger: 'blur',
    },
  ],
};

const countdown = ref(0);
const sendingCode = ref(false);
const submitting = ref(false);

const handleSendCode = async () => {
  if (!form.email) {
    message.error('请先输入邮箱');
    return;
  }

  sendingCode.value = true;
  try {
    const res = await sendVerificationCodeUsingPost({
      email: form.email,
      scene: 'reset'
    });
    if (res.data.code === 0) {
      message.success('验证码已发送，请查收邮件');
      countdown.value = 60;
      const timer = setInterval(() => {
        countdown.value--;
        if (countdown.value <= 0) {
          clearInterval(timer);
        }
      }, 1000);
    } else {
      message.error(res.data.message || '发送失败');
    }
  } catch (error) {
    message.error('发送验证码失败');
  } finally {
    sendingCode.value = false;
  }
};

const handleSubmit = async () => {
  submitting.value = true;
  try {
    const res = await resetPasswordUsingPost({
      email: form.email,
      code: form.code,
      newPassword: form.newPassword,
      checkPassword: form.checkPassword,
    });
    if (res.data.code === 0) {
      message.success('密码重置成功，请使用新密码登录');
      setTimeout(() => {
        router.push('/user/login');
      }, 1500);
    } else {
      message.error(res.data.message || '重置失败');
    }
  } catch (error) {
    message.error('重置密码失败');
  } finally {
    submitting.value = false;
  }
};
</script>

<style scoped>
.forgot-password-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: #f5f7fa;
  padding: 20px;
}

.forgot-password-card {
  width: 100%;
  max-width: 450px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  border-radius: 12px;
}

.forgot-password-card :deep(.ant-card-head-title) {
  text-align: center;
  font-size: 24px;
  font-weight: 600;
  color: #1890ff;
}
</style>
