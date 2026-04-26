<template>
  <div id="globalSider">
    <a-layout-sider
      v-if="loginUserStore.loginUser.id"
      width="200"
      breakpoint="lg"
      collapsed-width="0"
    >
      <a-menu
        v-model:selectedKeys="current"
        mode="inline"
        :items="menuItems"
        @click="doMenuClick"
      />
    </a-layout-sider>
  </div>
</template>
<script lang="ts" setup>
import { computed, h, ref, watchEffect } from 'vue'
import { PictureOutlined, TeamOutlined, UserOutlined } from '@ant-design/icons-vue'
import { useRouter } from 'vue-router'
import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'
import { SPACE_TYPE_ENUM } from '@/constants/space.ts'
import { listMyTeamSpaceUsingPost } from '@/api/spaceUserController.ts'
import { message } from 'ant-design-vue'

const loginUserStore = useLoginUserStore()

// 固定的菜单列表
const fixedMenuItems = [
  {
    key: '/',
    icon: () => h(PictureOutlined),
    label: '公共图库',
  },
  {
    key: '/my_space',
    label: '我的空间',
    icon: () => h(UserOutlined),
  },
  {
    key: '/add_space?type=' + SPACE_TYPE_ENUM.TEAM,
    label: '创建团队',
    icon: () => h(TeamOutlined),
  },
]

const teamSpaceList = ref<API.SpaceUserVO[]>([])
const menuItems = computed(() => {
  // 如果用户没有团队空间，则只展示固定菜单
  if (teamSpaceList.value.length < 1) {
    return fixedMenuItems
  }
  // 如果用户有团队空间，则展示固定菜单和团队空间菜单
  // 展示团队空间分组
  const teamSpaceSubMenus = teamSpaceList.value.map((spaceUser) => {
    const space = spaceUser.space
    return {
      key: '/space/' + spaceUser.spaceId,
      label: space?.spaceName,
    }
  })
  const teamSpaceMenuGroup = {
    type: 'group',
    label: '我的团队',
    key: 'teamSpace',
    children: teamSpaceSubMenus,
  }
  return [...fixedMenuItems, teamSpaceMenuGroup]
})

// 加载团队空间列表
const fetchTeamSpaceList = async () => {
  const res = await listMyTeamSpaceUsingPost()
  if (res.data.code === 0 && res.data.data) {
    teamSpaceList.value = res.data.data
  } else {
    message.error('加载我的团队空间失败，' + res.data.message)
  }
}

/**
 * 监听变量，改变时触发数据的重新加载
 */
watchEffect(() => {
  // 登录才加载
  if (loginUserStore.loginUser.id) {
    fetchTeamSpaceList()
  }
})

const router = useRouter()
// 当前要高亮的菜单项
const current = ref<string[]>([])
// 监听路由变化，更新高亮菜单项
router.afterEach((to, from, next) => {
  current.value = [to.path]
})

// 路由跳转事件
const doMenuClick = ({ key }) => {
  router.push(key)
}
</script>

<style scoped>
#globalSider .ant-layout-sider {
  background: none;
}

/* 菜单项美化 */
#globalSider :deep(.ant-menu-item) {
  display: flex;
  align-items: center;
  height: 44px;
  line-height: 44px;
  margin: 6px 12px;
  border-radius: var(--radius-md);
  font-weight: 500;
  transition: all var(--transition-base);
  position: relative;
  overflow: hidden;
}

#globalSider :deep(.ant-menu-item::before) {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  width: 3px;
  background: var(--primary-color);
  transform: scaleY(0);
  transition: transform var(--transition-base);
  border-radius: 0 var(--radius-sm) var(--radius-sm) 0;
}

#globalSider :deep(.ant-menu-item:hover) {
  background: rgba(24, 144, 255, 0.08);
  transform: translateX(4px);
}

#globalSider :deep(.ant-menu-item-selected) {
  background: rgba(24, 144, 255, 0.15);
  color: var(--primary-color);
  font-weight: 600;
}

#globalSider :deep(.ant-menu-item-selected::before) {
  transform: scaleY(1);
}

#globalSider :deep(.ant-menu-item-selected:hover) {
  background: rgba(24, 144, 255, 0.2);
}

/* 图标美化 */
#globalSider :deep(.ant-menu-item .anticon) {
  font-size: 18px;
  margin-right: 12px;
  transition: all var(--transition-base);
}

#globalSider :deep(.ant-menu-item:hover .anticon) {
  transform: scale(1.1);
}

#globalSider :deep(.ant-menu-item-selected .anticon) {
  color: var(--primary-color);
}

/* 分组标题美化 */
#globalSider :deep(.ant-menu-item-group-title) {
  padding: 16px 16px 8px;
  font-size: 12px;
  font-weight: 600;
  color: var(--text-tertiary);
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

/* 分组列表美化 */
#globalSider :deep(.ant-menu-item-group-list) {
  margin-bottom: 16px;
}

/* 菜单整体动画 */
#globalSider :deep(.ant-menu-item) {
  animation: fadeInUp 0.3s ease-out backwards;
}

#globalSider :deep(.ant-menu-item:nth-child(1)) {
  animation-delay: 0.05s;
}

#globalSider :deep(.ant-menu-item:nth-child(2)) {
  animation-delay: 0.1s;
}

#globalSider :deep(.ant-menu-item:nth-child(3)) {
  animation-delay: 0.15s;
}

#globalSider :deep(.ant-menu-item:nth-child(4)) {
  animation-delay: 0.2s;
}

#globalSider :deep(.ant-menu-item:nth-child(5)) {
  animation-delay: 0.25s;
}
</style>
