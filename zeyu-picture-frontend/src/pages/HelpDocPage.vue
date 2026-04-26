<template>
  <div id="helpDocPage">
    <div class="help-header">
      <h1 class="help-title">
        <BookOutlined class="header-icon" />
        云图库使用指南
      </h1>
      <p class="help-subtitle">欢迎使用Rain图库，这里是您的智能协同图片管理平台</p>
    </div>

    <a-anchor :affix="true" :offset-top="80">
      <a-anchor-link href="#quick-start" title="快速开始" />
      <a-anchor-link href="#upload" title="上传图片" />
      <a-anchor-link href="#manage" title="管理图片" />
      <a-anchor-link href="#space" title="空间管理" />
      <a-anchor-link href="#search" title="搜索功能" />
      <a-anchor-link href="#limits" title="使用限制" />
    </a-anchor>

    <div class="help-content">
      <!-- 快速开始 -->
      <section id="quick-start" class="help-section">
        <h2 class="section-title">
          <RocketOutlined class="title-icon" />
          快速开始
        </h2>
        <div class="section-content">
          <div class="feature-card">
            <UserAddOutlined class="card-icon" />
            <h3>1. 注册账号</h3>
            <p>点击右上角"登录"按钮，选择"去注册"创建您的账号。账号密码需至少 8 位字符。</p>
          </div>
          <div class="feature-card">
            <HomeOutlined class="card-icon" />
            <h3>2. 浏览图库</h3>
            <p>在主页可以浏览所有公开图片，使用分类和标签快速筛选您需要的图片资源。</p>
          </div>
          <div class="feature-card">
            <CloudUploadOutlined class="card-icon" />
            <h3>3. 上传图片</h3>
            <p>点击"创建图片"开始上传您的图片，支持本地文件上传和 URL 链接上传两种方式。</p>
          </div>
        </div>
      </section>

      <!-- 上传图片 -->
      <section id="upload" class="help-section">
        <h2 class="section-title">
          <CloudUploadOutlined class="title-icon" />
          上传图片
        </h2>
        <div class="section-content">
          <div class="info-box info-primary">
            <h3><FolderOpenOutlined /> 文件上传</h3>
            <ul>
              <li>支持格式：JPG、PNG、GIF、WEBP 等常见图片格式</li>
              <li>单张图片大小：最大 10MB</li>
              <li>拖拽上传：直接将图片拖入上传区域即可</li>
              <li>批量上传：可一次选择多张图片进行批量上传</li>
            </ul>
          </div>

          <div class="info-box info-success">
            <h3><LinkOutlined /> URL 上传</h3>
            <ul>
              <li>粘贴图片链接地址，系统自动抓取图片</li>
              <li>支持 HTTP 和 HTTPS 协议</li>
              <li>适合快速导入网络图片资源</li>
            </ul>
          </div>

          <div class="tip-box">
            <BulbOutlined class="tip-icon" />
            <div>
              <strong>上传技巧：</strong>
              <p>上传后可以为图片添加名称、简介、分类和标签，方便后续管理和搜索。建议使用有意义的分类和标签，提高图片的可检索性。</p>
            </div>
          </div>
        </div>
      </section>

      <!-- 管理图片 -->
      <section id="manage" class="help-section">
        <h2 class="section-title">
          <PictureOutlined class="title-icon" />
          管理图片
        </h2>
        <div class="section-content">
          <div class="feature-grid">
            <div class="feature-item">
              <EditOutlined class="feature-icon" />
              <h3>编辑信息</h3>
              <p>修改图片名称、简介、分类和标签，优化图片的组织结构。</p>
            </div>
            <div class="feature-item">
              <ScissorOutlined class="feature-icon" />
              <h3>图片裁剪</h3>
              <p>使用内置裁剪工具，自由调整图片尺寸和比例，满足不同场景需求。</p>
            </div>
            <div class="feature-item">
              <ExpandOutlined class="feature-icon" />
              <h3>AI 扩图</h3>
              <p>利用 AI 技术智能扩展图片边缘，创造更大尺寸的图片内容。</p>
            </div>
            <div class="feature-item">
              <DownloadOutlined class="feature-icon" />
              <h3>免费下载</h3>
              <p>所有图片支持免费下载，无水印，可用于个人和商业用途。</p>
            </div>
            <div class="feature-item">
              <ShareAltOutlined class="feature-icon" />
              <h3>分享链接</h3>
              <p>生成图片分享链接和二维码，方便快速分享给他人。</p>
            </div>
            <div class="feature-item">
              <DeleteOutlined class="feature-icon" />
              <h3>删除图片</h3>
              <p>删除不需要的图片，保持图库整洁有序。</p>
            </div>
          </div>
        </div>
      </section>

      <!-- 空间管理 -->
      <section id="space" class="help-section">
        <h2 class="section-title">
          <AppstoreOutlined class="title-icon" />
          空间管理
        </h2>
        <div class="section-content">
          <div class="space-intro">
            <p>空间是云图库的核心功能，帮助您更好地组织和协作管理图片资源。</p>
          </div>

          <div class="space-types">
            <div class="space-type-card">
              <div class="type-badge personal">
                <UserOutlined /> 个人空间
              </div>
              <h3><UserOutlined /> 个人空间</h3>
              <ul>
                <li>每个用户自动拥有一个私人空间</li>
                <li>存储个人图片资源</li>
                <li>完全私密，仅自己可见</li>
                <li>支持自定义分类和标签体系</li>
              </ul>
            </div>

            <div class="space-type-card">
              <div class="type-badge team">
                <TeamOutlined /> 团队空间
              </div>
              <h3><TeamOutlined /> 团队空间</h3>
              <ul>
                <li>创建团队空间，邀请成员协作</li>
                <li>支持多人共同管理图片</li>
                <li>灵活的权限管理系统</li>
                <li>适合团队项目和企业使用</li>
              </ul>
            </div>
          </div>

          <div class="info-box info-warning">
            <h3><SafetyOutlined /> 权限说明</h3>
            <ul>
              <li><strong>空间管理员：</strong>拥有所有权限，可以管理成员、编辑和删除所有图片</li>
              <li><strong>空间成员：</strong>可以上传、编辑和删除自己的图片，查看空间内所有图片</li>
              <li><strong>访客：</strong>仅可查看公开空间的图片，无法进行编辑操作</li>
            </ul>
          </div>
        </div>
      </section>

      <!-- 搜索功能 -->
      <section id="search" class="help-section">
        <h2 class="section-title">
          <SearchOutlined class="title-icon" />
          搜索功能
        </h2>
        <div class="section-content">
          <div class="search-features">
            <div class="search-item">
              <FontSizeOutlined class="search-icon" />
              <h3>关键词搜索</h3>
              <p>在搜索框输入关键词，系统会在图片名称和简介中进行匹配查找。</p>
            </div>
            <div class="search-item">
              <TagsOutlined class="search-icon" />
              <h3>分类筛选</h3>
              <p>点击分类标签，快速筛选特定类别的图片，如风景、人物、动物等。</p>
            </div>
            <div class="search-item">
              <FilterOutlined class="search-icon" />
              <h3>标签过滤</h3>
              <p>选择多个标签组合筛选，精准定位您需要的图片资源。</p>
            </div>
            <div class="search-item">
              <ControlOutlined class="search-icon" />
              <h3>高级搜索</h3>
              <p>使用高级搜索功能，可以按照图片尺寸、格式、上传时间等条件进行精确查询。</p>
            </div>
          </div>

          <div class="tip-box">
            <BulbOutlined class="tip-icon" />
            <div>
              <strong>搜索技巧：</strong>
              <p>组合使用关键词、分类和标签可以获得更精准的搜索结果。建议为图片添加详细的标签，提高搜索效率。</p>
            </div>
          </div>
        </div>
      </section>

      <!-- 使用限制 -->
      <section id="limits" class="help-section">
        <h2 class="section-title">
          <WarningOutlined class="title-icon" />
          使用限制
        </h2>
        <div class="section-content">
          <div class="limits-table">
            <table>
              <thead>
                <tr>
                  <th>项目</th>
                  <th>免费用户</th>
                  <th>VIP 用户</th>
                </tr>
              </thead>
              <tbody>
                <tr>
                  <td>存储空间</td>
                  <td>1 GB</td>
                  <td>100 GB</td>
                </tr>
                <tr>
                  <td>单张图片大小</td>
                  <td>10 MB</td>
                  <td>50 MB</td>
                </tr>
                <tr>
                  <td>每日上传数量</td>
                  <td>50 张</td>
                  <td>无限制</td>
                </tr>
                <tr>
                  <td>团队空间数量</td>
                  <td>1 个</td>
                  <td>10 个</td>
                </tr>
                <tr>
                  <td>AI 扩图次数</td>
                  <td>10 次/天</td>
                  <td>无限制</td>
                </tr>
                <tr>
                  <td>批量操作</td>
                  <td>最多 10 张</td>
                  <td>最多 100 张</td>
                </tr>
              </tbody>
            </table>
          </div>

          <div class="info-box info-danger">
            <h3><StopOutlined /> 使用规范</h3>
            <ul>
              <li>禁止上传违法、色情、暴力等违规内容</li>
              <li>禁止上传侵犯他人版权的图片</li>
              <li>禁止使用自动化工具恶意上传或下载</li>
              <li>违规账号将被永久封禁</li>
            </ul>
          </div>

          <div class="upgrade-box">
            <CrownOutlined class="upgrade-icon" />
            <h3>升级 VIP</h3>
            <p>升级为 VIP 用户，解锁更多高级功能和更大的存储空间。</p>
            <a-button type="primary" size="large" @click="goToVip">
              立即升级
            </a-button>
          </div>
        </div>
      </section>

      <!-- 联系我们 -->
      <section class="help-section contact-section">
        <h2 class="section-title">
          <CustomerServiceOutlined class="title-icon" />
          需要帮助？
        </h2>
        <div class="section-content">
          <div class="contact-box">
            <p>如果您在使用过程中遇到任何问题，欢迎通过以下方式联系我们：</p>
            <div class="contact-methods">
              <div class="contact-item">
                <MailOutlined class="contact-icon" />
                <span>邮箱：3135804887@qq.com</span>
              </div>
              <div class="contact-item">
                <MessageOutlined class="contact-icon" />
                <span>在线客服：工作日 9:00-18:00</span>
              </div>
            </div>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import {
  BookOutlined,
  RocketOutlined,
  UserAddOutlined,
  HomeOutlined,
  CloudUploadOutlined,
  FolderOpenOutlined,
  LinkOutlined,
  BulbOutlined,
  PictureOutlined,
  EditOutlined,
  ScissorOutlined,
  ExpandOutlined,
  DownloadOutlined,
  ShareAltOutlined,
  DeleteOutlined,
  AppstoreOutlined,
  UserOutlined,
  TeamOutlined,
  SafetyOutlined,
  SearchOutlined,
  FontSizeOutlined,
  TagsOutlined,
  FilterOutlined,
  ControlOutlined,
  WarningOutlined,
  StopOutlined,
  CrownOutlined,
  CustomerServiceOutlined,
  MailOutlined,
  MessageOutlined,
  GlobalOutlined,
} from '@ant-design/icons-vue'

const router = useRouter()

const goToVip = () => {
  router.push('/user_exchange_vip')
}
</script>

<style scoped>
#helpDocPage {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px 48px;
  animation: fadeIn 0.6s ease-out;
}

/* 头部 */
.help-header {
  text-align: center;
  padding: 48px 0 32px;
  background: var(--primary-color);
  margin: -32px -24px 48px;
  border-radius: 0 0 var(--radius-xl) var(--radius-xl);
  box-shadow: var(--shadow-xl);
}

.help-title {
  font-size: 42px;
  font-weight: 800;
  color: var(--text-inverse);
  margin-bottom: 12px;
  letter-spacing: -1px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 16px;
}

.header-icon {
  font-size: 48px;
}

.help-subtitle {
  font-size: 18px;
  color: rgba(255, 255, 255, 0.9);
  font-weight: 500;
}

/* 锚点导航 */
#helpDocPage :deep(.ant-anchor) {
  position: fixed;
  right: 32px;
  top: 120px;
  width: 180px;
  background: var(--bg-elevated);
  padding: 16px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
  border: 1px solid var(--border-light);
  z-index: 10;
}

#helpDocPage :deep(.ant-anchor-link) {
  padding: 8px 12px;
  border-radius: var(--radius-md);
  transition: all var(--transition-base);
}

#helpDocPage :deep(.ant-anchor-link:hover) {
  background: var(--bg-tertiary);
}

#helpDocPage :deep(.ant-anchor-link-active) {
  background: rgba(24, 144, 255, 0.08);
}

/* 内容区域 */
.help-content {
  max-width: 900px;
}

/* 章节 */
.help-section {
  margin-bottom: 64px;
  animation: fadeInUp 0.6s ease-out backwards;
}

.help-section:nth-child(1) { animation-delay: 0.1s; }
.help-section:nth-child(2) { animation-delay: 0.2s; }
.help-section:nth-child(3) { animation-delay: 0.3s; }

.section-title {
  font-size: 32px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 24px;
  display: flex;
  align-items: center;
  gap: 12px;
  padding-bottom: 16px;
  border-bottom: 3px solid var(--border-light);
  position: relative;
}

.section-title::after {
  content: '';
  position: absolute;
  bottom: -3px;
  left: 0;
  width: 80px;
  height: 3px;
  background: var(--primary-color);
  border-radius: var(--radius-full);
}

.title-icon {
  font-size: 36px;
  color: var(--primary-color);
}

.section-content {
  padding: 8px 0;
}

/* 功能卡片 */
.feature-card {
  background: var(--bg-elevated);
  padding: 32px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-md);
  border: 2px solid var(--border-light);
  margin-bottom: 20px;
  transition: all var(--transition-base);
}

.feature-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-xl);
  border-color: var(--primary-light);
}

.card-icon {
  font-size: 48px;
  margin-bottom: 16px;
  color: var(--primary-color);
}

.feature-card h3 {
  font-size: 20px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 12px;
}

.feature-card p {
  font-size: 15px;
  color: var(--text-secondary);
  line-height: 1.8;
}

/* 信息框 */
.info-box {
  background: var(--bg-elevated);
  padding: 24px;
  border-radius: var(--radius-lg);
  border-left: 4px solid var(--primary-color);
  margin-bottom: 20px;
  box-shadow: var(--shadow-sm);
}

.info-box h3 {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 12px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.info-box h3 :deep(.anticon) {
  font-size: 20px;
}

.info-box ul {
  margin: 0;
  padding-left: 20px;
}

.info-box li {
  font-size: 15px;
  color: var(--text-secondary);
  line-height: 2;
  margin-bottom: 8px;
}

.info-primary {
  border-left-color: #1890ff;
  background: rgba(24, 144, 255, 0.08);
}

.info-success {
  border-left-color: #52c41a;
  background: rgba(82, 196, 26, 0.08);
}

.info-warning {
  border-left-color: #faad14;
  background: rgba(250, 173, 20, 0.08);
}

.info-danger {
  border-left-color: #ff4d4f;
  background: rgba(255, 77, 79, 0.08);
}

/* 提示框 */
.tip-box {
  background: rgba(24, 144, 255, 0.06);
  padding: 20px;
  border-radius: var(--radius-lg);
  border: 1px solid rgba(24, 144, 255, 0.2);
  margin-top: 20px;
  display: flex;
  gap: 12px;
  align-items: flex-start;
}

.tip-icon {
  font-size: 24px;
  color: var(--primary-color);
  flex-shrink: 0;
  margin-top: 2px;
}

.tip-box strong {
  color: var(--primary-color);
  font-size: 16px;
  display: block;
  margin-bottom: 8px;
}

.tip-box p {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.8;
  margin: 0;
}

/* 功能网格 */
.feature-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
  margin-top: 24px;
}

.feature-item {
  background: var(--bg-elevated);
  padding: 24px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-md);
  border: 2px solid var(--border-light);
  text-align: center;
  transition: all var(--transition-base);
}

.feature-item:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-xl);
  border-color: var(--primary-light);
}

.feature-icon {
  font-size: 40px;
  margin-bottom: 12px;
  color: var(--primary-color);
}

.feature-item h3 {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 8px;
}

.feature-item p {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.6;
}

/* 空间类型 */
.space-intro {
  background: var(--bg-secondary);
  padding: 20px;
  border-radius: var(--radius-lg);
  margin-bottom: 24px;
  text-align: center;
}

.space-intro p {
  font-size: 16px;
  color: var(--text-secondary);
  margin: 0;
}

.space-types {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 24px;
  margin-top: 24px;
}

.space-type-card {
  background: var(--bg-elevated);
  padding: 32px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
  border: 2px solid var(--border-light);
  position: relative;
  transition: all var(--transition-base);
}

.space-type-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-xl);
}

.type-badge {
  position: absolute;
  top: 16px;
  right: 16px;
  padding: 6px 16px;
  border-radius: var(--radius-full);
  font-size: 12px;
  font-weight: 600;
  color: var(--text-inverse);
}

.type-badge.personal {
  background: #1890ff;
}

.type-badge.team {
  background: #722ed1;
}

.space-type-card h3 {
  font-size: 22px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 16px;
}

.space-type-card ul {
  margin: 0;
  padding-left: 20px;
}

.space-type-card li {
  font-size: 15px;
  color: var(--text-secondary);
  line-height: 2;
  margin-bottom: 8px;
}

/* 搜索功能 */
.search-features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-top: 24px;
}

.search-item {
  background: var(--bg-elevated);
  padding: 24px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-md);
  border: 2px solid var(--border-light);
  transition: all var(--transition-base);
}

.search-item:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-xl);
  border-color: var(--primary-light);
}

.search-icon {
  font-size: 32px;
  color: var(--primary-color);
  margin-bottom: 12px;
  display: block;
}

.search-item h3 {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 12px;
}

.search-item p {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.6;
  margin: 0;
}

/* 限制表格 */
.limits-table {
  background: var(--bg-elevated);
  padding: 24px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-md);
  border: 1px solid var(--border-light);
  margin-bottom: 24px;
  overflow-x: auto;
}

.limits-table table {
  width: 100%;
  border-collapse: collapse;
}

.limits-table th,
.limits-table td {
  padding: 16px;
  text-align: left;
  border-bottom: 1px solid var(--border-light);
}

.limits-table th {
  background: var(--bg-secondary);
  font-weight: 600;
  color: var(--text-primary);
  font-size: 15px;
}

.limits-table td {
  color: var(--text-secondary);
  font-size: 14px;
}

.limits-table tr:last-child td {
  border-bottom: none;
}

.limits-table tr:hover {
  background: var(--bg-tertiary);
}

/* 升级框 */
.upgrade-box {
  background: var(--primary-color);
  padding: 32px;
  border-radius: var(--radius-lg);
  text-align: center;
  box-shadow: var(--shadow-colored);
  margin-top: 24px;
  position: relative;
  overflow: hidden;
}

.upgrade-icon {
  font-size: 48px;
  color: var(--text-inverse);
  margin-bottom: 16px;
  display: block;
  animation: float 3s ease-in-out infinite;
}

.upgrade-box h3 {
  font-size: 24px;
  font-weight: 700;
  color: var(--text-inverse);
  margin-bottom: 12px;
}

.upgrade-box p {
  font-size: 16px;
  color: rgba(255, 255, 255, 0.9);
  margin-bottom: 24px;
}

.upgrade-box .ant-btn {
  height: 48px;
  padding: 0 48px;
  font-size: 16px;
  font-weight: 600;
  background: var(--text-inverse);
  color: var(--primary-color);
  border: none;
}

.upgrade-box .ant-btn:hover {
  transform: translateY(-2px) scale(1.05);
  box-shadow: var(--shadow-xl);
}

/* 联系我们 */
.contact-section {
  background: var(--bg-secondary);
  padding: 48px;
  border-radius: var(--radius-xl);
  margin-top: 48px;
}

.contact-box {
  text-align: center;
}

.contact-box p {
  font-size: 16px;
  color: var(--text-secondary);
  margin-bottom: 32px;
}

.contact-methods {
  display: flex;
  flex-direction: column;
  gap: 16px;
  max-width: 500px;
  margin: 0 auto;
}

.contact-item {
  background: var(--bg-elevated);
  padding: 16px 24px;
  border-radius: var(--radius-lg);
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 15px;
  color: var(--text-secondary);
  box-shadow: var(--shadow-sm);
  transition: all var(--transition-base);
}

.contact-item:hover {
  transform: translateX(4px);
  box-shadow: var(--shadow-md);
}

.contact-icon {
  font-size: 24px;
  color: var(--primary-color);
}

.contact-item a {
  color: var(--primary-color);
  text-decoration: none;
  font-weight: 600;
}

.contact-item a:hover {
  text-decoration: underline;
}

/* 响应式 */
@media (max-width: 1400px) {
  #helpDocPage :deep(.ant-anchor) {
    display: none;
  }
}

@media (max-width: 768px) {
  .help-header {
    padding: 32px 16px;
  }

  .help-title {
    font-size: 32px;
  }

  .help-subtitle {
    font-size: 16px;
  }

  .section-title {
    font-size: 24px;
  }

  .feature-grid,
  .space-types,
  .search-features {
    grid-template-columns: 1fr;
  }

  .contact-section {
    padding: 32px 24px;
  }
}
</style>
