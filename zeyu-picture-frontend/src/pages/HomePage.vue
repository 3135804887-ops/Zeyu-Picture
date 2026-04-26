<template>
  <div id="homePage">
    <!-- 搜索框 -->
    <div class="search-bar">
      <a-input-search
        v-model:value="searchParams.searchText"
        placeholder="从海量图片中搜索"
        enter-button="搜索"
        size="large"
        @search="doSearch"
      />
    </div>
    <!-- 分类和标签筛选 -->
    <a-tabs v-model:active-key="selectedCategory" @change="doSearch">
      <a-tab-pane key="all" tab="全部" />
      <a-tab-pane v-for="category in categoryList" :tab="category" :key="category" />
    </a-tabs>
    <div class="tag-bar">
      <span style="margin-right: 8px">标签：</span>
      <a-space :size="[0, 8]" wrap>
        <a-checkable-tag
          v-for="(tag, index) in tagList"
          :key="tag"
          v-model:checked="selectedTagList[index]"
          @change="doSearch"
        >
          {{ tag }}
        </a-checkable-tag>
      </a-space>
    </div>
    <!-- 图片列表 -->
    <PictureList :dataList="dataList" :loading="loading" />
    <!-- 分页 -->
    <a-pagination
      style="text-align: right"
      v-model:current="searchParams.current"
      v-model:pageSize="searchParams.pageSize"
      :total="total"
      @change="onPageChange"
    />
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import {
  listPictureTagCategoryUsingGet,
  listPictureVoByPageUsingPost,
} from '@/api/pictureController.ts'
import { message } from 'ant-design-vue'
import PictureList from '@/components/PictureList.vue' // 定义数据

// 定义数据
const dataList = ref<API.PictureVO[]>([])
const total = ref(0)
const loading = ref(true)

// 搜索条件
const searchParams = reactive<API.PictureQueryRequest>({
  current: 1,
  pageSize: 12,
  sortField: 'createTime',
  sortOrder: 'descend',
})

// 获取数据
const fetchData = async () => {
  loading.value = true
  // 转换搜索参数
  const params = {
    ...searchParams,
    tags: [] as string[],
  }
  if (selectedCategory.value !== 'all') {
    params.category = selectedCategory.value
  }
  // [true, false, false] => ['java']
  selectedTagList.value.forEach((useTag, index) => {
    if (useTag) {
      params.tags.push(tagList.value[index])
    }
  })
  const res = await listPictureVoByPageUsingPost(params)
  if (res.data.code === 0 && res.data.data) {
    dataList.value = res.data.data.records ?? []
    total.value = res.data.data.total ?? 0
  } else {
    message.error('获取数据失败，' + res.data.message)
  }
  loading.value = false
}

// 页面加载时获取数据，请求一次
onMounted(() => {
  fetchData()
})

// 分页参数
const onPageChange = (page: number, pageSize: number) => {
  searchParams.current = page
  searchParams.pageSize = pageSize
  fetchData()
}

// 搜索
const doSearch = () => {
  // 重置搜索条件
  searchParams.current = 1
  fetchData()
}

// 标签和分类列表
const categoryList = ref<string[]>([])
const selectedCategory = ref<string>('all')
const tagList = ref<string[]>([])
const selectedTagList = ref<boolean[]>([])

/**
 * 获取标签和分类选项
 * @param values
 */
const getTagCategoryOptions = async () => {
  const res = await listPictureTagCategoryUsingGet()
  if (res.data.code === 0 && res.data.data) {
    tagList.value = res.data.data.tagList ?? []
    categoryList.value = res.data.data.categoryList ?? []
  } else {
    message.error('获取标签分类列表失败，' + res.data.message)
  }
}

onMounted(() => {
  getTagCategoryOptions()
})
</script>

<style scoped>
#homePage {
  margin-bottom: 24px;
  animation: fadeIn 0.6s ease-out;
}

/* 搜索框区域美化 */
#homePage .search-bar {
  max-width: 680px;
  margin: 0 auto 32px;
  padding: 48px 24px 32px;
  animation: fadeInDown 0.6s ease-out;
}

#homePage .search-bar :deep(.ant-input-search) {
  box-shadow: var(--shadow-xl);
  border-radius: var(--radius-xl);
  overflow: hidden;
  transition: all var(--transition-base);
}

#homePage .search-bar :deep(.ant-input-search:hover) {
  box-shadow: var(--shadow-2xl);
  transform: translateY(-2px);
}

#homePage .search-bar :deep(.ant-input-search .ant-input) {
  height: 56px;
  font-size: 16px;
  border: 2px solid var(--border-light);
  border-radius: var(--radius-xl) 0 0 var(--radius-xl);
  padding: 0 24px;
  transition: all var(--transition-base);
}

#homePage .search-bar :deep(.ant-input-search .ant-input:focus) {
  border-color: var(--primary-color);
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

#homePage .search-bar :deep(.ant-input-search .ant-input-group-addon) {
  border-radius: 0 var(--radius-xl) var(--radius-xl) 0;
}

#homePage .search-bar :deep(.ant-btn-primary) {
  height: 56px;
  padding: 0 32px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 0 var(--radius-xl) var(--radius-xl) 0;
}

/* Tabs 美化 */
#homePage :deep(.ant-tabs) {
  animation: fadeInUp 0.6s ease-out 0.1s backwards;
}

#homePage :deep(.ant-tabs-nav) {
  margin-bottom: 24px;
  padding: 0 8px;
}

#homePage :deep(.ant-tabs-tab) {
  padding: 12px 20px;
  font-size: 15px;
  font-weight: 500;
  border-radius: var(--radius-md);
  margin: 0 4px;
  transition: all var(--transition-base);
}

#homePage :deep(.ant-tabs-tab:hover) {
  background: var(--bg-tertiary);
  color: var(--primary-color);
}

#homePage :deep(.ant-tabs-tab-active) {
  background: rgba(24, 144, 255, 0.1);
}

#homePage :deep(.ant-tabs-ink-bar) {
  height: 3px;
  border-radius: var(--radius-full);
  background: var(--primary-color);
}

/* 标签栏美化 */
#homePage .tag-bar {
  margin-bottom: 32px;
  padding: 20px;
  background: var(--bg-elevated);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  animation: fadeInUp 0.6s ease-out 0.2s backwards;
}

#homePage .tag-bar > span {
  font-weight: 600;
  color: var(--text-secondary);
  font-size: 14px;
}

#homePage .tag-bar :deep(.ant-tag-checkable) {
  border: 2px solid var(--border-light);
  background: var(--bg-secondary);
  color: var(--text-secondary);
  padding: 6px 16px;
  font-size: 13px;
  font-weight: 500;
  border-radius: var(--radius-full);
  cursor: pointer;
  transition: all var(--transition-base);
  margin: 4px;
}

#homePage .tag-bar :deep(.ant-tag-checkable:hover) {
  border-color: var(--primary-light);
  color: var(--primary-color);
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

#homePage .tag-bar :deep(.ant-tag-checkable-checked) {
  background: var(--primary-color);
  border-color: transparent;
  color: var(--text-inverse);
  box-shadow: var(--shadow-colored);
}

#homePage .tag-bar :deep(.ant-tag-checkable-checked:hover) {
  transform: translateY(-2px) scale(1.05);
  box-shadow: var(--shadow-xl);
}

/* 分页美化 */
#homePage :deep(.ant-pagination) {
  text-align: center;
  margin-top: 48px;
  padding: 24px;
  animation: fadeInUp 0.6s ease-out 0.3s backwards;
}

#homePage :deep(.ant-pagination-item),
#homePage :deep(.ant-pagination-prev),
#homePage :deep(.ant-pagination-next) {
  border-radius: var(--radius-md);
  border: 2px solid var(--border-light);
  transition: all var(--transition-base);
  font-weight: 500;
}

#homePage :deep(.ant-pagination-item:hover),
#homePage :deep(.ant-pagination-prev:hover),
#homePage :deep(.ant-pagination-next:hover) {
  border-color: var(--primary-color);
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

#homePage :deep(.ant-pagination-item-active) {
  background: var(--primary-color);
  border-color: transparent;
  box-shadow: var(--shadow-colored);
}

#homePage :deep(.ant-pagination-item-active:hover) {
  transform: translateY(-2px) scale(1.05);
}
</style>
