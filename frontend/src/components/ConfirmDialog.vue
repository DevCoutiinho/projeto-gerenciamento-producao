<template>
  <Teleport to="body">
    <div class="overlay" @click.self="$emit('cancel')" v-if="visible">
      <div class="modal-panel max-w-sm p-8 text-center">
        <div class="text-5xl mb-4">⚠️</div>
        <h3 class="text-lg font-semibold mb-2">{{ t('common.deleteConfirm') }}</h3>
        <p class="text-[var(--color-text-muted)] text-sm mb-6">{{ t('common.deleteWarning') }}</p>
        <div class="flex gap-3 justify-center">
          <button class="btn btn-secondary" @click="$emit('cancel')" id="confirm-cancel">
            {{ t('common.no') }}
          </button>
          <button class="btn btn-danger" @click="$emit('confirm')" id="confirm-yes">
            {{ t('common.yes') }}, {{ t('common.delete') }}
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
})

defineEmits(['confirm', 'cancel'])
</script>
