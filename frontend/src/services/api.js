import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080'
})

export const listBatches = () => api.get('/batches')
export const createBatch = (payload) => api.post('/batches', payload)
export const uploadBank = (batchId, payload) => api.post(`/batches/${batchId}/transactions/bank`, payload)
export const uploadPayment = (batchId, payload) => api.post(`/batches/${batchId}/transactions/payment`, payload)
export const uploadFile = (batchId, sourceType, file) => {
  const formData = new FormData()
  formData.append('sourceType', sourceType)
  formData.append('file', file)
  return api.post(`/batches/${batchId}/transactions/upload-file`, formData)
}
export const createRule = (batchId, payload) => api.post(`/batches/${batchId}/rules`, payload)
export const reconcile = (batchId) => api.post(`/batches/${batchId}/reconcile`)
export const getResults = (batchId) => api.get(`/batches/${batchId}/results`)
export const getSettlement = (batchId) => api.get(`/batches/${batchId}/settlement`)
