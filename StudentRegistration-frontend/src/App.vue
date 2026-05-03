<template>
  <div id="app">
    <NavBar />
    <main class="main-content">
      <RouterView />
    </main>
  </div>
</template>

<script setup>
import NavBar from './components/NavBar.vue'
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f0f2f5;
  color: #333;
}

.main-content {
  max-width: 1100px;
  margin: 30px auto;
  padding: 0 20px;
}

/* ── Shared button styles ─────────────────────── */
.btn {
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: opacity 0.2s;
  text-decoration: none;
  display: inline-block;
}
.btn:hover { opacity: 0.85; }
.btn-primary   { background: #4f46e5; color: white; }
.btn-success   { background: #16a34a; color: white; }
.btn-warning   { background: #d97706; color: white; }
.btn-danger    { background: #dc2626; color: white; }
.btn-secondary { background: #6b7280; color: white; }
.btn-info      { background: #0284c7; color: white; }

/* ── Card ─────────────────────────────────────── */
.card {
  background: white;
  border-radius: 10px;
  padding: 24px;
  box-shadow: 0 1px 4px rgba(0,0,0,0.08);
}

/* ── Alert messages ───────────────────────────── */
.alert {
  padding: 12px 16px;
  border-radius: 6px;
  margin-bottom: 16px;
  font-size: 14px;
}
.alert-success { background: #dcfce7; color: #166534; border: 1px solid #bbf7d0; }
.alert-danger  { background: #fee2e2; color: #991b1b; border: 1px solid #fecaca; }
</style>