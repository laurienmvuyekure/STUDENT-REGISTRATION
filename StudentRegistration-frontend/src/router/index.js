import { createRouter, createWebHistory } from 'vue-router'
import StudentList   from '../views/StudentList.vue'
import StudentForm   from '../views/StudentForm.vue'
import StudentDetail from '../views/StudentDetail.vue'

const routes = [
  {
    path: '/',
    name: 'StudentList',
    component: StudentList
  },
  {
    path: '/add',
    name: 'AddStudent',
    component: StudentForm
  },
  {
    path: '/edit/:id',
    name: 'EditStudent',
    component: StudentForm
  },
  {
    path: '/view/:id',
    name: 'ViewStudent',
    component: StudentDetail
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router