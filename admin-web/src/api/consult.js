import request from '../utils/request'

export function getConsults() {
  return request.get('/admin/consult-bookings')
}

export function updateConsultStatus(id, status) {
  return request.put(`/admin/consult-bookings/${id}/status`, { status })
}
