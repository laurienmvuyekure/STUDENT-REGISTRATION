<template>
  <div>
    <div class="detail-header">
      <button @click="$router.back()" class="btn btn-secondary">← Back</button>
      <h2>Student Details</h2>
    </div>

    <div v-if="loading" class="card" style="text-align:center; padding:40px;">Loading...</div>

    <div v-else-if="student" class="card">
      <div class="avatar-section">
        <div class="avatar">{{ initials }}</div>
        <div>
          <h3>{{ student.firstName }} {{ student.lastName }}</h3>
          <span class="dept-badge">{{ student.department }}</span>
        </div>
      </div>

      <div class="info-grid">
        <div class="info-item">
          <span class="info-label">Student ID</span>
          <span class="info-value">#{{ student.id }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">Email</span>
          <span class="info-value">{{ student.email }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">Age</span>
          <span class="info-value">{{ student.age }} years</span>
        </div>
        <div class="info-item">
          <span class="info-label">Department</span>
          <span class="info-value">{{ student.department }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">Registered</span>
          <span class="info-value">{{ formatDate(student.createdAt) }}</span>
        </div>
      </div>

      <div class="detail-actions">
        <RouterLink :to="`/edit/${student.id}`" class="btn btn-warning">Edit Student</RouterLink>
        <RouterLink to="/" class="btn btn-secondary">Back to List</RouterLink>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import studentService from '../services/studentService'

const route   = useRoute()
const student = ref(null)
const loading = ref(true)

onMounted(async () => {
  try {
    const res = await studentService.getStudentById(route.params.id)
    student.value = res.data
  } catch {
    student.value = null
  } finally {
    loading.value = false
  }
})

const initials = computed(() => {
  if (!student.value) return ''
  return (student.value.firstName[0] + student.value.lastName[0]).toUpperCase()
})

function formatDate(dateStr) {
  if (!dateStr) return 'N/A'
  return new Date(dateStr).toLocaleDateString('en-US', {
    year: 'numeric', month: 'long', day: 'numeric'
  })
}
</script>

<style scoped>
.detail-header {
  display: flex; align-items: center; gap: 16px; margin-bottom: 20px;
}
h2 { font-size: 22px; font-weight: 600; }

.avatar-section {
  display: flex; align-items: center; gap: 20px;
  padding-bottom: 24px; margin-bottom: 24px;
  border-bottom: 1px solid #f3f4f6;
}
.avatar {
  width: 72px; height: 72px;
  background: #4f46e5; color: white;
  border-radius: 50%; display: flex;
  align-items: center; justify-content: center;
  font-size: 26px; font-weight: 700;
}
h3 { font-size: 20px; font-weight: 600; margin-bottom: 6px; }
.dept-badge {
  background: #ede9fe; color: #5b21b6;
  padding: 3px 12px; border-radius: 999px;
  font-size: 12px; font-weight: 500;
}

.info-grid {
  display: grid; grid-template-columns: 1fr 1fr;
  gap: 20px; margin-bottom: 28px;
}
.info-item { display: flex; flex-direction: column; gap: 4px; }
.info-label { font-size: 11px; text-transform: uppercase; letter-spacing: 0.5px; color: #9ca3af; font-weight: 600; }
.info-value { font-size: 15px; color: #111827; font-weight: 500; }

.detail-actions { display: flex; gap: 10px; }
</style>
