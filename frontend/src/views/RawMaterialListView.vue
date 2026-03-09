<template>
  <div class="max-w-[960px]">
    <div class="page-header">
      <div>
        <h1 class="page-title">{{ t('rawMaterial.title') }}</h1>
        <p class="page-subtitle">{{ t('rawMaterial.subtitle') }}</p>
      </div>
      <button class="btn btn-primary" @click="openCreateModal" id="btn-create-raw-material">
        ＋ {{ t('common.create') }}
      </button>
    </div>

    <div v-if="loading" class="empty-state">
      <p class="empty-state-text">{{ t('common.loading') }}</p>
    </div>
    <DataTable
      v-else
      :columns="columns"
      :rows="rawMaterials.data"
      :search-keys="['code', 'name']"
      @edit="openEditModal"
      @delete="openDeleteDialog"
    />

    <FormModal
      :visible="showModal"
      :title="isEditing ? t('rawMaterial.editTitle') : t('rawMaterial.createTitle')"
      :saving="saving"
      @close="closeModal"
      @save="handleSave"
    >
      <div class="form-group">
        <label class="form-label">{{ t('rawMaterial.code') }}</label>
        <input
          class="form-input"
          v-model="form.code"
          :placeholder="t('rawMaterial.codePlaceholder')"
          id="input-raw-material-code"
        />
      </div>
      <div class="form-group">
        <label class="form-label">{{ t('rawMaterial.name') }}</label>
        <input
          class="form-input"
          v-model="form.name"
          :placeholder="t('rawMaterial.namePlaceholder')"
          id="input-raw-material-name"
        />
      </div>
      <div class="form-group">
        <label class="form-label">{{ t('rawMaterial.stockQuantity') }}</label>
        <input
          class="form-input"
          type="number"
          min="0"
          v-model.number="form.stockQuantity"
          :placeholder="t('rawMaterial.stockPlaceholder')"
          id="input-raw-material-stock"
        />
      </div>
      <div class="form-group">
        <label class="form-label">{{ t('rawMaterial.unitOfMeasure') }}</label>
        <input
          class="form-input"
          v-model="form.unitOfMeasure"
          :placeholder="t('rawMaterial.unitOfMeasurePlaceholder')"
          id="input-raw-material-unit-of-measure"
        />
      </div>
    </FormModal>

    <ConfirmDialog
      :visible="showDeleteDialog"
      @confirm="handleDelete"
      @cancel="showDeleteDialog = false"
    />

    <Transition name="fade">
      <div
        v-if="toast.show"
        class="fixed bottom-8 right-8 py-3.5 px-6 rounded-[var(--radius-md)] text-sm font-medium z-[100] shadow-[var(--shadow-lg)] animate-slide-up text-white"
        :class="toast.type === 'success' ? 'bg-[var(--color-success)]' : 'bg-[var(--color-danger)]'"
      >
        {{ toast.message }}
      </div>
    </Transition>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import DataTable from '../components/DataTable.vue'
import FormModal from '../components/FormModal.vue'
import ConfirmDialog from '../components/ConfirmDialog.vue'
import { rawMaterialService } from '../services/rawMaterialService'

const { t } = useI18n()

const rawMaterials = ref([])
const loading = ref(true)
const showModal = ref(false)
const showDeleteDialog = ref(false)
const saving = ref(false)
const isEditing = ref(false)
const selectedItem = ref(null)
const toast = ref({ show: false, message: '', type: 'success' })

const form = ref({
  code: '',
  name: '',
  stockQuantity: 0,
  unitOfMeasure: '',
})

const columns = computed(() => [
  { key: 'code', label: t('rawMaterial.code') },
  { key: 'name', label: t('rawMaterial.name') },
  { key: 'stockQuantity', label: t('rawMaterial.stockQuantity') },
  { key: 'unitOfMeasure', label: t('rawMaterial.unitOfMeasure') },
])

const fetchData = async () => {
  loading.value = true
  try {
    const response = await rawMaterialService.getAll()
    rawMaterials.value = response.data
  } catch {
    showToast(t('common.error'), 'error')
  } finally {
    loading.value = false
  }
}

onMounted(fetchData)

const resetForm = () => {
  form.value = { code: '', name: '', stockQuantity: 0, unitOfMeasure: '' }
}

const openCreateModal = () => {
  isEditing.value = false
  resetForm()
  showModal.value = true
}

const openEditModal = (item) => {
  isEditing.value = true
  selectedItem.value = item
  form.value = {
    code: item.code,
    name: item.name,
    stockQuantity: item.stockQuantity,
    unitOfMeasure: item.unitOfMeasure,
  }
  showModal.value = true
}

const closeModal = () => {
  showModal.value = false
  selectedItem.value = null
}

const handleSave = async () => {
  saving.value = true
  try {
    if (isEditing.value) {
      await rawMaterialService.update(selectedItem.value.id, form.value)
    } else {
      await rawMaterialService.create(form.value)
    }
    showToast(t('common.success'), 'success')
    closeModal()
    await fetchData()
  } catch {
    showToast(t('common.error'), 'error')
  } finally {
    saving.value = false
  }
}

const openDeleteDialog = (item) => {
  selectedItem.value = item
  showDeleteDialog.value = true
}

const handleDelete = async () => {
  try {
    await rawMaterialService.remove(selectedItem.value.id)
    showToast(t('common.success'), 'success')
    showDeleteDialog.value = false
    await fetchData()
  } catch {
    showToast(t('common.error'), 'error')
  }
}

const showToast = (message, type = 'success') => {
  toast.value = { show: true, message, type }
  setTimeout(() => {
    toast.value.show = false
  }, 3000)
}
</script>

<style scoped>
@keyframes slide-up {
  from { opacity: 0; transform: translateY(16px); }
  to { opacity: 1; transform: translateY(0); }
}
.animate-slide-up {
  animation: slide-up 0.3s ease-out;
}
</style>
