import request from '../utils/request'

export function getInvoices() {
  return request.get('/admin/invoices')
}

export function updateInvoiceStatus(id, status) {
  return request.put(`/admin/invoices/${id}/status`, { status })
}
