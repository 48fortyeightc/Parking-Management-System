import axios from 'axios'

const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || 'http://localhost:8080/api',
  timeout: 10000
})

http.interceptors.response.use(
  (response) => {
    const payload = response.data
    if (payload && typeof payload.code !== 'undefined') {
      if (payload.code === 0) {
        return payload.data
      }
      return Promise.reject(new Error(payload.message || 'Request failed'))
    }
    return payload
  },
  (error) => Promise.reject(error)
)

export default http
