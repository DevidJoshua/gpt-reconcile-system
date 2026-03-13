<template>
  <div class="container">
    <h1>Fintech Payment Reconciliation</h1>
    <nav>
      <RouterLink to="/">Batches</RouterLink>
      <RouterLink to="/upload">Upload Transactions</RouterLink>
      <RouterLink to="/rules">Rules</RouterLink>
      <RouterLink to="/reconcile">Reconcile</RouterLink>
      <RouterLink to="/results">Results</RouterLink>
      <RouterLink to="/settlement">Settlement</RouterLink>
    </nav>
    <RouterView/>
  </div>
</template>

<style>
body { font-family: Arial, sans-serif; margin: 0; background: #f5f7fb; }
.container { padding: 20px; max-width: 900px; margin: 0 auto; }
nav { display: flex; gap: 12px; margin-bottom: 20px; flex-wrap: wrap; }
a { text-decoration: none; color: #1f4ed8; }
.card { background: white; border-radius: 8px; padding: 16px; margin-bottom: 16px; box-shadow: 0 1px 3px rgba(0,0,0,.08); }
input, textarea, select, button { margin: 6px 0; padding: 8px; width: 100%; box-sizing: border-box; }
button { background: #2563eb; color: white; border: none; border-radius: 6px; cursor: pointer; }
pre { white-space: pre-wrap; }
</style>
