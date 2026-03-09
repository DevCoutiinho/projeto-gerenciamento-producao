import { describe, it, expect, vi, beforeEach } from 'vitest'
import { productService } from '../productService'
import { api } from '../api'

vi.mock('../api', () => ({
  api: {
    get: vi.fn(),
    post: vi.fn(),
    put: vi.fn(),
    delete: vi.fn(),
  },
}))

describe('productService', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('getAll calls GET /products', async () => {
    api.get.mockResolvedValue({ data: [] })
    await productService.getAll()
    expect(api.get).toHaveBeenCalledWith('/products')
  })

  it('getById calls GET /products/:id', async () => {
    api.get.mockResolvedValue({ data: {} })
    await productService.getById(5)
    expect(api.get).toHaveBeenCalledWith('/products/5')
  })

  it('create sends POST /products with payload including composition', async () => {
    const data = {
      code: 'PROD-001',
      name: 'Bread',
      price: 5.5,
      composition: [{ rawMaterialId: 1, quantityNeeded: 200 }],
    }
    api.post.mockResolvedValue({ data })
    await productService.create(data)
    expect(api.post).toHaveBeenCalledWith('/products', data)
  })

  it('update sends PUT /products/:id with payload', async () => {
    const data = { code: 'PROD-001', name: 'Bread', price: 6.0, composition: [] }
    api.put.mockResolvedValue({ data })
    await productService.update(5, data)
    expect(api.put).toHaveBeenCalledWith('/products/5', data)
  })

  it('remove calls DELETE /products/:id', async () => {
    api.delete.mockResolvedValue({})
    await productService.remove(5)
    expect(api.delete).toHaveBeenCalledWith('/products/5')
  })
})
