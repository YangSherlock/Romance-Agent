import axios from 'axios'

// 创建axios实例
const api = axios.create({
  baseURL: 'http://localhost:8123/api',
  timeout: 30000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器
api.interceptors.request.use(
  config => {
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
api.interceptors.response.use(
  response => {
    return response
  },
  error => {
    console.error('API Error:', error)
    return Promise.reject(error)
  }
)

// AI恋爱大师SSE接口
export const chatWithLoveAppSSE = (message, chatId) => {
  const url = `${api.defaults.baseURL}/ai/love_app/chat/sse?message=${encodeURIComponent(message)}&chatId=${chatId}`
  return new EventSource(url)
}

// AI超级智能体接口
export const chatWithManus = (message) => {
  const url = `${api.defaults.baseURL}/ai/manus/chat?message=${encodeURIComponent(message)}`
  return new EventSource(url)
}

export default api