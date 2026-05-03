import axios from 'axios'

const API_URL = 'http://localhost:8081/api/students'

export default {

  // GET all students
  getAllStudents() {
    return axios.get(API_URL)
  },

  // GET one student by ID
  getStudentById(id) {
    return axios.get(`${API_URL}/${id}`)
  },

  // POST create new student
  createStudent(student) {
    return axios.post(API_URL, student)
  },

  // PUT update existing student
  updateStudent(id, student) {
    return axios.put(`${API_URL}/${id}`, student)
  },

  // DELETE student
  deleteStudent(id) {
    return axios.delete(`${API_URL}/${id}`)
  },

  // GET search students by name
  searchStudents(keyword) {
    return axios.get(`${API_URL}/search?keyword=${keyword}`)
  }
}