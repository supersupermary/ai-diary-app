<template>
  <div class="mood-container">
    <h2>心情记录</h2>
    
    <!-- 心情记录表单 -->
    <el-card class="mood-form-card">
      <h3>记录心情</h3>
      <el-form :model="moodForm" label-width="80px">
        <el-form-item label="心情内容">
          <el-input
            type="textarea"
            v-model="moodForm.content"
            placeholder="写下你的心情..."
            :rows="5"
          />
        </el-form-item>
        <el-form-item label="情绪标签">
          <el-select v-model="moodForm.emotionTag" placeholder="选择情绪标签">
            <el-option label="开心" value="开心" />
            <el-option label="难过" value="难过" />
            <el-option label="焦虑" value="焦虑" />
            <el-option label="愤怒" value="愤怒" />
            <el-option label="平静" value="平静" />
            <el-option label="兴奋" value="兴奋" />
            <el-option label="疲惫" value="疲惫" />
            <el-option label="满足" value="满足" />
          </el-select>
        </el-form-item>
        <el-form-item label="建议">
          <el-input
            type="textarea"
            v-model="moodForm.suggestion"
            placeholder="给自己一些建议..."
            :rows="3"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="saveMood">保存记录</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 心情记录列表 -->
    <h3 style="margin-top: 30px">历史记录</h3>
    <el-table :data="moods" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="content" label="内容" show-overflow-tooltip />
      <el-table-column prop="emotionTag" label="情绪标签">
        <template #default="scope">
          <el-tag type="success">{{ scope.row.emotionTag }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="suggestion" label="建议" show-overflow-tooltip />
      <el-table-column prop="createdAt" label="创建时间">
        <template #default="scope">
          {{ formatDate(scope.row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button size="small" type="danger" @click="deleteMood(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
export default {
  data() {
    return {
      moodForm: {
        content: '',
        emotionTag: '',
        suggestion: ''
      },
      moods: []
    }
  },
  mounted() {
    this.fetchMoods()
  },
  methods: {
    fetchMoods() {
      fetch('http://localhost:8081/api/moods')
        .then(response => response.json())
        .then(data => {
          this.moods = data
        })
        .catch(error => {
          console.error('Error fetching moods:', error)
        })
    },
    saveMood() {
      if (!this.moodForm.content) {
        this.$message.warning('请输入心情内容')
        return
      }
      
      fetch('http://localhost:8081/api/moods', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(this.moodForm)
      })
      .then(response => response.json())
      .then(() => {
        this.$message.success('保存成功')
        this.resetForm()
        this.fetchMoods()
      })
      .catch(error => {
        console.error('Error saving mood:', error)
      })
    },
    deleteMood(id) {
      this.$confirm('确定要删除这个心情记录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        fetch(`http://localhost:8081/api/moods/${id}`, {
          method: 'DELETE'
        })
        .then(() => {
          this.fetchMoods()
        })
        .catch(error => {
          console.error('Error deleting mood:', error)
        })
      })
    },
    resetForm() {
      this.moodForm = {
        content: '',
        emotionTag: '',
        suggestion: ''
      }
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
.mood-container {
  padding: 20px;
}

.mood-form-card {
  margin-bottom: 30px;
}
</style>