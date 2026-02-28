import { createRouter, createWebHistory } from 'vue-router'
import Task from '../components/Task.vue'
import Mood from '../components/Mood.vue'
import Thought from '../components/Thought.vue'
import AIChat from '../components/AIChat.vue'

const routes = [
  {
    path: '/',
    redirect: '/task'
  },
  {
    path: '/task',
    name: 'Task',
    component: Task
  },
  {
    path: '/mood',
    name: 'Mood',
    component: Mood
  },
  {
    path: '/thought',
    name: 'Thought',
    component: Thought
  },
  {
    path: '/ai',
    name: 'AIChat',
    component: AIChat
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router