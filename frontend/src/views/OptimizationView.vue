<template>
  <div class="max-w-[960px]">
    <div class="page-header">
      <div>
        <h1 class="page-title">{{ t('optimization.title') }}</h1>
        <p class="page-subtitle">{{ t('optimization.subtitle') }}</p>
      </div>
    </div>

    <div class="flex justify-center mb-8">
      <button
        class="btn btn-success py-3.5 px-10 text-base font-semibold rounded-[var(--radius-lg)]"
        :disabled="calculating"
        @click="handleCalculate"
        id="btn-calculate"
      >
        <span v-if="calculating" class="inline-block w-[18px] h-[18px] border-[2.5px] border-white/30 border-t-white rounded-full animate-spin"></span>
        <span class="text-xl" v-else>🚀</span>
        {{ calculating ? t('optimization.calculating') : t('optimization.calculate') }}
      </button>
    </div>

    <Transition name="fade">
      <div v-if="result" class="animate-slide-up">
        <div class="text-center p-8 mb-6 rounded-[var(--radius-xl)] bg-gradient-to-br from-emerald-500/10 to-sky-500/[0.08] border border-emerald-500/20 shadow-[0_4px_24px_rgba(16,185,129,0.08)]">
          <div class="text-sm font-semibold uppercase tracking-wider text-[var(--color-success-light)] mb-2">{{ t('optimization.totalSalesValue') }}</div>
          <div class="text-5xl font-extrabold tracking-tight bg-gradient-to-br from-[var(--color-success-light)] to-[var(--color-secondary-light)] bg-clip-text text-transparent">
            {{ formatCurrency(result.totalEstimatedSales) }}
          </div>
        </div>

        <div class="card overflow-hidden" v-if="result.items && result.items.length > 0">
          <div class="card-header">
            <h2 class="card-title">{{ t('optimization.productionPlan') }}</h2>
            <span class="badge badge-success">
              {{ result.items.length }} {{ result.items.length === 1 ? 'produto' : 'produtos' }}
            </span>
          </div>

          <div class="overflow-x-auto">
            <table class="w-full border-collapse">
              <thead>
                <tr>
                  <th class="text-left py-3.5 px-5 text-xs font-semibold uppercase tracking-wider text-[var(--color-text-dim)] bg-[var(--color-bg)] border-b border-[var(--color-border)] whitespace-nowrap">{{ t('optimization.productName') }}</th>
                  <th class="text-center py-3.5 px-5 text-xs font-semibold uppercase tracking-wider text-[var(--color-text-dim)] bg-[var(--color-bg)] border-b border-[var(--color-border)] whitespace-nowrap">{{ t('optimization.quantityToProduce') }}</th>
                  <th class="text-right py-3.5 px-5 text-xs font-semibold uppercase tracking-wider text-[var(--color-text-dim)] bg-[var(--color-bg)] border-b border-[var(--color-border)] whitespace-nowrap">{{ t('optimization.totalSalesValue') }}</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(item, index) in result.items" :key="item.productId" class="transition-colors duration-150 hover:bg-indigo-500/[0.04]">
                  <td class="py-3.5 px-5 text-sm border-b border-[var(--color-border)] text-[var(--color-text)]">
                    <span class="font-medium">{{ item.productName }}</span>
                  </td>
                  <td class="py-3.5 px-5 text-sm border-b border-[var(--color-border)] text-[var(--color-text)] text-center">
                    <span class="badge badge-primary">{{ item.quantityToProduce }}</span>
                  </td>
                  <td class="py-3.5 px-5 text-sm border-b border-[var(--color-border)] text-[var(--color-text)] text-right">
                    <span class="font-semibold text-[var(--color-success-light)]">
                      {{ formatCurrency(item.totalSalesValue) }}
                    </span>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <div v-else class="max-w-[500px] mx-auto card">
          <div class="empty-state">
            <div class="empty-state-icon">📦</div>
            <p class="empty-state-text">{{ t('optimization.emptyResult') }}</p>
          </div>
        </div>
      </div>
    </Transition>

    <div v-if="!result && !calculating" class="max-w-[500px] mx-auto card">
      <div class="empty-state">
        <div class="empty-state-icon">📊</div>
        <p class="empty-state-text">{{ t('optimization.noResult') }}</p>
      </div>
    </div>

    <Transition name="fade">
      <div v-if="toast.show" class="fixed bottom-8 right-8 py-3.5 px-6 rounded-[var(--radius-md)] text-sm font-medium z-[100] shadow-[var(--shadow-lg)] bg-[var(--color-danger)] text-white">
        {{ toast.message }}
      </div>
    </Transition>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { optimizationService } from '../services/optimizationService'

const { t } = useI18n()

const result = ref(null)
const calculating = ref(false)
const toast = ref({ show: false, message: '' })

const formatCurrency = (value) => {
  return new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' }).format(value)
}

const handleCalculate = async () => {
  calculating.value = true
  result.value = null
  try {
    const response = await optimizationService.calculate()
    result.value = response.data.data
  } catch {
    toast.value = { show: true, message: t('common.error') }
    setTimeout(() => {
      toast.value.show = false
    }, 3000)
  } finally {
    calculating.value = false
  }
}
</script>

<style scoped>
@keyframes slide-up {
  from { opacity: 0; transform: translateY(16px); }
  to { opacity: 1; transform: translateY(0); }
}
.animate-slide-up {
  animation: slide-up 0.4s ease-out;
}
</style>
