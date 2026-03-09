<template>
  <Teleport to="body">
    <div class="overlay" @click.self="$emit('close')" v-if="visible">
      <div class="modal-panel" :style="{ maxWidth: maxWidth }">
        <div class="flex items-center justify-between py-5 px-6 border-b border-(--color-border)">
          <h2 class="text-lg font-semibold">{{ title }}</h2>
          <button class="btn-icon" @click="$emit('close')" id="modal-close">✕</button>
        </div>
        <div class="p-6 flex flex-col gap-4">
          <slot />
        </div>
        <div class="flex justify-end gap-3 py-4 px-6 border-t border-(--color-border) bg-(--color-bg) rounded-b-xl">
          <button class="btn btn-secondary" @click="$emit('close')" id="modal-cancel">
            {{ t('common.cancel') }}
          </button>
          <button class="btn btn-primary" @click="$emit('save')" :disabled="saving" id="modal-save">
            <span v-if="saving" class="inline-block w-3.5 h-3.5 border-2 border-white/30 border-t-white rounded-full animate-spin"></span>
            {{ saving ? t('common.loading') : t('common.save') }}
          </button>
        </div>
      </div>
    </div>
  </Teleport>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

defineProps({
  visible: {
    type: Boolean,
    default: false,
  },
  title: {
    type: String,
    default: '',
  },
  saving: {
    type: Boolean,
    default: false,
  },
  maxWidth: {
    type: String,
    default: '32rem',
  },
})

defineEmits(['close', 'save'])
</script>
