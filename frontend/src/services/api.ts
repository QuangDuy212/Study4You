import axios from 'axios'
import type { User, Test, Attempt, Result } from '@/types'

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

export const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor to add auth token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

// Response interceptor for error handling
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

// Auth API
export const authApi = {
  login: async (email: string, password: string) => {
    const { data } = await api.post<{ user: User; accessToken: string }>('/auth/login', { email, password })
    return data
  },
  register: async (name: string, email: string, password: string) => {
    const { data } = await api.post<{ user: User; accessToken: string }>('/auth/register', { name, email, password })
    return data
  },
  getCurrentUser: async () => {
    const { data } = await api.get<User>('/auth/me')
    return data
  },
}

// Test API
export const testApi = {
  getTests: async () => {
    const { data } = await api.get<Test[]>('/tests')
    return data
  },
  getTestById: async (id: string) => {
    const { data } = await api.get<Test>(`/tests/${id}`)
    return data
  },
  createTest: async (test: Partial<Test>) => {
    const { data } = await api.post<Test>('/tests', test)
    return data
  },
  updateTest: async (id: string, test: Partial<Test>) => {
    const { data } = await api.put<Test>(`/tests/${id}`, test)
    return data
  },
  deleteTest: async (id: string) => {
    await api.delete(`/tests/${id}`)
  },
}

// Attempt API
export const attemptApi = {
  startAttempt: async (testId: string) => {
    const { data } = await api.post<Attempt>('/attempts', { testId })
    return data
  },
  saveAnswer: async (attemptId: string, questionId: string, answer: string | string[]) => {
    const { data } = await api.put(`/attempts/${attemptId}/answers`, { questionId, answer })
    return data
  },
  submitAttempt: async (attemptId: string) => {
    const { data } = await api.post<Result>(`/attempts/${attemptId}/submit`)
    return data
  },
  getAttemptsByUser: async (userId: string) => {
    const { data } = await api.get<Attempt[]>(`/users/${userId}/attempts`)
    return data
  },
}

// Result API
export const resultApi = {
  getResultById: async (id: string) => {
    const { data } = await api.get<Result>(`/results/${id}`)
    return data
  },
  getResultsByUser: async (userId: string) => {
    const { data } = await api.get<Result[]>(`/users/${userId}/results`)
    return data
  },
}
