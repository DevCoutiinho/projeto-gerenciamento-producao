import { api } from './api'

export const optimizationService = {
  calculate() {
    return api.get('/production/optimal-plan')
  },
}
