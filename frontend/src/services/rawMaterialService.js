import { api } from './api'

const BASE_PATH = '/rawMaterial'

export const rawMaterialService = {
  getAll() {
    return api.get(BASE_PATH)
  },

  getById(id) {
    return api.get(`${BASE_PATH}/${id}`)
  },

  create(data) {
    return api.post(BASE_PATH, data)
  },

  update(id, data) {
    return api.put(`${BASE_PATH}/${id}`, data)
  },

  remove(id) {
    return api.delete(`${BASE_PATH}/${id}`)
  },
}
