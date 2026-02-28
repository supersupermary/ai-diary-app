<template>
  <div class="task-container">
    <h2>任务管理</h2>
    
    <!-- 任务状态筛选 -->
    <div class="filter-section">
      <el-radio-group v-model="activeStatus" @change="fetchTasks">
        <el-radio-button label="all">全部</el-radio-button>
        <el-radio-button label="pending">待办</el-radio-button>
        <el-radio-button label="in_progress">进行中</el-radio-button>
        <el-radio-button label="completed">已完成</el-radio-button>
      </el-radio-group>
    </div>

    <!-- 任务列表 -->
    <el-table :data="tasks" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="description" label="描述" />
      <el-table-column prop="dueDate" label="截止时间">
        <template #default="scope">
          {{ formatDate(scope.row.dueDate) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="editTask(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteTask(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 任务表单 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑任务' : '新建任务'"
      width="500px"
    >
      <el-form :model="taskForm" label-width="100px">
        <el-form-item label="标题">
          <el-input v-model="taskForm.title" placeholder="请输入任务标题" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input type="textarea" v-model="taskForm.description" placeholder="请输入任务描述" />
        </el-form-item>
        <el-form-item label="截止时间">
          <el-date-picker
            v-model="taskForm.dueDate"
            type="datetime"
            placeholder="选择截止时间"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="taskForm.status" placeholder="选择状态">
            <el-option label="待办" value="pending" />
            <el-option label="进行中" value="in_progress" />
            <el-option label="已完成" value="completed" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveTask">保存</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 新建任务按钮 -->
    <el-button type="primary" style="margin-top: 20px" @click="openCreateDialog">新建任务</el-button>
  </div>
</template>

<script>
export default {
  data() {
    return {
      tasks: [],
      activeStatus: 'all',
      dialogVisible: false,
      isEdit: false,
      taskForm: {
        id: null,
        title: '',
        description: '',
        dueDate: null,
        status: 'pending'
      }
    }
  },
  mounted() {
    this.fetchTasks()
  },
  methods: {
    fetchTasks() {
      let url = 'http://localhost:8081/api/tasks'
      if (this.activeStatus !== 'all') {
        url += `/status/${this.activeStatus}`
      }
      
      fetch(url)
        .then(response => response.json())
        .then(data => {
          this.tasks = data
        })
        .catch(error => {
          console.error('Error fetching tasks:', error)
        })
    },
    openCreateDialog() {
      this.isEdit = false
      this.taskForm = {
        id: null,
        title: '',
        description: '',
        dueDate: null,
        status: 'pending'
      }
      this.dialogVisible = true
    },
    editTask(task) {
      this.isEdit = true
      this.taskForm = {
        id: task.id,
        title: task.title,
        description: task.description,
        dueDate: task.dueDate ? new Date(task.dueDate) : null,
        status: task.status
      }
      this.dialogVisible = true
    },
    saveTask() {
      const url = this.isEdit 
        ? `http://localhost:8081/api/tasks/${this.taskForm.id}`
        : 'http://localhost:8081/api/tasks'
      
      const method = this.isEdit ? 'PUT' : 'POST'
      
      fetch(url, {
        method: method,
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(this.taskForm)
      })
      .then(response => response.json())
      .then(() => {
        this.dialogVisible = false
        this.fetchTasks()
      })
      .catch(error => {
        console.error('Error saving task:', error)
      })
    },
    deleteTask(id) {
      this.$confirm('确定要删除这个任务吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        fetch(`http://localhost:8081/api/tasks/${id}`, {
          method: 'DELETE'
        })
        .then(() => {
          this.fetchTasks()
        })
        .catch(error => {
          console.error('Error deleting task:', error)
        })
      })
    },
    formatDate(dateString) {
      if (!dateString) return ''
      const date = new Date(dateString)
      return date.toLocaleString()
    },
    getStatusType(status) {
      switch (status) {
        case 'pending': return 'info'
        case 'in_progress': return 'warning'
        case 'completed': return 'success'
        default: return 'info'
      }
    },
    getStatusText(status) {
      switch (status) {
        case 'pending': return '待办'
        case 'in_progress': return '进行中'
        case 'completed': return '已完成'
        default: return status
      }
    }
  }
}
</script>

<style scoped>
.task-container {
  padding: 20px;
}

.filter-section {
  margin-bottom: 20px;
}

.dialog-footer {
  text-align: right;
}
</style>