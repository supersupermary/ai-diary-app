<template>
  <div class="ai-chat-container">
    <h2>快速创建任务</h2>
    
    <el-card class="ai-chat-card">
      <div class="chat-header">
        <h3>快速添加任务</h3>
        <p>填写任务信息，快速创建新任务</p>
      </div>
      
      <el-form :model="taskForm" label-width="80px">
        <el-form-item label="任务标题">
          <el-input v-model="taskForm.title" placeholder="请输入任务标题" />
        </el-form-item>
        <el-form-item label="任务描述">
          <el-input type="textarea" v-model="taskForm.description" placeholder="请输入任务描述" :rows="3" />
        </el-form-item>
        <el-form-item label="截止时间">
          <el-date-picker
            v-model="taskForm.dueDate"
            type="datetime"
            placeholder="选择截止时间"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="任务状态">
          <el-select v-model="taskForm.status" placeholder="选择状态">
            <el-option label="待办" value="pending" />
            <el-option label="进行中" value="in_progress" />
            <el-option label="已完成" value="completed" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="createTask">创建任务</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      taskForm: {
        title: '',
        description: '',
        dueDate: null,
        status: 'pending'
      }
    }
  },
  methods: {
    createTask() {
      if (!this.taskForm.title) {
        this.$message.warning('请输入任务标题')
        return
      }
      
      const task = {
        title: this.taskForm.title,
        description: this.taskForm.description || '',
        dueDate: this.taskForm.dueDate ? this.taskForm.dueDate.toISOString() : null,
        status: this.taskForm.status
      }
      
      fetch('http://localhost:8081/api/tasks', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(task)
      })
      .then(response => response.json())
      .then(() => {
        this.$message.success('任务创建成功')
        this.resetForm()
      })
      .catch(error => {
        console.error('Error creating task:', error)
        this.$message.error('任务创建失败')
      })
    },
    resetForm() {
      this.taskForm = {
        title: '',
        description: '',
        dueDate: null,
        status: 'pending'
      }
    }
  }
}
</script>

<style scoped>
.ai-chat-container {
  padding: 20px;
}

.ai-chat-card {
  max-width: 800px;
  margin: 0 auto;
}

.chat-header {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e4e7ed;
}
</style>