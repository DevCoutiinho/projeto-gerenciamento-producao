<template>
  <div class="border border-[var(--color-border)] rounded-[var(--radius-lg)] overflow-hidden bg-[var(--color-bg-card)]">
    <div class="py-4 px-5 border-b border-[var(--color-border)]" v-if="searchable">
      <div class="relative max-w-80">
        <span class="absolute left-3 top-1/2 -translate-y-1/2 text-sm pointer-events-none">🔍</span>
        <input
          class="form-input pl-9"
          type="text"
          :placeholder="t('common.search')"
          v-model="searchQuery"
          id="data-table-search"
        />
      </div>
    </div>

    <div class="overflow-x-auto">
      <table class="w-full border-collapse" v-if="filteredRows.length > 0">
        <thead>
          <tr>
            <th
              v-for="col in columns"
              :key="col.key"
              class="text-left py-3.5 px-5 text-xs font-semibold uppercase tracking-wider text-[var(--color-text-dim)] bg-[var(--color-bg)] border-b border-[var(--color-border)] whitespace-nowrap"
            >
              {{ col.label }}
            </th>
            <th class="text-right py-3.5 px-5 text-xs font-semibold uppercase tracking-wider text-[var(--color-text-dim)] bg-[var(--color-bg)] border-b border-[var(--color-border)] whitespace-nowrap w-[100px]">
              {{ t('common.actions') }}
            </th>
          </tr>
        </thead>
        <tbody>
          <tr
            v-for="row in filteredRows"
            :key="row.id || row.code"
            class="transition-colors duration-150 hover:bg-indigo-500/[0.04]"
          >
            <td
              v-for="col in columns"
              :key="col.key"
              class="py-3.5 px-5 text-sm border-b border-[var(--color-border)] text-[var(--color-text)]"
            >
              <template v-if="col.format">
                {{ col.format(row[col.key]) }}
              </template>
              <template v-else>
                {{ row[col.key] }}
              </template>
            </td>
            <td class="py-3.5 px-5 text-sm border-b border-[var(--color-border)] text-[var(--color-text)] text-right whitespace-nowrap">
              <button class="btn-icon hover:text-[var(--color-primary-light)]" @click="$emit('edit', row)" :title="t('common.edit')">
                ✏️
              </button>
              <button class="btn-icon hover:text-[var(--color-danger-light)]" @click="$emit('delete', row)" :title="t('common.delete')">
                🗑️
              </button>
            </td>
          </tr>
        </tbody>
      </table>

      <div class="empty-state" v-else>
        <div class="empty-state-icon">📋</div>
        <p class="empty-state-text">{{ t('common.noData') }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const props = defineProps({
  columns: {
    type: Array,
    required: true,
  },
  rows: {
    type: Array,
    required: true,
  },
  searchable: {
    type: Boolean,
    default: true,
  },
  searchKeys: {
    type: Array,
    default: () => [],
  },
})

defineEmits(['edit', 'delete'])

const searchQuery = ref('')

const filteredRows = computed(() => {
  if (!searchQuery.value) return props.rows
  const query = searchQuery.value.toLowerCase()
  const keys = props.searchKeys.length > 0 ? props.searchKeys : props.columns.map((c) => c.key)
  return props.rows.filter((row) =>
    keys.some((key) => String(row[key] ?? '').toLowerCase().includes(query))
  )
})
</script>
