import { createRouter, createWebHistory } from 'vue-router'
import BatchList from '../pages/BatchList.vue'
import UploadTransactions from '../pages/UploadTransactions.vue'
import RuleConfig from '../pages/RuleConfig.vue'
import Reconciliation from '../pages/Reconciliation.vue'
import Results from '../pages/Results.vue'
import Settlement from '../pages/Settlement.vue'

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: BatchList },
    { path: '/upload', component: UploadTransactions },
    { path: '/rules', component: RuleConfig },
    { path: '/reconcile', component: Reconciliation },
    { path: '/results', component: Results },
    { path: '/settlement', component: Settlement }
  ]
})
