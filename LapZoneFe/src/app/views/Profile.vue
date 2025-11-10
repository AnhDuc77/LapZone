<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- Page Header -->
      <div class="mb-8">
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white mb-2">Hồ sơ cá nhân</h1>
        <p class="text-gray-600 dark:text-gray-300">Quản lý thông tin cá nhân và đơn hàng của bạn</p>
      </div>

      <div class="grid grid-cols-1 lg:grid-cols-4 gap-8">
        <!-- Sidebar -->
        <div class="lg:col-span-1">
          <!-- Profile Card -->
          <Card class="mb-6">
            <div class="text-center p-6">
              <!-- Avatar -->
              <div class="relative inline-block mb-4">
                <img 
                  :src="userData.avatar" 
                  :alt="userData.name"
                  class="w-24 h-24 rounded-full object-cover border-4 border-white dark:border-gray-800 shadow-lg"
                />
                <button 
                  @click="showAvatarModal = true"
                  class="absolute -bottom-2 -right-2 w-8 h-8 bg-blue-600 hover:bg-blue-700 text-white rounded-full flex items-center justify-center shadow-lg transition-colors duration-200"
                >
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.232 5.232l3.536 3.536m-2.036-5.036a2.5 2.5 0 113.536 3.536L6.5 21.036H3v-3.572L16.732 3.732z"></path>
                  </svg>
                </button>
              </div>
              
              <!-- User Info -->
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-1">{{ userData.name }}</h3>
              <p class="text-gray-600 dark:text-gray-400 mb-4">{{ userData.email }}</p>
            </div>
          </Card>

          <!-- Navigation Tabs -->
          <Card>
            <div class="p-4">
              <nav class="space-y-2">
                <button
                  v-for="tab in tabs"
                  :key="tab.id"
                  @click="activeTab = tab.id"
                  :class="[
                    'w-full flex items-center px-3 py-2 text-sm font-medium rounded-lg transition-colors duration-200',
                    activeTab === tab.id
                      ? 'bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300'
                      : 'text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800'
                  ]"
                >
                  <svg class="w-5 h-5 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" :d="tab.icon"></path>
                  </svg>
                  {{ tab.name }}
                </button>
              </nav>
            </div>
          </Card>
        </div>

        <!-- Main Content -->
        <div class="lg:col-span-3">
          <!-- Page Header with Stats -->
          <div class="mb-8">
            <div class="flex flex-col lg:flex-row lg:items-center lg:justify-between gap-6">
              <div>
                <h1 class="text-3xl font-bold text-gray-900 dark:text-white mb-2">Hồ sơ cá nhân</h1>
                <p class="text-gray-600 dark:text-gray-300">Quản lý thông tin cá nhân và đơn hàng của bạn</p>
              </div>
              
              <!-- Stats Cards -->
              <div class="flex flex-col sm:flex-row gap-4">
                <div class="bg-gradient-to-r from-blue-50 to-indigo-50 dark:from-blue-900/20 dark:to-indigo-900/20 rounded-xl p-4 min-w-[140px]">
                  <div class="flex items-center space-x-3">
                    <div class="w-10 h-10 bg-blue-100 dark:bg-blue-900 rounded-lg flex items-center justify-center">
                      <svg class="w-5 h-5 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                      </svg>
                    </div>
                    <div>
                      <div class="text-lg font-bold text-gray-900 dark:text-white">{{ userStats.totalOrders }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">Đơn hàng</div>
                    </div>
                  </div>
                </div>
                
                <div class="bg-gradient-to-r from-green-50 to-emerald-50 dark:from-green-900/20 dark:to-emerald-900/20 rounded-xl p-4 min-w-[140px]">
                  <div class="flex items-center space-x-3">
                    <div class="w-10 h-10 bg-green-100 dark:bg-green-900 rounded-lg flex items-center justify-center">
                      <svg class="w-5 h-5 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1"></path>
                      </svg>
                    </div>
                    <div>
                      <div class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(userStats.totalSpent) }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">Đã chi</div>
                    </div>
                  </div>
                </div>
                
                <div class="bg-gradient-to-r from-purple-50 to-violet-50 dark:from-purple-900/20 dark:to-violet-900/20 rounded-xl p-4 min-w-[140px]">
                  <div class="flex items-center space-x-3">
                    <div class="w-10 h-10 bg-purple-100 dark:bg-purple-900 rounded-lg flex items-center justify-center">
                      <svg class="w-5 h-5 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"></path>
                      </svg>
                    </div>
                    <div>
                      <div class="text-lg font-bold text-gray-900 dark:text-white">{{ userStats.points }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">Điểm tích lũy</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <!-- Personal Information Tab -->
          <Card v-if="activeTab === 'personal'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <div class="flex items-center justify-between">
                <div>
                  <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Thông tin cá nhân</h2>
                  <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">Quản lý thông tin cá nhân và tài khoản của bạn</p>
                </div>
                <Button 
                  @click="editMode = !editMode" 
                  :variant="editMode ? 'secondary' : 'primary'"
                  size="sm"
                  class="flex items-center space-x-2"
                >
                  <svg v-if="!editMode" class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.232 5.232l3.536 3.536m-2.036-5.036a2.5 2.5 0 113.536 3.536L6.5 21.036H3v-3.572L16.732 3.732z"></path>
                  </svg>
                  <svg v-else class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                  </svg>
                  <span>{{ editMode ? 'Hủy' : 'Chỉnh sửa' }}</span>
                </Button>
              </div>
            </div>
            
            <div class="p-6">
              <form @submit.prevent="updateProfile" class="space-y-6">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ</label>
                    <Input 
                      v-model="profileForm.firstName" 
                      :disabled="!editMode"
                      placeholder="Nhập họ" 
                    />
                  </div>
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Tên</label>
                    <Input 
                      v-model="profileForm.lastName" 
                      :disabled="!editMode"
                      placeholder="Nhập tên" 
                    />
                  </div>
                </div>
                
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Email</label>
                  <Input 
                    v-model="profileForm.email" 
                    type="email"
                    :disabled="!editMode"
                    placeholder="Nhập email" 
                  />
                </div>
                
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Số điện thoại</label>
                  <Input 
                    v-model="profileForm.phone" 
                    type="tel"
                    :disabled="!editMode"
                    placeholder="Nhập số điện thoại" 
                  />
                </div>
                
                <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Ngày sinh</label>
                    <Input 
                      v-model="profileForm.birthday" 
                      type="date"
                      :disabled="!editMode"
                    />
                  </div>
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Giới tính</label>
                    <select 
                      v-model="profileForm.gender"
                      :disabled="!editMode"
                      class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    >
                      <option value="male">Nam</option>
                      <option value="female">Nữ</option>
                      <option value="other">Khác</option>
                    </select>
                  </div>
                </div>
                
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Địa chỉ</label>
                  <textarea 
                    v-model="profileForm.address"
                    :disabled="!editMode"
                    rows="3"
                    class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    placeholder="Nhập địa chỉ"
                  ></textarea>
                </div>
                
                <div v-if="editMode" class="flex justify-end space-x-3">
                  <Button type="button" variant="outline" @click="editMode = false">
                    Hủy
                  </Button>
                  <Button type="submit">
                    Lưu thay đổi
                  </Button>
                </div>
              </form>
            </div>
          </Card>

          <!-- Orders Tab -->
          <Card v-if="activeTab === 'orders'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <div class="flex items-center justify-between">
                <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Đơn hàng của tôi</h2>
                <div class="flex space-x-2">
                  <select 
                    v-model="orderFilter"
                    class="px-3 py-1 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
                  >
                    <option value="all">Tất cả</option>
                    <option value="pending">Chờ xử lý</option>
                    <option value="processing">Đang xử lý</option>
                    <option value="shipped">Đang giao</option>
                    <option value="delivered">Đã giao</option>
                    <option value="cancelled">Đã hủy</option>
                  </select>
                </div>
              </div>
            </div>
            
            <div class="divide-y divide-gray-200 dark:divide-gray-800">
              <div v-for="order in filteredOrders" :key="order.id" class="p-6">
                <div class="flex items-center justify-between mb-4">
                  <div>
                    <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng #{{ order.id }}</h3>
                    <p class="text-sm text-gray-600 dark:text-gray-400">{{ formatDate(order.date) }}</p>
                  </div>
                  <div class="text-right">
                    <div class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(order.total) }}</div>
                    <span :class="['inline-flex px-2 py-1 text-xs font-medium rounded-full', getStatusClass(order.status)]">
                      {{ getStatusText(order.status) }}
                    </span>
                  </div>
                </div>
                
                <div class="space-y-3">
                  <div v-for="item in order.items" :key="item.id" class="flex items-center space-x-4">
                    <img :src="item.image" :alt="item.name" class="w-16 h-16 rounded-lg object-cover" />
                    <div class="flex-1">
                      <h4 class="font-medium text-gray-900 dark:text-white">{{ item.name }}</h4>
                      <p class="text-sm text-gray-600 dark:text-gray-400">{{ item.specs }}</p>
                      <p class="text-sm text-gray-600 dark:text-gray-400">Số lượng: {{ item.quantity }}</p>
                    </div>
                    <div class="text-right">
                      <div class="font-semibold text-gray-900 dark:text-white">{{ formatPrice(item.price) }}</div>
                    </div>
                  </div>
                </div>
                
                <div class="mt-4 flex justify-end space-x-3">
                  <Button variant="outline" size="sm">
                    Xem chi tiết
                  </Button>
                  <Button v-if="order.status === 'delivered'" size="sm">
                    Mua lại
                  </Button>
                  <Button v-if="order.status === 'pending'" variant="danger" size="sm">
                    Hủy đơn
                  </Button>
                </div>
              </div>
            </div>
          </Card>

          <!-- Order Tracking Tab -->
          <Card v-if="activeTab === 'tracking'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Theo dõi đơn hàng</h2>
              <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">Chọn đơn hàng để xem chi tiết trạng thái giao hàng</p>
            </div>
            
            <div class="p-6">
              <!-- Orders List -->
              <div class="space-y-4 mb-8">
                <div 
                  v-for="order in trackingOrders" 
                  :key="order.id"
                  @click="selectOrderForTracking(order.id)"
                  :class="[
                    'p-4 rounded-xl border-2 cursor-pointer transition-all duration-200 hover:shadow-md',
                    selectedOrderId === order.id 
                      ? 'border-blue-500 bg-blue-50 dark:bg-blue-900/20 dark:border-blue-400' 
                      : 'border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 hover:border-gray-300 dark:hover:border-gray-600'
                  ]"
                >
                  <div class="flex items-center justify-between">
                    <div class="flex items-center space-x-4">
                      <div class="w-12 h-12 bg-gray-100 dark:bg-gray-700 rounded-lg flex items-center justify-center">
                        <img :src="order.items[0].image" :alt="order.items[0].name" class="w-10 h-10 rounded-lg object-cover" />
                      </div>
                      <div>
                        <h3 class="font-semibold text-gray-900 dark:text-white">Đơn hàng #{{ order.id }}</h3>
                        <p class="text-sm text-gray-600 dark:text-gray-400">{{ order.items[0].name }}</p>
                        <p class="text-sm text-gray-600 dark:text-gray-400">{{ order.items[0].specs }}</p>
                      </div>
                    </div>
                    <div class="text-right">
                      <div class="font-bold text-gray-900 dark:text-white">{{ formatPrice(order.total) }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">Dự kiến: {{ formatDate(order.estimatedDelivery) }}</div>
                      <span :class="['inline-flex px-2 py-1 text-xs font-medium rounded-full mt-2', getStatusClass(order.status)]">
                        {{ getStatusText(order.status) }}
                      </span>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- Order Details -->
              <div v-if="selectedOrderId && getSelectedOrder()" class="border-t border-gray-200 dark:border-gray-700 pt-6">
                <div class="bg-gradient-to-r from-blue-50 to-indigo-50 dark:from-blue-900/20 dark:to-indigo-900/20 rounded-xl p-6 mb-6">
                  <div class="flex items-center justify-between">
                    <div class="flex items-center space-x-4">
                      <div class="w-16 h-16 bg-white dark:bg-gray-800 rounded-lg shadow-sm flex items-center justify-center">
                        <img :src="getSelectedOrder().items[0].image" :alt="getSelectedOrder().items[0].name" class="w-12 h-12 rounded-lg object-cover" />
                      </div>
                      <div>
                        <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng #{{ getSelectedOrder().id }}</h3>
                        <p class="text-sm text-gray-600 dark:text-gray-400">{{ getSelectedOrder().items[0].name }}</p>
                        <p class="text-sm text-gray-600 dark:text-gray-400">{{ getSelectedOrder().items[0].specs }}</p>
                      </div>
                    </div>
                    <div class="text-right">
                      <div class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(getSelectedOrder().total) }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">Dự kiến giao hàng</div>
                      <div class="font-semibold text-blue-600 dark:text-blue-400">{{ formatDate(getSelectedOrder().estimatedDelivery) }}</div>
                      <span :class="['inline-flex px-2 py-1 text-xs font-medium rounded-full mt-2', getStatusClass(getSelectedOrder().status)]">
                        {{ getStatusText(getSelectedOrder().status) }}
                      </span>
                    </div>
                  </div>
                </div>
                
                <!-- Tracking Timeline -->
                <div class="relative">
                  <div class="absolute left-4 top-0 bottom-0 w-0.5 bg-gray-200 dark:bg-gray-700"></div>
                  
                  <div v-for="(step, index) in getSelectedOrder().trackingSteps" :key="index" class="relative flex items-start mb-8">
                    <div :class="[
                      'flex-shrink-0 w-8 h-8 rounded-full flex items-center justify-center border-2 shadow-sm',
                      step.completed 
                        ? 'bg-green-500 border-green-500 text-white' 
                        : step.current 
                          ? 'bg-blue-500 border-blue-500 text-white animate-pulse' 
                          : 'bg-gray-200 dark:bg-gray-700 border-gray-300 dark:border-gray-600 text-gray-500 dark:text-gray-400'
                    ]">
                      <svg v-if="step.completed" class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                      </svg>
                      <span v-else class="text-xs font-bold">{{ index + 1 }}</span>
                    </div>
                    
                    <div class="ml-4 flex-1">
                      <div :class="[
                        'p-4 rounded-lg border-2 transition-all duration-200',
                        step.completed 
                          ? 'bg-green-50 dark:bg-green-900/20 border-green-200 dark:border-green-800' 
                          : step.current 
                            ? 'bg-blue-50 dark:bg-blue-900/20 border-blue-200 dark:border-blue-800' 
                            : 'bg-gray-50 dark:bg-gray-800 border-gray-200 dark:border-gray-700'
                      ]">
                        <h4 :class="[
                          'font-semibold flex items-center',
                          step.completed || step.current 
                            ? 'text-gray-900 dark:text-white' 
                            : 'text-gray-500 dark:text-gray-400'
                        ]">
                          {{ step.title }}
                          <span v-if="step.current" class="ml-2 px-2 py-1 bg-blue-100 dark:bg-blue-900 text-blue-800 dark:text-blue-200 text-xs font-medium rounded-full">
                            Hiện tại
                          </span>
                        </h4>
                        <p :class="[
                          'text-sm mt-2',
                          step.completed || step.current 
                            ? 'text-gray-600 dark:text-gray-300' 
                            : 'text-gray-500 dark:text-gray-400'
                        ]">
                          {{ step.description }}
                        </p>
                        <p v-if="step.time" class="text-xs text-gray-500 dark:text-gray-400 mt-2 flex items-center">
                          <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"></path>
                          </svg>
                          {{ step.time }}
                        </p>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- Order Actions -->
                <div class="flex justify-end space-x-3 mt-6 pt-6 border-t border-gray-200 dark:border-gray-700">
                  <Button variant="outline" size="sm">
                    Xem chi tiết đơn hàng
                  </Button>
                  <Button v-if="getSelectedOrder().status === 'delivered'" size="sm">
                    Mua lại
                  </Button>
                  <Button v-if="getSelectedOrder().status === 'shipped'" variant="success" size="sm">
                    Xác nhận nhận hàng
                  </Button>
                </div>
              </div>
              
              <!-- Empty State -->
              <div v-if="trackingOrders.length === 0" class="text-center py-12">
                <svg class="w-16 h-16 text-gray-400 dark:text-gray-500 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 20l-5.447-2.724A1 1 0 013 16.382V5.618a1 1 0 011.447-.894L9 7m0 13l6-3m-6 3V7m6 10l4.553 2.276A1 1 0 0021 18.382V7.618a1 1 0 00-.553-.894L15 4m0 13V4m0 0L9 7"></path>
                </svg>
                <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">Không có đơn hàng nào đang theo dõi</h3>
                <p class="text-gray-600 dark:text-gray-400 mb-6">Các đơn hàng đang được xử lý sẽ hiển thị ở đây</p>
                <Button @click="$router.push('/app/products')">
                  Mua sắm ngay
                </Button>
              </div>
            </div>
          </Card>

          <!-- Security Tab -->
          <Card v-if="activeTab === 'security'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Bảo mật tài khoản</h2>
            </div>
            
            <div class="p-6 space-y-8">
              <!-- Change Password -->
              <div>
                <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Đổi mật khẩu</h3>
                <form @submit.prevent="changePassword" class="space-y-4">
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Mật khẩu hiện tại</label>
                    <Input 
                      v-model="passwordForm.currentPassword" 
                      type="password"
                      placeholder="Nhập mật khẩu hiện tại" 
                    />
                  </div>
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Mật khẩu mới</label>
                    <Input 
                      v-model="passwordForm.newPassword" 
                      type="password"
                      placeholder="Nhập mật khẩu mới" 
                    />
                  </div>
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Xác nhận mật khẩu mới</label>
                    <Input 
                      v-model="passwordForm.confirmPassword" 
                      type="password"
                      placeholder="Nhập lại mật khẩu mới" 
                    />
                  </div>
                  <Button type="submit">
                    Đổi mật khẩu
                  </Button>
                </form>
              </div>
              
              <!-- Login History -->
              <div>
                <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Lịch sử đăng nhập</h3>
                <div class="space-y-3">
                  <div v-for="login in loginHistory" :key="login.id" class="flex items-center justify-between p-4 bg-gray-50 dark:bg-gray-800 rounded-lg">
                    <div>
                      <div class="font-medium text-gray-900 dark:text-white">{{ login.device }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">{{ login.location }}</div>
                      <div class="text-sm text-gray-500 dark:text-gray-500">{{ login.time }}</div>
                    </div>
                    <div v-if="login.current" class="px-2 py-1 bg-green-100 dark:bg-green-900 text-green-800 dark:text-green-300 text-xs font-medium rounded-full">
                      Hiện tại
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </Card>

          <!-- Notifications Tab -->
          <Card v-if="activeTab === 'notifications'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Cài đặt thông báo</h2>
            </div>
            
            <div class="p-6">
              <div v-for="category in notificationSettings" :key="category.name" class="mb-8">
                <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">{{ category.name }}</h3>
                <div class="space-y-4">
                  <div v-for="setting in category.settings" :key="setting.id" class="flex items-center justify-between p-4 bg-gray-50 dark:bg-gray-800 rounded-lg">
                    <div>
                      <div class="font-medium text-gray-900 dark:text-white">{{ setting.title }}</div>
                      <div class="text-sm text-gray-600 dark:text-gray-400">{{ setting.description }}</div>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                      <input 
                        v-model="setting.enabled"
                        type="checkbox" 
                        class="sr-only peer"
                      />
                      <div class="w-11 h-6 bg-gray-200 peer-focus:outline-none peer-focus:ring-4 peer-focus:ring-blue-300 dark:peer-focus:ring-blue-800 rounded-full peer dark:bg-gray-700 peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all dark:border-gray-600 peer-checked:bg-blue-600"></div>
                    </label>
                  </div>
                </div>
              </div>
            </div>
          </Card>
        </div>
      </div>
    </main>

    <!-- Avatar Modal -->
    <div v-if="showAvatarModal" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <Card class="w-96">
        <div class="p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Thay đổi ảnh đại diện</h3>
          <div class="text-center mb-6">
            <img :src="userData.avatar" :alt="userData.name" class="w-24 h-24 rounded-full object-cover mx-auto mb-4" />
            <p class="text-sm text-gray-600 dark:text-gray-400">Ảnh đại diện hiện tại</p>
          </div>
          <div class="flex justify-end space-x-3">
            <Button variant="outline" @click="showAvatarModal = false">
              Hủy
            </Button>
            <Button @click="changeAvatar">
              Thay đổi
            </Button>
          </div>
        </div>
      </Card>
    </div>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import Card from '../components/Card.vue'
import Button from '../components/Button.vue'
import Input from '../components/Input.vue'
import { useFormatPrice } from '../composables'

const formatPrice = useFormatPrice()

// User data
const userData = ref({
  id: 1,
  name: 'Nguyễn Văn A',
  firstName: 'Nguyễn Văn',
  lastName: 'A',
  email: 'nguyenvana@email.com',
  phone: '0123456789',
  avatar: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face',
  birthday: '1990-01-01',
  gender: 'male',
  address: '123 Nguyễn Huệ, Q1, TP.HCM',
  joinDate: '2024-01-15'
})

const userStats = ref({
  totalOrders: 12,
  totalSpent: 45000000,
  points: 2450
})

// Tabs
const activeTab = ref('personal')
const tabs = ref([
  { id: 'personal', name: 'Thông tin cá nhân', icon: 'M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z' },
  { id: 'orders', name: 'Đơn hàng', icon: 'M9 5H7a2 2 0 00-2 2v10a2 2 0 002 2h8a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2' },
  { id: 'tracking', name: 'Theo dõi đơn hàng', icon: 'M9 20l-5.447-2.724A1 1 0 013 16.382V5.618a1 1 0 011.447-.894L9 7m0 13l6-3m-6 3V7m6 10l4.553 2.276A1 1 0 0021 18.382V7.618a1 1 0 00-.553-.894L15 4m0 13V4m0 0L9 7' },
  { id: 'security', name: 'Bảo mật', icon: 'M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z' },
  { id: 'notifications', name: 'Thông báo', icon: 'M15 17h5l-5 5v-5zM4.828 7l2.586 2.586a2 2 0 002.828 0L12 7H4.828zM4.828 17l2.586-2.586a2 2 0 012.828 0L12 17H4.828z' }
])

// Profile form
const editMode = ref(false)
const profileForm = ref({
  firstName: userData.value.firstName,
  lastName: userData.value.lastName,
  email: userData.value.email,
  phone: userData.value.phone,
  birthday: userData.value.birthday,
  gender: userData.value.gender,
  address: userData.value.address
})

// Orders
const orderFilter = ref('all')
const orders = ref([
  {
    id: 'ORD001',
    date: '2024-01-15',
    status: 'delivered',
    total: 45000000,
    items: [
      {
        id: 1,
        name: 'MacBook Pro 16" M3 Max',
        specs: 'M3 Max, 32GB RAM, 1TB SSD',
        quantity: 1,
        price: 45000000,
        image: 'https://images.unsplash.com/photo-1517336714730-49ddc499e5f8?w=100&h=100&fit=crop'
      }
    ]
  },
  {
    id: 'ORD002',
    date: '2024-01-10',
    status: 'shipped',
    total: 35000000,
    items: [
      {
        id: 2,
        name: 'Dell XPS 15',
        specs: 'i7, 16GB RAM, 512GB SSD',
        quantity: 1,
        price: 35000000,
        image: 'https://images.unsplash.com/photo-1587825140734-b1376afb077e?w=100&h=100&fit=crop'
      }
    ]
  },
  {
    id: 'ORD003',
    date: '2024-01-05',
    status: 'processing',
    total: 28000000,
    items: [
      {
        id: 3,
        name: 'ASUS ROG Strix G15',
        specs: 'RTX 4060, 16GB RAM, 1TB SSD',
        quantity: 1,
        price: 28000000,
        image: 'https://images.unsplash.com/photo-1542393545-10f5c4017813?w=100&h=100&fit=crop'
      }
    ]
  }
])

const filteredOrders = computed(() => {
  if (orderFilter.value === 'all') return orders.value
  return orders.value.filter(order => order.status === orderFilter.value)
})

// Tracking orders
const selectedOrderId = ref(null)
const trackingOrders = ref([
  {
    id: 'ORD002',
    status: 'shipped',
    estimatedDelivery: '2024-01-20',
    total: 35000000,
    items: [
      {
        id: 2,
        name: 'Dell XPS 15',
        specs: 'i7, 16GB RAM, 512GB SSD',
        quantity: 1,
        price: 35000000,
        image: 'https://images.unsplash.com/photo-1587825140734-b1376afb077e?w=100&h=100&fit=crop'
      }
    ],
    trackingSteps: [
      {
        title: 'Đơn hàng đã được xác nhận',
        description: 'Đơn hàng của bạn đã được xác nhận và đang chuẩn bị',
        time: '10/01/2024 09:30',
        completed: true,
        current: false
      },
      {
        title: 'Đang đóng gói',
        description: 'Sản phẩm đang được đóng gói cẩn thận',
        time: '11/01/2024 14:20',
        completed: true,
        current: false
      },
      {
        title: 'Đã giao cho đơn vị vận chuyển',
        description: 'Đơn hàng đã được giao cho đơn vị vận chuyển',
        time: '12/01/2024 08:15',
        completed: true,
        current: false
      },
      {
        title: 'Đang giao hàng',
        description: 'Đơn hàng đang trên đường giao đến bạn',
        time: '15/01/2024 10:00',
        completed: false,
        current: true
      },
      {
        title: 'Giao hàng thành công',
        description: 'Đơn hàng đã được giao thành công',
        time: '',
        completed: false,
        current: false
      }
    ]
  },
  {
    id: 'ORD003',
    status: 'processing',
    estimatedDelivery: '2024-01-25',
    total: 28000000,
    items: [
      {
        id: 3,
        name: 'ASUS ROG Strix G15',
        specs: 'RTX 4060, 16GB RAM, 1TB SSD',
        quantity: 1,
        price: 28000000,
        image: 'https://images.unsplash.com/photo-1542393545-10f5c4017813?w=100&h=100&fit=crop'
      }
    ],
    trackingSteps: [
      {
        title: 'Đơn hàng đã được xác nhận',
        description: 'Đơn hàng của bạn đã được xác nhận và đang chuẩn bị',
        time: '05/01/2024 14:15',
        completed: true,
        current: false
      },
      {
        title: 'Đang đóng gói',
        description: 'Sản phẩm đang được đóng gói cẩn thận',
        time: '06/01/2024 10:30',
        completed: true,
        current: false
      },
      {
        title: 'Đã giao cho đơn vị vận chuyển',
        description: 'Đơn hàng đã được giao cho đơn vị vận chuyển',
        time: '',
        completed: false,
        current: false
      },
      {
        title: 'Đang giao hàng',
        description: 'Đơn hàng đang trên đường giao đến bạn',
        time: '',
        completed: false,
        current: false
      },
      {
        title: 'Giao hàng thành công',
        description: 'Đơn hàng đã được giao thành công',
        time: '',
        completed: false,
        current: false
      }
    ]
  },
  {
    id: 'ORD004',
    status: 'delivered',
    estimatedDelivery: '2024-01-10',
    total: 45000000,
    items: [
      {
        id: 1,
        name: 'MacBook Pro 16" M3 Max',
        specs: 'M3 Max, 32GB RAM, 1TB SSD',
        quantity: 1,
        price: 45000000,
        image: 'https://images.unsplash.com/photo-1517336714730-49ddc499e5f8?w=100&h=100&fit=crop'
      }
    ],
    trackingSteps: [
      {
        title: 'Đơn hàng đã được xác nhận',
        description: 'Đơn hàng của bạn đã được xác nhận và đang chuẩn bị',
        time: '08/01/2024 09:00',
        completed: true,
        current: false
      },
      {
        title: 'Đang đóng gói',
        description: 'Sản phẩm đang được đóng gói cẩn thận',
        time: '08/01/2024 15:30',
        completed: true,
        current: false
      },
      {
        title: 'Đã giao cho đơn vị vận chuyển',
        description: 'Đơn hàng đã được giao cho đơn vị vận chuyển',
        time: '09/01/2024 08:00',
        completed: true,
        current: false
      },
      {
        title: 'Đang giao hàng',
        description: 'Đơn hàng đang trên đường giao đến bạn',
        time: '09/01/2024 14:20',
        completed: true,
        current: false
      },
      {
        title: 'Giao hàng thành công',
        description: 'Đơn hàng đã được giao thành công',
        time: '10/01/2024 10:15',
        completed: true,
        current: false
      }
    ]
  }
])

// Security
const passwordForm = ref({
  currentPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const loginHistory = ref([
  {
    id: 1,
    device: 'Chrome trên Windows',
    location: 'Hồ Chí Minh, Việt Nam',
    time: 'Hôm nay, 14:30',
    current: true
  },
  {
    id: 2,
    device: 'Safari trên iPhone',
    location: 'Hồ Chí Minh, Việt Nam',
    time: 'Hôm qua, 20:15',
    current: false
  },
  {
    id: 3,
    device: 'Chrome trên Windows',
    location: 'Hồ Chí Minh, Việt Nam',
    time: '2 ngày trước, 09:45',
    current: false
  }
])

// Notifications
const notificationSettings = ref([
  {
    name: 'Đơn hàng',
    settings: [
      {
        id: 'order_confirmed',
        title: 'Xác nhận đơn hàng',
        description: 'Nhận thông báo khi đơn hàng được xác nhận',
        enabled: true
      },
      {
        id: 'order_shipped',
        title: 'Đơn hàng đã giao',
        description: 'Nhận thông báo khi đơn hàng được giao',
        enabled: true
      },
      {
        id: 'order_delivered',
        title: 'Giao hàng thành công',
        description: 'Nhận thông báo khi giao hàng thành công',
        enabled: true
      }
    ]
  },
  {
    name: 'Khuyến mãi',
    settings: [
      {
        id: 'promotions',
        title: 'Khuyến mãi đặc biệt',
        description: 'Nhận thông báo về các chương trình khuyến mãi',
        enabled: true
      },
      {
        id: 'new_products',
        title: 'Sản phẩm mới',
        description: 'Nhận thông báo về sản phẩm mới',
        enabled: false
      }
    ]
  },
  {
    name: 'Tài khoản',
    settings: [
      {
        id: 'security_alerts',
        title: 'Cảnh báo bảo mật',
        description: 'Nhận thông báo về các hoạt động bảo mật',
        enabled: true
      },
      {
        id: 'account_updates',
        title: 'Cập nhật tài khoản',
        description: 'Nhận thông báo về thay đổi tài khoản',
        enabled: true
      }
    ]
  }
])

// Avatar modal
const showAvatarModal = ref(false)

// Methods
const formatDate = (date: string) => {
  return new Date(date).toLocaleDateString('vi-VN')
}

const getStatusClass = (status: string) => {
  const classes = {
    pending: 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-300',
    processing: 'bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-300',
    shipped: 'bg-purple-100 text-purple-800 dark:bg-purple-900 dark:text-purple-300',
    delivered: 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-300',
    cancelled: 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-300'
  }
  return classes[status as keyof typeof classes] || classes.pending
}

const getStatusText = (status: string) => {
  const texts = {
    pending: 'Chờ xử lý',
    processing: 'Đang xử lý',
    shipped: 'Đang giao',
    delivered: 'Đã giao',
    cancelled: 'Đã hủy'
  }
  return texts[status as keyof typeof texts] || status
}

const updateProfile = () => {
  // Update user data
  userData.value.firstName = profileForm.value.firstName
  userData.value.lastName = profileForm.value.lastName
  userData.value.name = `${profileForm.value.firstName} ${profileForm.value.lastName}`
  userData.value.email = profileForm.value.email
  userData.value.phone = profileForm.value.phone
  userData.value.birthday = profileForm.value.birthday
  userData.value.gender = profileForm.value.gender
  userData.value.address = profileForm.value.address
  
  // Save to localStorage
  localStorage.setItem('user', JSON.stringify(userData.value))
  
  editMode.value = false
  alert('Cập nhật thông tin thành công!')
}

const changePassword = () => {
  if (passwordForm.value.newPassword !== passwordForm.value.confirmPassword) {
    alert('Mật khẩu xác nhận không khớp!')
    return
  }
  
  alert('Đổi mật khẩu thành công!')
  passwordForm.value = {
    currentPassword: '',
    newPassword: '',
    confirmPassword: ''
  }
}

const changeAvatar = () => {
  // Demo: change to a random avatar
  const avatars = [
    'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face',
    'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop&crop=face',
    'https://images.unsplash.com/photo-1494790108755-2616b612b786?w=150&h=150&fit=crop&crop=face',
    'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150&h=150&fit=crop&crop=face'
  ]
  
  userData.value.avatar = avatars[Math.floor(Math.random() * avatars.length)]
  localStorage.setItem('user', JSON.stringify(userData.value))
  showAvatarModal.value = false
  alert('Thay đổi ảnh đại diện thành công!')
}

const selectOrderForTracking = (orderId: string) => {
  selectedOrderId.value = selectedOrderId.value === orderId ? null : orderId
}

const getSelectedOrder = () => {
  return trackingOrders.value.find(order => order.id === selectedOrderId.value)
}

// Initialize dark mode and load user data on mount
onMounted(() => {
  const savedTheme = localStorage.getItem('theme')
  const htmlElement = document.documentElement
  
  if (savedTheme === 'dark') {
    htmlElement.classList.add('dark')
    htmlElement.style.colorScheme = 'dark'
    htmlElement.style.backgroundColor = '#111827'
  }
  
  // Load user data from localStorage if available
  const savedUser = localStorage.getItem('user')
  if (savedUser) {
    const user = JSON.parse(savedUser)
    userData.value = { ...userData.value, ...user }
    profileForm.value = {
      firstName: user.firstName || user.name?.split(' ')[0] || '',
      lastName: user.lastName || user.name?.split(' ').slice(1).join(' ') || '',
      email: user.email || '',
      phone: user.phone || '',
      birthday: user.birthday || '',
      gender: user.gender || '',
      address: user.address || ''
    }
  }
})
</script>