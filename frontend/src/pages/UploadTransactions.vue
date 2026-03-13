<script setup>
import { ref } from 'vue'
import { uploadBank, uploadFile, uploadPayment } from '../services/api'

const batchId = ref('')
const source = ref('BANK')
const file = ref(null)
const bankJson = ref('[{"bankReference":"BNK123","amount":100000,"timestamp":"2026-03-10T10:20:30Z"}]')
const paymentJson = ref('[{"transactionId":"PAY999","merchantId":"M001","amount":100000,"timestamp":"2026-03-10T10:20:31Z","status":"SUCCESS"}]')
const message = ref('')

const submitJson = async () => {
  await uploadBank(batchId.value, JSON.parse(bankJson.value))
  await uploadPayment(batchId.value, JSON.parse(paymentJson.value))
  message.value = 'JSON transactions uploaded.'
}

const submitFile = async () => {
  if (!file.value) return
  await uploadFile(batchId.value, source.value, file.value)
  message.value = 'File uploaded.'
}
</script>

<template>
  <div class="card">
    <h2>Upload Transactions</h2>
    <input v-model="batchId" placeholder="Batch ID" />
    <h3>JSON Upload</h3>
    <textarea rows="5" v-model="bankJson"></textarea>
    <textarea rows="5" v-model="paymentJson"></textarea>
    <button @click="submitJson">Upload JSON</button>
    <h3>File Upload (CSV or JSON)</h3>
    <select v-model="source"><option>BANK</option><option>PAYMENT</option></select>
    <input type="file" @change="e => file = e.target.files[0]" />
    <button @click="submitFile">Upload File</button>
    <p>{{ message }}</p>
  </div>
</template>
