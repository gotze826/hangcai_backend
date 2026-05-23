import request from '../utils/request'

export function getOrders() {
  return request.get('/admin/orders')
}

export function updateOrderStatus(id, status) {
  return request.put(`/admin/orders/${id}/status`, { status })
}
