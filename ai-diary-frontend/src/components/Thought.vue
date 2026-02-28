<template>
  <div class="thought-container">
    <h2>思路感悟</h2>
    
    <!-- 思路感悟表单 -->
    <el-card class="thought-form-card">
      <h3>记录感悟</h3>
      <el-form :model="thoughtForm" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="thoughtForm.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input
            type="textarea"
            v-model="thoughtForm.content"
            placeholder="写下你的思路和感悟..."
            :rows="8"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="saveThought">保存</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 思路感悟列表 -->
    <h3 style="margin-top: 30px">历史感悟</h3>
    <el-table :data="thoughts" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="content" label="内容" show-overflow-tooltip />
      <el-table-column prop="createdAt" label="创建时间">
        <template #default="scope">
          {{ formatDate(scope.row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="editThought(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteThought(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑感悟' : '新建感悟'"
      width="600px"
    >
      <el-form :model="thoughtForm" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="thoughtForm.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input
            type="textarea"
            v-model="thoughtForm.content"
            placeholder="写下你的思路和感悟..."
            :rows="8"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveThought">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data() {
    return {
      thoughtForm: {
        id: null,
        title: '',
        content: ''
      },
      thoughts: [],
      dialogVisible: false,
      isEdit: false
    }
  },
  mounted() {
    this.fetchThoughts()
  },
  methods: {
    fetchThoughts() {
      fetch('http://localhost:8081/api/thoughts')
        .then(response => response.json())
        .then(data => {
          this.thoughts = data
        })
        .catch(error => {
          console.error('Error fetching thoughts:', error)
        })
    },
    editThought(thought) {
      this.isEdit = true
      this.thoughtForm = {
        id: thought.id,
        title: thought.title,
        content: thought.content
      }
      this.dialogVisible = true
    },
    saveThought() {
      if (!this.thoughtForm.title || !this.thoughtForm.content) {
        this.$message.warning('请填写完整信息')
        return
      }
      
      const url = this.isEdit 
        ? `http://localhost:8081/api/thoughts/${this.thoughtForm.id}`
        : 'http://localhost:8081/api/thoughts'
      
      const method = this.isEdit ? 'PUT' : 'POST'
      
      fetch(url, {
        method: method,
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(this.thoughtForm)
      })
      .then(response => response.json())
      .then(() => {
        this.$message.success('保存成功')
        this.resetForm()
        this.fetchThoughts()
      })
      .catch(error => {
        console.error('Error saving thought:', error)
      })
    },
    deleteThought(id) {
      this.$confirm('确定要删除这个感悟吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        fetch(`http://localhost:8081/api/thoughts/${id}`, {
          method: 'DELETE'
        })
        .then(() => {
          this.fetchThoughts()
        })
        .catch(error => {
          console.error('Error deleting thought:', error)
        })
      })
    },
    resetForm() {
      this.thoughtForm = {
        id: null,
        title: '',
        content: ''
      }
      this.dialogVisible = false
      this.isEdit = false
    },
    formatDate(dateString) {
      if (!dateString) return ''
      const date = new Date(dateString)
      return date.toLocaleString()
    }
  }
}
</script>

<style scoped>
.thought-container {
  padding: 20px;
}

.thought-form-card {
  margin-bottom: 30px;
}

.dialog-footer {
  text-align: right;
}
</style>