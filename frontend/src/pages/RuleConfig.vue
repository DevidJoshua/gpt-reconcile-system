<script setup>
import { ref } from 'vue'
import { createRule } from '../services/api'

const batchId = ref('')
const ruleType = ref('AMOUNT_MATCH')
const config = ref('{"bankField":"amount","paymentField":"amount"}')
const message = ref('')

const submit = async () => {
  await createRule(batchId.value, { ruleType: ruleType.value, ruleConfig: JSON.parse(config.value) })
  message.value = 'Rule saved.'
}
</script>

<template>
  <div class="card">
    <h2>Configure Rule</h2>
    <input v-model="batchId" placeholder="Batch ID" />
    <select v-model="ruleType">
      <option>AMOUNT_MATCH</option>
      <option>REFERENCE_MATCH</option>
      <option>TIMESTAMP_TOLERANCE</option>
      <option>CUSTOM_FIELD_MAPPING</option>
    </select>
    <textarea rows="6" v-model="config"></textarea>
    <button @click="submit">Save Rule</button>
    <p>{{ message }}</p>
  </div>
</template>
