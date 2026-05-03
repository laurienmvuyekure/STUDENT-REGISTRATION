<template>
  <div>
    <!-- Header row -->
    <div class="list-header">
      <h2>All Students <span class="count-badge">{{ students.length }}</span></h2>
      <RouterLink to="/add" class="btn btn-primary">+ Add Student</RouterLink>
    </div>

    <!-- Alert messages -->
    <div v-if="message" :class="`alert alert-${messageType}`">{{ message }}</div>

    <!-- Search bar -->
    <div class="card" style="margin-bottom: 16px;">
      <input
        v-model="searchKeyword"
        @input="onSearch"
        type="text"
        placeholder="Search students by name..."
        class="search-input"
      />
    </div>

    <!-- Loading state -->
    <div v-if="loading" class="card" style="text-align:center; padding: 40px;">
      Loading students...
    </div>

    <!-- Empty state -->
    <div v-else-if="students.length === 0" class="card" style="text-align:center; padding: 40px;">
      <p style="color:#6b7280; margin-bottom:16px;">No students found.</p>
      <RouterLink to="/add" class="btn btn-primary">Add your first student</RouterLink>
    </div>

    <!-- Students table -->
    <div v-else class="card">
      <table class="table">
        <thead>
          <tr>
            <th>#</th>
            <th>Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Department</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(student, index) in students" :key="student.id">
            <td>{{ index + 1 }}</td>
            <td>{{ student.firstName }} {{ student.lastName }}</td>
            <td>{{ student.email }}</td>
            <td>{{ student.age }}</td>
            <td><span class="dept-badge">{{ student.department }}</span></td>
            <td class="actions-cell">
              <RouterLink :to="`/view/${student.id}`" class="btn btn-info btn-sm">View</RouterLink>
              <RouterLink :to="`/edit/${student.id}`" class="btn btn-warning btn-sm">Edit</RouterLink>
              <button @click="confirmDelete(student)" class="btn btn-danger btn-sm">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Delete confirmation dialog -->
    <div v-if="showDialog" class="dialog-overlay">
      <div class="dialog-box">
        <h3>Confirm Delete</h3>
        <p>Are you sure you want to delete <strong>{{ studentToDelete?.firstName }} {{ studentToDelete?.lastName }}</strong>?</p>
        <p style="color:#dc2626; font-size:13px;">This action cannot be undone.</p>
        <div class="dialog-actions">
          <button @click="showDialog = false" class="btn btn-secondary">Cancel</button>
          <button @click="deleteStudent" class="btn btn-danger">Yes, Delete</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentService from '../services/studentService'

const students       = ref([])
const loading        = ref(false)
const message        = ref('')
const messageType    = ref('success')
const searchKeyword  = ref('')
const showDialog     = ref(false)
const studentToDelete = ref(null)

// Load all students on mount
onMounted(() => fetchStudents())

async function fetchStudents() {
  loading.value = true
  try {
    const res = await studentService.getAllStudents()
    students.value = res.data
  } catch {
    showMessage('Failed to load students.', 'danger')
  } finally {
    loading.value = false
  }
}

// Search with debounce
let searchTimer = null
function onSearch() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(async () => {
    if (searchKeyword.value.trim() === '') {
      fetchStudents()
    } else {
      try {
        const res = await studentService.searchStudents(searchKeyword.value)
        students.value = res.data
      } catch {
        showMessage('Search failed.', 'danger')
      }
    }
  }, 400)
}

// Delete flow
function confirmDelete(student) {
  studentToDelete.value = student
  showDialog.value = true
}

async function deleteStudent() {
  try {
    await studentService.deleteStudent(studentToDelete.value.id)
    showDialog.value = false
    showMessage(`${studentToDelete.value.firstName} deleted successfully.`, 'success')
    fetchStudents()
  } catch {
    showMessage('Failed to delete student.', 'danger')
  }
}

function showMessage(msg, type = 'success') {
  message.value = msg
  messageType.value = type
  setTimeout(() => { message.value = '' }, 4000)
}
</script>

<style scoped>
.list-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}
h2 { font-size: 22px; font-weight: 600; display: flex; align-items: center; gap: 10px; }
.count-badge {
  background: #e0e7ff; color: #4f46e5;
  font-size: 13px; padding: 2px 10px;
  border-radius: 999px; font-weight: 600;
}
.search-input {
  width: 100%; padding: 10px 14px;
  border: 1px solid #d1d5db; border-radius: 6px;
  font-size: 14px; outline: none;
}
.search-input:focus { border-color: #4f46e5; }

.table { width: 100%; border-collapse: collapse; font-size: 14px; }
.table th {
  background: #f9fafb; text-align: left;
  padding: 10px 14px; color: #6b7280;
  font-weight: 600; font-size: 12px;
  text-transform: uppercase; letter-spacing: 0.5px;
  border-bottom: 1px solid #e5e7eb;
}
.table td { padding: 12px 14px; border-bottom: 1px solid #f3f4f6; }
.table tr:last-child td { border-bottom: none; }
.table tr:hover td { background: #fafafa; }

.dept-badge {
  background: #ede9fe; color: #5b21b6;
  padding: 3px 10px; border-radius: 999px;
  font-size: 12px; font-weight: 500;
}
.actions-cell { display: flex; gap: 6px; }
.btn-sm { padding: 5px 10px; font-size: 12px; }

/* Delete dialog */
.dialog-overlay {
  position: fixed; inset: 0;
  background: rgba(0,0,0,0.45);
  display: flex; align-items: center; justify-content: center;
  z-index: 100;
}
.dialog-box {
  background: white; border-radius: 12px;
  padding: 28px; max-width: 420px; width: 90%;
  box-shadow: 0 8px 30px rgba(0,0,0,0.2);
}
.dialog-box h3 { margin-bottom: 12px; font-size: 18px; }
.dialog-box p  { margin-bottom: 8px; font-size: 14px; color: #374151; }
.dialog-actions { display: flex; gap: 10px; margin-top: 20px; justify-content: flex-end; }
</style>