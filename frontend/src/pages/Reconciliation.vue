<script setup>
import { ref } from 'vue'
import { reconcile } from '../services/api'

const batchId = ref('')
const output = ref('')

const run = async () => {
  const { data } = await reconcile(batchId.value)
  output.value = JSON.stringify(data, null, 2)
}
</script>

<template>
  <div class="card">
    <h2>Run Reconciliation</h2>
    <input v-model="batchId" placeholder="Batch ID" />
    <button @click="run">Run</button>
    <pre>{{ output }}</pre>
  </div>
</template>
