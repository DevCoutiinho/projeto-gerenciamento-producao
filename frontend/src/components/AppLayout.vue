<template>
  <div class="flex min-h-screen">
    <aside
      class="fixed top-0 left-0 bottom-0 z-40 flex flex-col bg-[var(--color-bg-card)] border-r border-[var(--color-border)] transition-all duration-[250ms] ease-[cubic-bezier(0.4,0,0.2,1)]"
      :class="isCollapsed ? 'w-16' : 'w-[260px]'"
    >
      <div class="flex items-center justify-between py-5 px-4 border-b border-[var(--color-border)]">
        <div class="flex items-center gap-2.5 overflow-hidden" v-show="!isCollapsed">
          <span class="text-2xl shrink-0">⚙️</span>
          <span class="text-base font-bold whitespace-nowrap bg-gradient-to-br from-[var(--color-primary-light)] to-[var(--color-secondary-light)] bg-clip-text text-transparent">{{ t('nav.appTitle') }}</span>
        </div>
        <button class="btn-icon shrink-0 text-lg" @click="isCollapsed = !isCollapsed" id="sidebar-toggle">
          <span>{{ isCollapsed ? '☰' : '✕' }}</span>
        </button>
      </div>

      <nav class="flex-1 py-3 px-2 flex flex-col gap-1">
        <router-link
          v-for="item in navItems"
          :key="item.to"
          :to="item.to"
          class="flex items-center gap-3 py-3 px-4 rounded-[var(--radius-md)] no-underline text-[var(--color-text-muted)] text-sm font-medium transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] whitespace-nowrap overflow-hidden hover:bg-[var(--color-bg-elevated)] hover:text-[var(--color-text)]"
          :class="$route.path === item.to ? 'bg-gradient-to-br from-indigo-500/15 to-indigo-500/5 !text-[var(--color-primary-light)] border-l-3 border-l-[var(--color-primary)]' : ''"
          :id="'nav-' + item.id"
        >
          <span class="text-xl shrink-0 w-6 text-center">{{ item.icon }}</span>
          <span v-show="!isCollapsed">{{ t(item.label) }}</span>
        </router-link>
      </nav>

      <div class="p-4 border-t border-[var(--color-border)]" v-show="!isCollapsed">
        <div class="flex gap-1 bg-[var(--color-bg)] rounded-[var(--radius-md)] p-1">
          <button
            class="flex-1 py-1.5 text-xs font-semibold border-none rounded-[var(--radius-sm)] cursor-pointer transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] font-[var(--font-family)]"
            :class="locale === 'pt-BR' ? 'bg-[var(--color-primary)] text-white shadow-[0_2px_4px_rgba(99,102,241,0.3)]' : 'bg-transparent text-[var(--color-text-dim)]'"
            @click="locale = 'pt-BR'"
            id="lang-pt"
          >
            PT
          </button>
          <button
            class="flex-1 py-1.5 text-xs font-semibold border-none rounded-[var(--radius-sm)] cursor-pointer transition-all duration-150 ease-[cubic-bezier(0.4,0,0.2,1)] font-[var(--font-family)]"
            :class="locale === 'en-US' ? 'bg-[var(--color-primary)] text-white shadow-[0_2px_4px_rgba(99,102,241,0.3)]' : 'bg-transparent text-[var(--color-text-dim)]'"
            @click="locale = 'en-US'"
            id="lang-en"
          >
            EN
          </button>
        </div>
      </div>
    </aside>

    <main
      class="flex-1 p-8 min-h-screen transition-[margin-left] duration-[250ms] ease-[cubic-bezier(0.4,0,0.2,1)]"
      :class="isCollapsed ? 'ml-16' : 'ml-[260px]'"
    >
      <slot />
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'

const { t, locale } = useI18n()
const isCollapsed = ref(false)

const navItems = [
  { to: '/', icon: '📊', label: 'nav.dashboard', id: 'dashboard' },
  { to: '/raw-materials', icon: '🧱', label: 'nav.rawMaterials', id: 'raw-materials' },
  { to: '/products', icon: '📦', label: 'nav.products', id: 'products' },
  { to: '/optimization', icon: '🚀', label: 'nav.optimization', id: 'optimization' },
]
</script>
