import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Dashboard',
    component: () => import('../views/DashboardView.vue'),
  },
  {
    path: '/raw-materials',
    name: 'RawMaterials',
    component: () => import('../views/RawMaterialListView.vue'),
  },
  {
    path: '/products',
    name: 'Products',
    component: () => import('../views/ProductListView.vue'),
  },
  {
    path: '/optimization',
    name: 'Optimization',
    component: () => import('../views/OptimizationView.vue'),
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
