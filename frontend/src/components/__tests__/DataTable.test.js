import { describe, it, expect } from 'vitest'
import { mount } from '@vue/test-utils'
import DataTable from '../DataTable.vue'
import { createI18n } from 'vue-i18n'

const i18n = createI18n({
  legacy: false,
  locale: 'en-US',
  messages: {
    'en-US': {
      common: {
        search: 'Search...',
        actions: 'Actions',
        edit: 'Edit',
        delete: 'Delete',
        noData: 'No records found',
      },
    },
  },
})

const columns = [
  { key: 'code', label: 'Code' },
  { key: 'name', label: 'Name' },
]

const rows = [
  { id: 1, code: 'RM-001', name: 'Flour' },
  { id: 2, code: 'RM-002', name: 'Sugar' },
]

const mountComponent = (props = {}) => {
  return mount(DataTable, {
    props: { columns, rows, ...props },
    global: { plugins: [i18n] },
  })
}

describe('DataTable', () => {
  it('renders column headers', () => {
    const wrapper = mountComponent()
    const headers = wrapper.findAll('.table-th')
    expect(headers.length).toBe(3)
    expect(headers[0].text()).toBe('Code')
    expect(headers[1].text()).toBe('Name')
  })

  it('renders all rows', () => {
    const wrapper = mountComponent()
    const tableRows = wrapper.findAll('.table-row')
    expect(tableRows.length).toBe(2)
  })

  it('shows empty state when no rows', () => {
    const wrapper = mountComponent({ rows: [] })
    expect(wrapper.find('.empty-state').exists()).toBe(true)
  })

  it('emits edit event when edit button is clicked', async () => {
    const wrapper = mountComponent()
    const editBtn = wrapper.find('.action-edit')
    await editBtn.trigger('click')
    expect(wrapper.emitted('edit')).toBeTruthy()
    expect(wrapper.emitted('edit')[0][0]).toEqual(rows[0])
  })

  it('emits delete event when delete button is clicked', async () => {
    const wrapper = mountComponent()
    const deleteBtn = wrapper.find('.action-delete')
    await deleteBtn.trigger('click')
    expect(wrapper.emitted('delete')).toBeTruthy()
    expect(wrapper.emitted('delete')[0][0]).toEqual(rows[0])
  })

  it('filters rows based on search query', async () => {
    const wrapper = mountComponent({ searchKeys: ['name'] })
    const searchInput = wrapper.find('#data-table-search')
    await searchInput.setValue('Sugar')
    const tableRows = wrapper.findAll('.table-row')
    expect(tableRows.length).toBe(1)
    expect(tableRows[0].text()).toContain('Sugar')
  })
})
