import request from '../utils/request'

export function getServiceList() {
  return request.get('/admin/services')
}

export function createService(data) {
  return request.post('/admin/services', data)
}

export function updateService(id, data) {
  return request.put(`/admin/services/${id}`, data)
}

export function deleteService(id) {
  return request.delete(`/admin/services/${id}`)
}

export function getCategories() {
  return request.get('/mall/categories')
}
