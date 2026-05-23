import request from '../utils/request'

export function getNewsList() {
  return request.get('/admin/news')
}

export function createNews(data) {
  return request.post('/admin/news', data)
}

export function updateNews(id, data) {
  return request.put(`/admin/news/${id}`, data)
}

export function deleteNews(id) {
  return request.delete(`/admin/news/${id}`)
}

export function getCategories() {
  return request.get('/news/categories')
}
