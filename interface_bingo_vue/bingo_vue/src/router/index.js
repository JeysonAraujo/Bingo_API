import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import BingoList from '../components/BingoList.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView
  },
  {
    path: '/bingo',
    name: 'bingo',
    component: BingoList
    // component: () => import('../components/BingoList.vue')
  },
  {
    path: '/bingo/:id',
    name: "bingo-details",
    component: () => import("../components/BingoGame.vue")
  },
  {
    path: '/about',
    name: 'about',
    component: () => import('../views/AboutView.vue')
  },

  { 
    path: '/bingo/:id/rounds', 
    component: () => import('@/components/BingoRounds.vue') 
  },

  {
    path: '/round/:roundId/edit',
    name: 'round-edit',
    component: () => import('@/components/RoundEdit.vue')
  },

  {
    path: "/bingo/create",
    name: "CreateBingo",
    component: () => import("../components/CreateBingo.vue")
  },

  {
    path: "/bingo/:id/round/create",
    name: "CreateRound",
    component: () => import("../components/CreateRound.vue")
  },

  {
    path: '/users',
    name: 'users',
    component: () => import('../components/UserList.vue')
  }


]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
