<script setup>
import { ref } from 'vue'
import { getResults } from '../services/api'

const batchId = ref('')
const output = ref('')

const load = async () => {
  const { data } = await getResults(batchId.value)
  output.value = JSON.stringify(data, null, 2)
}
</script>

<template>
  <div class="card">
    <h2>Results</h2>
    <input v-model="batchId" placeholder="Batch ID" />
    <button @click="load">Load Results</button>
    <pre>{{ output }}</pre>
  </div>
</template>
