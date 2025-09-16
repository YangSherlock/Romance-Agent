import axios from 'axios'

// Create axios instance
const api = axios.create({
  baseURL: 'http://localhost:8123/api',
  timeout: 30000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// Request interceptor
api.interceptors.request.use(
  config => {
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// Response interceptor
api.interceptors.response.use(
  response => {
    return response
  },
  error => {
    console.error('API Error:', error)
    return Promise.reject(error)
  }
)

// AI Romance Master SSE API
export const chatWithLoveAppSSE = (message, chatId) => {
  const url = `${api.defaults.baseURL}/ai/love_app/chat/sse?message=${encodeURIComponent(message)}&chatId=${chatId}`
  return new EventSource(url)
}

// AI Super Agent API
export const chatWithManus = (message) => {
  const url = `${api.defaults.baseURL}/ai/manus/chat?message=${encodeURIComponent(message)}`
  return new EventSource(url)
}

export default api