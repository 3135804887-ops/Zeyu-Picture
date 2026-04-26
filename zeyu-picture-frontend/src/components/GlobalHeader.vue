<template>
  <div id="globalHeader">
    <a-row :wrap="false">
      <a-col flex="200px">
        <router-link to="/">
          <div class="title-bar">
            <img class="logo" src="../assets/logo.png" alt="logo" />
            <div class="title">Rain图库</div>
          </div>
        </router-link>
      </a-col>
      <a-col flex="auto">
        <a-menu
          v-model:selectedKeys="current"
          mode="horizontal"
          :items="items"
          @click="doMenuClick"
        />
      </a-col>
      <!-- 用户信息展示栏 -->
      <a-col flex="120px">
        <div class="user-login-status">
          <div v-if="loginUserStore.loginUser.id">
            <a-dropdown>
              <a-space>
                <a-avatar :src="loginUserStore.loginUser.userAvatar || '../assets/logo.png'" />
                {{ loginUserStore.loginUser.userName ?? '无名' }}
              </a-space>
              <template #overlay>
                <a-menu>
                  <a-menu-item>
                    <router-link to="/user/settings">
                      <SettingOutlined />
                      个人设置
                    </router-link>
                  </a-menu-item>
                  <a-menu-item>
                    <router-link to="/my_space">
                      <UserOutlined />
                      我的空间
                    </router-link>
                  </a-menu-item>
                  <a-menu-item @click="doLogout">
                    <LogoutOutlined />
                    退出登录
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
          <div v-else>
            <a-button type="primary" href="/user/login">登录</a-button>
          </div>
        </div>
      </a-col>
    </a-row>
  </div>
</template>
<script lang="ts" setup>
import { computed, h, ref } from 'vue'
import { HomeOutlined, LogoutOutlined, SettingOutlined, UserOutlined } from '@ant-design/icons-vue'
import { MenuProps, message } from 'ant-design-vue'
import { useRouter } from 'vue-router'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import { userLogoutUsingPost } from '@/api/userController.ts'

const loginUserStore = useLoginUserStore()

// 未经过滤的菜单项
const originItems = [
  {
    key: '/',
    icon: () => h(HomeOutlined),
    label: '主页',
    title: '主页',
  },
  {
    key: '/help',
    label: '帮助文档',
    title: '帮助文档',
  },
  {
    key: '/add_picture',
    label: '创建图片',
    title: '创建图片',
  },
  {
    key: '/admin/userManage',
    label: '用户管理',
    title: '用户管理',
  },
  {
    key: '/admin/pictureManage',
    label: '图片管理',
    title: '图片管理',
  },
  {
    key: '/admin/spaceManage',
    label: '空间管理',
    title: '空间管理',
  },
]

// 根据权限过滤菜单项
const filterMenus = (menus = [] as MenuProps['items']) => {
  return menus?.filter((menu) => {
    // 管理员才能看到 /admin 开头的菜单
    if (menu?.key?.startsWith('/admin')) {
      const loginUser = loginUserStore.loginUser
      if (!loginUser || loginUser.userRole !== 'admin') {
        return false
      }
    }
    return true
  })
}

// 展示在菜单的路由数组
const items = computed(() => filterMenus(originItems))

const router = useRouter()
// 当前要高亮的菜单项
const current = ref<string[]>([])
// 监听路由变化，更新高亮菜单项
router.afterEach((to, from, next) => {
  current.value = [to.path]
})

// 路由跳转事件
const doMenuClick = ({ key }) => {
  router.push({
    path: key,
  })
}

// 用户注销
const doLogout = async () => {
  const res = await userLogoutUsingPost()
  if (res.data.code === 0) {
    loginUserStore.setLoginUser({
      userName: '未登录',
    })
    message.success('退出登录成功')
    await router.push('/user/login')
  } else {
    message.error('退出登录失败，' + res.data.message)
  }
}
</script>

<style scoped>
#globalHeader {
  animation: fadeInDown 0.5s ease-out;
}

#globalHeader .title-bar {
  display: flex;
  align-items: center;
  transition: all var(--transition-base);
  padding: 4px 0;
}

#globalHeader .title-bar:hover .logo {
  transform: scale(1.05) rotate(5deg);
}

#globalHeader .title-bar:hover .title {
  background: var(--primary-color);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.title {
  color: var(--text-primary);
  font-size: 20px;
  font-weight: 700;
  margin-left: 12px;
  letter-spacing: -0.5px;
  transition: all var(--transition-base);
}

.logo {
  height: 48px;
  transition: all var(--transition-bounce);
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.1));
}

/* 用户登录状态区域美化 */
.user-login-status {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  height: 100%;
}

.user-login-status .ant-space {
  cursor: pointer;
  padding: 8px 16px;
  border-radius: var(--radius-full);
  transition: all var(--transition-base);
}

.user-login-status .ant-space:hover {
  background: var(--bg-tertiary);
}

.user-login-status .ant-avatar {
  box-shadow: var(--shadow-md);
  transition: all var(--transition-base);
}

.user-login-status .ant-space:hover .ant-avatar {
  transform: scale(1.1);
  box-shadow: var(--shadow-lg);
}

/* 菜单项动画 */
#globalHeader :deep(.ant-menu-item) {
  font-weight: 500;
  transition: all var(--transition-base);
}

#globalHeader :deep(.ant-menu-item:hover) {
  transform: translateY(-2px);
}

#globalHeader :deep(.ant-menu-item-selected) {
  background: rgba(24, 144, 255, 0.08) !important;
  color: var(--primary-color) !important;
  font-weight: 600;
}

#globalHeader :deep(.ant-menu-item-selected::after) {
  border-bottom-color: var(--primary-color) !important;
  border-bottom-width: 3px !important;
}
</style>
