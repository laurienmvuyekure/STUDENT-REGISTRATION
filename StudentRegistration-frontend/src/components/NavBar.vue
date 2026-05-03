<template>
  <nav class="navbar">
    <div class="navbar-inner">
      <RouterLink to="/" class="navbar-brand">
        Student Registration
      </RouterLink>
      <div class="navbar-links">
        <RouterLink to="/" class="nav-link">All Students</RouterLink>
        <RouterLink to="/add" class="nav-link nav-link-add">+ Add Student</RouterLink>
      </div>
    </div>
  </nav>
</template>

<style scoped>
.navbar {
  background: #4f46e5;
  padding: 0 24px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.15);
}
.navbar-inner {
  max-width: 1100px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 60px;
}
.navbar-brand {
  color: white;
  font-size: 20px;
  font-weight: 600;
  text-decoration: none;
  letter-spacing: 0.3px;
}
.navbar-links { display: flex; align-items: center; gap: 16px; }
.nav-link {
  color: rgba(255,255,255,0.85);
  text-decoration: none;
  font-size: 14px;
  padding: 6px 12px;
  border-radius: 6px;
  transition: background 0.2s;
}
.nav-link:hover,
.nav-link.router-link-active { background: rgba(255,255,255,0.15); color: white; }
.nav-link-add {
  background: white;
  color: #4f46e5;
  font-weight: 600;
}
.nav-link-add:hover { background: #e0e7ff; color: #4f46e5; }
</style>