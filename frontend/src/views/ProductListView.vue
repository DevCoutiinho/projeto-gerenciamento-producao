<template>
  <div class="max-w-[960px]">
    <div class="page-header">
      <div>
        <h1 class="page-title">{{ t('product.title') }}</h1>
        <p class="page-subtitle">{{ t('product.subtitle') }}</p>
      </div>
      <button class="btn btn-primary" @click="openCreateModal" id="btn-create-product">
        ＋ {{ t('common.create') }}
      </button>
    </div>

    <div v-if="loading" class="empty-state">
      <p class="empty-state-text">{{ t('common.loading') }}</p>
    </div>

    <DataTable
      v-else
      :columns="columns"
      :rows="products"
      :search-keys="['code', 'name']"
      @edit="openEditModal"
      @delete="openDeleteDialog"
    />

    <FormModal
      :visible="showModal"
      :title="isEditing ? t('product.editTitle') : t('product.createTitle')"
      :saving="saving"
      max-width="42rem"
      @close="closeModal"
      @save="handleSave"
    >
      <div class="grid grid-cols-2 gap-4">
        <div class="form-group">
          <label class="form-label">{{ t('product.code') }}</label>
          <input
            class="form-input"
            v-model="form.code"
            :placeholder="t('product.codePlaceholder')"
            id="input-product-code"
          />
        </div>
        <div class="form-group">
          <label class="form-label">{{ t('product.name') }}</label>
          <input
            class="form-input"
            v-model="form.name"
            :placeholder="t('product.namePlaceholder')"
            id="input-product-name"
          />
        </div>
      </div>

      <div class="form-group">
        <label class="form-label">{{ t('product.amount') }}</label>
        <input
          class="form-input"
          type="number"
          min="0"
          step="0.01"
          v-model.number="form.amount"
          :placeholder="t('product.amountPlaceholder')"
          id="input-product-amount"
        />
      </div>

      <div class="border border-[var(--color-border)] rounded-[var(--radius-md)] p-4 bg-[var(--color-bg)]">
        <div class="flex items-center justify-between mb-3">
          <label class="form-label !font-semibold !text-sm !text-[var(--color-text)]">{{ t('product.composition') }}</label>
          <button
            class="btn btn-secondary py-1.5 px-3.5 text-[0.8125rem]"
            type="button"
            @click="addCompositionItem"
            id="btn-add-ingredient"
          >
            ＋ {{ t('product.addIngredient') }}
          </button>
        </div>

        <div v-if="form.composition.length === 0" class="text-center py-6 text-[var(--color-text-dim)] text-sm border border-dashed border-[var(--color-border)] rounded-[var(--radius-md)]">
          <p>{{ t('product.noComposition') }}</p>
        </div>

        <div
          v-for="(item, index) in form.composition"
          :key="index"
          class="flex items-end gap-3 mb-2"
        >
          <div class="form-group flex-[2]">
            <select
              class="form-select"
              v-model="item.rawMaterialId"
              :id="'composition-material-' + index"
            >
              <option value="" disabled>{{ t('product.selectRawMaterial') }}</option>
              <option
                v-for="rm in rawMaterials"
                :key="rm.id"
                :value="rm.id"
              >
                {{ rm.name }} ({{ rm.code }})
              </option>
            </select>
          </div>
          <div class="form-group flex-1">
            <input
              class="form-input"
              type="number"
              min="0"
              step="0.01"
              v-model.number="item.quantity"
              :placeholder="t('product.quantityPlaceholder')"
              :id="'composition-qty-' + index"
            />
          </div>
          <button
            class="btn-icon shrink-0 mb-1 hover:text-[var(--color-danger-light)]"
            type="button"
            @click="removeCompositionItem(index)"
            :title="t('product.removeIngredient')"
          >
            🗑️
          </button>
        </div>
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
import { productService } from '../services/productService'
import { rawMaterialService } from '../services/rawMaterialService'

const { t } = useI18n()

const products = ref([])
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
  amount: 0,
  composition: [],
})

const columns = computed(() => [
  { key: 'code', label: t('product.code') },
  { key: 'name', label: t('product.name') },
  {
    key: 'amount',
    label: t('product.amount'),
    format: (val) =>
      new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' }).format(val),
  },
])

const fetchData = async () => {
  loading.value = true
  try {
    const [prodRes, rmRes] = await Promise.all([
      productService.getAll(),
      rawMaterialService.getAll(),
    ])
    products.value = prodRes.data.data
    rawMaterials.value = rmRes.data.data
  } catch {
    showToast(t('common.error'), 'error')
  } finally {
    loading.value = false
  }
}

onMounted(fetchData)

const addCompositionItem = () => {
  form.value.composition.push({ rawMaterialId: '', quantity: 0 })
}

const removeCompositionItem = (index) => {
  form.value.composition.splice(index, 1)
}

const resetForm = () => {
  form.value = { code: '', name: '', amount: 0, composition: [] }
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
    amount: item.amount,
    composition: item.compositionList
      ? item.compositionList.map((c) => ({
          rawMaterialId: c.rawMaterialId,
          quantity: c.requiredQuantity,
        }))
      : [],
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
      await productService.update(selectedItem.value.id, form.value)
    } else {
      console.log(form.value)
      await productService.create(form.value)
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
    await productService.remove(selectedItem.value.id)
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
