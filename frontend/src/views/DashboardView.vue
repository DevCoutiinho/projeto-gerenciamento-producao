<template>
  <div class="max-w-[900px]">
    <div class="page-header">
      <div>
        <h1 class="page-title">{{ t('dashboard.title') }}</h1>
        <p class="page-subtitle">{{ t('dashboard.subtitle') }}</p>
      </div>
    </div>

    <div class="grid grid-cols-[repeat(auto-fit,minmax(220px,1fr))] gap-5 mb-8">
      <div class="flex items-center gap-5 p-6 rounded-[var(--radius-lg)] border border-[var(--color-border)] bg-[var(--color-bg-card)] shadow-[var(--shadow-md)] transition-all duration-[250ms] ease-[cubic-bezier(0.4,0,0.2,1)] hover:-translate-y-0.5 hover:shadow-[var(--shadow-lg)] border-l-4 border-l-[var(--color-primary)]">
        <div class="text-[2.5rem] shrink-0">🧱</div>
        <div class="flex flex-col">
          <span class="text-[2rem] font-extrabold tracking-tight leading-tight">{{ rawMaterialCount }}</span>
          <span class="text-[0.8125rem] text-[var(--color-text-muted)] font-medium">{{ t('dashboard.totalRawMaterials') }}</span>
        </div>
      </div>

      <div class="flex items-center gap-5 p-6 rounded-[var(--radius-lg)] border border-[var(--color-border)] bg-[var(--color-bg-card)] shadow-[var(--shadow-md)] transition-all duration-[250ms] ease-[cubic-bezier(0.4,0,0.2,1)] hover:-translate-y-0.5 hover:shadow-[var(--shadow-lg)] border-l-4 border-l-[var(--color-secondary)]">
        <div class="text-[2.5rem] shrink-0">📦</div>
        <div class="flex flex-col">
          <span class="text-[2rem] font-extrabold tracking-tight leading-tight">{{ productCount }}</span>
          <span class="text-[0.8125rem] text-[var(--color-text-muted)] font-medium">{{ t('dashboard.totalProducts') }}</span>
        </div>
      </div>
    </div>

    <div class="card mb-8">
      <div class="card-header">
        <h2 class="card-title">{{ t('dashboard.quickActions') }}</h2>
      </div>
      <div class="flex flex-col gap-2">
        <router-link
          to="/raw-materials"
          class="flex items-center gap-4 py-4 px-5 rounded-[var(--radius-md)] no-underline text-[var(--color-text)] transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] border border-transparent hover:bg-[var(--color-bg-elevated)] hover:border-[var(--color-border-light)] hover:translate-x-1 group"
          id="action-raw-materials"
        >
          <span class="text-2xl shrink-0">🧱</span>
          <span class="flex-1 font-medium text-[0.9375rem]">{{ t('dashboard.viewRawMaterials') }}</span>
          <span class="text-[var(--color-text-dim)] text-xl transition-transform duration-150 group-hover:translate-x-1 group-hover:text-[var(--color-primary-light)]">→</span>
        </router-link>
        <router-link
          to="/products"
          class="flex items-center gap-4 py-4 px-5 rounded-[var(--radius-md)] no-underline text-[var(--color-text)] transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] border border-transparent hover:bg-[var(--color-bg-elevated)] hover:border-[var(--color-border-light)] hover:translate-x-1 group"
          id="action-products"
        >
          <span class="text-2xl shrink-0">📦</span>
          <span class="flex-1 font-medium text-[0.9375rem]">{{ t('dashboard.viewProducts') }}</span>
          <span class="text-[var(--color-text-dim)] text-xl transition-transform duration-150 group-hover:translate-x-1 group-hover:text-[var(--color-primary-light)]">→</span>
        </router-link>
        <router-link
          to="/optimization"
          class="flex items-center gap-4 py-4 px-5 rounded-[var(--radius-md)] no-underline text-[var(--color-text)] transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] border border-indigo-500/15 bg-gradient-to-br from-indigo-500/[0.08] to-sky-500/5 hover:from-indigo-500/15 hover:to-sky-500/10 hover:translate-x-1 group"
          id="action-optimization"
        >
          <span class="text-2xl shrink-0">🚀</span>
          <span class="flex-1 font-medium text-[0.9375rem]">{{ t('dashboard.runOptimization') }}</span>
          <span class="text-[var(--color-text-dim)] text-xl transition-transform duration-150 group-hover:translate-x-1 group-hover:text-[var(--color-primary-light)]">→</span>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { rawMaterialService } from '../services/rawMaterialService'
import { productService } from '../services/productService'

const { t } = useI18n()

const rawMaterialCount = ref(0)
const productCount = ref(0)

onMounted(async () => {
  try {
    const [rawRes, prodRes] = await Promise.all([
      rawMaterialService.getAll(),
      productService.getAll(),
    ])
    rawMaterialCount.value = rawRes.data?.data?.length ?? 0
    productCount.value = prodRes.data?.data?.length ?? 0
  } catch {
  }
})
</script>
