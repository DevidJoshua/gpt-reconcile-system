<script setup>
import { onMounted, ref } from 'vue'
import { createBatch, listBatches } from '../services/api'

const batchName = ref('')
const batches = ref([])

const load = async () => batches.value = (await listBatches()).data
const add = async () => {
  if (!batchName.value) return
  await createBatch({ batchName: batchName.value })
  batchName.value = ''
  await load()
}
onMounted(load)
</script>

<template>
  <div class="card">
    <h2>Create Batch</h2>
    <input v-model="batchName" placeholder="Batch name" />
    <button @click="add">Create</button>
  </div>
  <div class="card">
    <h2>Existing Batches</h2>
    <ul>
      <li v-for="b in batches" :key="b.id">#{{ b.id }} - {{ b.batchName }} ({{ b.createdAt }})</li>
    </ul>
  </div>
</template>
