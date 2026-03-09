import { describe, it, expect, vi, beforeEach } from 'vitest'
import { rawMaterialService } from '../rawMaterialService'
import { api } from '../api'

vi.mock('../api', () => ({
  api: {
    get: vi.fn(),
    post: vi.fn(),
    put: vi.fn(),
    delete: vi.fn(),
  },
}))

describe('rawMaterialService', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('getAll calls GET /raw-materials', async () => {
    api.get.mockResolvedValue({ data: [] })
    await rawMaterialService.getAll()
    expect(api.get).toHaveBeenCalledWith('/raw-materials')
  })

  it('getById calls GET /raw-materials/:id', async () => {
    api.get.mockResolvedValue({ data: {} })
    await rawMaterialService.getById(1)
    expect(api.get).toHaveBeenCalledWith('/raw-materials/1')
  })

  it('create calls POST /raw-materials with data', async () => {
    const data = { code: 'RM-001', name: 'Flour', stockQuantity: 100 }
    api.post.mockResolvedValue({ data })
    await rawMaterialService.create(data)
    expect(api.post).toHaveBeenCalledWith('/raw-materials', data)
  })

  it('update calls PUT /raw-materials/:id with data', async () => {
    const data = { code: 'RM-001', name: 'Flour', stockQuantity: 200 }
    api.put.mockResolvedValue({ data })
    await rawMaterialService.update(1, data)
    expect(api.put).toHaveBeenCalledWith('/raw-materials/1', data)
  })

  it('remove calls DELETE /raw-materials/:id', async () => {
    api.delete.mockResolvedValue({})
    await rawMaterialService.remove(1)
    expect(api.delete).toHaveBeenCalledWith('/raw-materials/1')
  })
})
