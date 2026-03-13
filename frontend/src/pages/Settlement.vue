<script setup>
import { ref } from 'vue'
import { getSettlement } from '../services/api'

const batchId = ref('')
const output = ref('')

const load = async () => {
  const { data } = await getSettlement(batchId.value)
  output.value = JSON.stringify(data, null, 2)
}
</script>

<template>
  <div class="card">
    <h2>Settlement Ready Transactions</h2>
    <input v-model="batchId" placeholder="Batch ID" />
    <button @click="load">Load Settlement</button>
    <pre>{{ output }}</pre>
  </div>
</template>
