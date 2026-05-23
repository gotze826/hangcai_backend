import request from '../utils/request'

export function getUsers() {
  return request.get('/admin/users')
}
