import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../stores/auth'

const Dashboard = () => import('../views/Dashboard.vue')
const ParkingView = () => import('../views/ParkingView.vue')
const VehicleView = () => import('../views/VehicleView.vue')
const RecordsView = () => import('../views/RecordsView.vue')
const BillingView = () => import('../views/BillingView.vue')
const LoginView = () => import('../views/Login.vue')

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/login', name: 'login', component: LoginView },
    { path: '/', name: 'dashboard', component: Dashboard },
    { path: '/parking', name: 'parking', component: ParkingView },
    { path: '/vehicles', name: 'vehicles', component: VehicleView },
    { path: '/records', name: 'records', component: RecordsView },
    { path: '/billing', name: 'billing', component: BillingView }
  ]
})

router.beforeEach((to, from, next) => {
  const auth = useAuthStore()
  if (to.path === '/login') {
    if (auth.isAuthenticated) {
      next('/')
    } else {
      next()
    }
    return
  }
  if (!auth.isAuthenticated) {
    next('/login')
  } else {
    next()
  }
})

export default router
