<template>
  <div>
    <div class="form-header">
      <button @click="$router.back()" class="btn btn-secondary">← Back</button>
      <h2>{{ isEditMode ? 'Edit Student' : 'Add New Student' }}</h2>
    </div>

    <div class="card">
      <div v-if="message" :class="`alert alert-${messageType}`">{{ message }}</div>

      <form @submit.prevent="submitForm">
        <div class="form-row">
          <div class="form-group">
            <label>First Name *</label>
            <input v-model="form.firstName" type="text" placeholder="e.g. Alice" />
            <span v-if="errors.firstName" class="error">{{ errors.firstName }}</span>
          </div>
          <div class="form-group">
            <label>Last Name *</label>
            <input v-model="form.lastName" type="text" placeholder="e.g. Mugisha" />
            <span v-if="errors.lastName" class="error">{{ errors.lastName }}</span>
          </div>
        </div>

        <div class="form-row">
          <div class="form-group">
            <label>Email Address *</label>
            <input v-model="form.email" type="email" placeholder="e.g. alice@example.com" />
            <span v-if="errors.email" class="error">{{ errors.email }}</span>
          </div>
          <div class="form-group">
            <label>Age *</label>
            <input v-model.number="form.age" type="number" placeholder="e.g. 21" min="16" max="100" />
            <span v-if="errors.age" class="error">{{ errors.age }}</span>
          </div>
        </div>

        <div class="form-group">
          <label>Department *</label>
          <select v-model="form.department">
            <option value="">-- Select Department --</option>
            <option>Computer Science</option>
            <option>Information Technology</option>
            <option>Business Administration</option>
            <option>Accounting</option>
            <option>Engineering</option>
            <option>Medicine</option>
            <option>Law</option>
            <option>Education</option>
          </select>
          <span v-if="errors.department" class="error">{{ errors.department }}</span>
        </div>

        <div class="form-actions">
          <button type="button" @click="resetForm" class="btn btn-secondary">Reset</button>
          <button type="submit" :disabled="submitting" class="btn btn-primary">
            {{ submitting ? 'Saving...' : (isEditMode ? 'Update Student' : 'Save Student') }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import studentService from '../services/studentService'

const route  = useRoute()
const router = useRouter()

const isEditMode = computed(() => !!route.params.id)
const submitting = ref(false)
const message    = ref('')
const messageType = ref('success')
const errors     = ref({})

const form = ref({
  firstName:  '',
  lastName:   '',
  email:      '',
  age:        '',
  department: ''
})

// If edit mode, load existing student data
onMounted(async () => {
  if (isEditMode.value) {
    try {
      const res = await studentService.getStudentById(route.params.id)
      const s = res.data
      form.value = {
        firstName:  s.firstName,
        lastName:   s.lastName,
        email:      s.email,
        age:        s.age,
        department: s.department
      }
    } catch {
      showMessage('Failed to load student data.', 'danger')
    }
  }
})

// Client-side validation
function validate() {
  errors.value = {}
  if (!form.value.firstName.trim())
    errors.value.firstName = 'First name is required'
  else if (form.value.firstName.length < 2)
    errors.value.firstName = 'At least 2 characters'

  if (!form.value.lastName.trim())
    errors.value.lastName = 'Last name is required'

  if (!form.value.email.trim())
    errors.value.email = 'Email is required'
  else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.value.email))
    errors.value.email = 'Enter a valid email address'

  if (!form.value.age)
    errors.value.age = 'Age is required'
  else if (form.value.age < 16 || form.value.age > 100)
    errors.value.age = 'Age must be between 16 and 100'

  if (!form.value.department)
    errors.value.department = 'Please select a department'

  return Object.keys(errors.value).length === 0
}

async function submitForm() {
  if (!validate()) return
  submitting.value = true
  try {
    if (isEditMode.value) {
      await studentService.updateStudent(route.params.id, form.value)
      showMessage('Student updated successfully!', 'success')
    } else {
      await studentService.createStudent(form.value)
      showMessage('Student added successfully!', 'success')
      resetForm()
    }
    setTimeout(() => router.push('/'), 1500)
  } catch (err) {
    const serverMsg = err.response?.data?.error || 'Failed to save student.'
    showMessage(serverMsg, 'danger')
  } finally {
    submitting.value = false
  }
}

function resetForm() {
  form.value  = { firstName: '', lastName: '', email: '', age: '', department: '' }
  errors.value = {}
  message.value = ''
}

function showMessage(msg, type = 'success') {
  message.value = msg
  messageType.value = type
}
</script>

<style scoped>
.form-header {
  display: flex; align-items: center; gap: 16px; margin-bottom: 20px;
}
h2 { font-size: 22px; font-weight: 600; }

.form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.form-group { margin-bottom: 18px; display: flex; flex-direction: column; gap: 6px; }
.form-group label { font-size: 13px; font-weight: 600; color: #374151; }

.form-group input,
.form-group select {
  padding: 10px 12px;
  border: 1px solid #d1d5db;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.2s;
}
.form-group input:focus,
.form-group select:focus { border-color: #4f46e5; }

.error { color: #dc2626; font-size: 12px; }

.form-actions {
  display: flex; gap: 10px; justify-content: flex-end;
  padding-top: 16px; border-top: 1px solid #f3f4f6; margin-top: 8px;
}

@media (max-width: 600px) {
  .form-row { grid-template-columns: 1fr; }
}
</style>