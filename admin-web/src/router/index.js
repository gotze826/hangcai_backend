import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/LoginView.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('../layout/AdminLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/dashboard/DashboardView.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('../views/user/UserView.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'banners',
        name: 'Banners',
        component: () => import('../views/banner/BannerView.vue'),
        meta: { title: '轮播图管理' }
      },
      {
        path: 'news/categories',
        name: 'NewsCategories',
        component: () => import('../views/news/NewsCategoryView.vue'),
        meta: { title: '资讯分类' }
      },
      {
        path: 'news/articles',
        name: 'NewsArticles',
        component: () => import('../views/news/NewsArticleView.vue'),
        meta: { title: '资讯文章' }
      },
      {
        path: 'mall/categories',
        name: 'ServiceCategories',
        component: () => import('../views/mall/ServiceCategoryView.vue'),
        meta: { title: '服务分类' }
      },
      {
        path: 'mall/services',
        name: 'Services',
        component: () => import('../views/mall/ServiceView.vue'),
        meta: { title: '服务管理' }
      },
      {
        path: 'orders',
        name: 'Orders',
        component: () => import('../views/order/OrderView.vue'),
        meta: { title: '订单管理' }
      },
      {
        path: 'invoices',
        name: 'Invoices',
        component: () => import('../views/invoice/InvoiceView.vue'),
        meta: { title: '发票管理' }
      },
      {
        path: 'contracts',
        name: 'Contracts',
        component: () => import('../views/contract/ContractView.vue'),
        meta: { title: '合同管理' }
      },
      {
        path: 'consults',
        name: 'Consults',
        component: () => import('../views/consult/ConsultView.vue'),
        meta: { title: '咨询预约' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory('/admin/'),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('admin_token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/dashboard')
  } else {
    next()
  }
  if (to.meta.title) {
    document.title = `${to.meta.title} - 航材热工管理后台`
  }
})

export default router
