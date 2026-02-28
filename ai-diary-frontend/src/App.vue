<template>
  <div class="app-container">
    <header class="app-header">
      <h1>AI日记</h1>
    </header>
    
    <nav class="app-nav">
      <el-menu :default-active="activeMenu" class="el-menu-demo" mode="horizontal" @select="handleSelect">
        <el-menu-item index="/task">任务管理</el-menu-item>
        <el-menu-item index="/mood">心情记录</el-menu-item>
        <el-menu-item index="/thought">思路感悟</el-menu-item>
        <el-menu-item index="/ai">快速创建任务</el-menu-item>
      </el-menu>
    </nav>
    
    <main class="app-main">
      <router-view />
    </main>
    
    <footer class="app-footer">
      <p>© 2026 AI日记 App</p>
    </footer>
  </div>
</template>

<script>
export default {
  data() {
    return {
      activeMenu: '/task'
    }
  },
  methods: {
    handleSelect(key) {
      this.activeMenu = key
      this.$router.push(key)
    }
  },
  watch: {
    $route: {
      handler(to) {
        this.activeMenu = to.path
      },
      immediate: true
    }
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.app-header {
  background-color: #409eff;
  color: white;
  padding: 15px 20px;
  text-align: center;
}

.app-header h1 {
  font-size: 24px;
  font-weight: bold;
}

.app-nav {
  background-color: #f8f9fa;
  border-bottom: 1px solid #e4e7ed;
}

.app-main {
  flex: 1;
  padding: 20px;
  background-color: #f0f2f5;
}

.app-footer {
  background-color: #f8f9fa;
  border-top: 1px solid #e4e7ed;
  padding: 15px;
  text-align: center;
  color: #909399;
  font-size: 14px;
}
</style>