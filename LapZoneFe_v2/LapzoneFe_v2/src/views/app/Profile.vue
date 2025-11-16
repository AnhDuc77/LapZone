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
                <div v-if="userData?.avatarUrl" class="w-24 h-24 rounded-full overflow-hidden border-4 border-white dark:border-gray-800 shadow-lg">
                  <img :src="userData.avatarUrl" :alt="userData.name" class="w-full h-full object-cover" />
                </div>
                <div v-else class="w-24 h-24 rounded-full bg-gradient-to-br from-blue-500 to-purple-600 flex items-center justify-center text-white text-3xl font-bold border-4 border-white dark:border-gray-800 shadow-lg">
                  {{ userInitials }}
                </div>
                <button 
                  @click="showAvatarUpload = true"
                  class="absolute -bottom-2 -right-2 w-8 h-8 bg-blue-600 hover:bg-blue-700 text-white rounded-full flex items-center justify-center shadow-lg transition-colors duration-200"
                  title="Đổi avatar"
                >
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.232 5.232l3.536 3.536m-2.036-5.036a2.5 2.5 0 113.536 3.536L6.5 21.036H3v-3.572L16.732 3.732z"></path>
                  </svg>
                </button>
              </div>
              
              <!-- User Info -->
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-1">{{ userData?.name || 'Người dùng' }}</h3>
              <p class="text-gray-600 dark:text-gray-400 mb-4">{{ userData?.email || '' }}</p>
              <div v-if="userData?.role" class="inline-flex items-center px-3 py-1 rounded-full text-xs font-medium" :class="getRoleBadgeClass(userData.role)">
                {{ getRoleText(userData.role) }}
              </div>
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
                  <component :is="tab.icon" class="w-5 h-5 mr-3" />
                  {{ tab.name }}
                </button>
              </nav>
            </div>
          </Card>
        </div>

        <!-- Main Content -->
        <div class="lg:col-span-3">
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
                >
                  {{ editMode ? 'Hủy' : 'Chỉnh sửa' }}
                </Button>
              </div>
            </div>
            
            <div class="p-6">
              <form @submit.prevent="updateProfile" class="space-y-6">
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Họ và tên</label>
                  <Input 
                    v-model="profileForm.name" 
                    :disabled="!editMode"
                    placeholder="Nhập họ và tên" 
                  />
                </div>
                
                <div>
                  <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Email</label>
                  <Input 
                    v-model="profileForm.email" 
                    type="email"
                    :disabled="true"
                    placeholder="Nhập email" 
                  />
                  <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">Email không thể thay đổi</p>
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
                
                <!-- Address Section -->
                <div class="space-y-3">
                  <p class="text-sm font-medium text-gray-700 dark:text-gray-400">Địa chỉ</p>
                  
                  <!-- Province -->
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                      Tỉnh/Thành phố
                    </label>
                    <select
                      v-model="selectedProvince"
                      @change="loadDistricts"
                      :disabled="!editMode || isLoadingAddresses"
                      class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    >
                      <option :value="null">Chọn tỉnh/thành phố</option>
                      <option v-for="province in provinces" :key="province.provinceCode" :value="province">
                        {{ province.provinceName }}
                      </option>
                    </select>
                  </div>
                  
                  <!-- District -->
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                      Quận/Huyện
                    </label>
                    <select
                      v-model="selectedDistrict"
                      @change="loadWards"
                      :disabled="!editMode || !selectedProvince || isLoadingAddresses"
                      class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    >
                      <option :value="null">Chọn quận/huyện</option>
                      <option v-for="district in districts" :key="district.districtCode" :value="district">
                        {{ district.districtName }}
                      </option>
                    </select>
                  </div>
                  
                  <!-- Ward -->
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                      Phường/Xã
                    </label>
                    <select
                      v-model="selectedWard"
                      :disabled="!editMode || !selectedDistrict || isLoadingAddresses"
                      class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    >
                      <option :value="null">Chọn phường/xã</option>
                      <option v-for="ward in wards" :key="ward.wardCode" :value="ward">
                        {{ ward.wardName }}
                      </option>
                    </select>
                  </div>
                  
                  <!-- Street Address -->
                  <div>
                    <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                      Địa chỉ chi tiết
                    </label>
                    <input
                      v-model="streetAddress"
                      type="text"
                      :disabled="!editMode"
                      placeholder="Số nhà, tên đường..."
                      class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:opacity-50 disabled:cursor-not-allowed"
                    />
                  </div>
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
                <select 
                  v-model="orderFilter"
                  class="px-3 py-1 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-800 text-gray-900 dark:text-white text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
                  <option value="all">Tất cả</option>
                  <option value="PENDING">Chờ xử lý</option>
                  <option value="PROCESSING">Đang xử lý</option>
                  <option value="SHIPPED">Đang giao</option>
                  <option value="DELIVERED">Đã giao</option>
                  <option value="CANCELLED">Đã hủy</option>
                </select>
              </div>
            </div>
            
            <div v-if="orders.length === 0" class="p-12 text-center">
              <div class="w-24 h-24 bg-gray-100 dark:bg-gray-800 rounded-full flex items-center justify-center mx-auto mb-6">
                <svg class="w-12 h-12 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z"></path>
                </svg>
              </div>
              <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-2">Chưa có đơn hàng</h3>
              <p class="text-gray-600 dark:text-gray-400 mb-6">Bạn chưa có đơn hàng nào</p>
              <Button @click="$router.push('/app/products')">
                Mua sắm ngay
              </Button>
            </div>
            
            <div v-else class="divide-y divide-gray-200 dark:divide-gray-800">
              <div v-for="order in filteredOrders" :key="order.id" class="p-6">
                <div class="flex items-center justify-between mb-4">
                  <div>
                    <h3 class="text-lg font-semibold text-gray-900 dark:text-white">Đơn hàng #{{ order.orderNumber }}</h3>
                    <p class="text-sm text-gray-600 dark:text-gray-400">{{ formatDate(order.createdAt) }}</p>
                  </div>
                  <div class="text-right">
                    <div class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(order.total) }}</div>
                    <span :class="['inline-flex px-2 py-1 text-xs font-medium rounded-full mt-1', getStatusClass(order.status)]">
                      {{ getStatusText(order.status) }}
                    </span>
                  </div>
                </div>
                
                <div v-if="order.items && order.items.length > 0" class="space-y-3">
                  <div v-for="item in order.items" :key="item.id" class="flex items-center space-x-4">
                    <div class="w-16 h-16 bg-gray-200 dark:bg-gray-700 rounded-lg flex items-center justify-center flex-shrink-0">
                      <svg class="w-8 h-8 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                      </svg>
                    </div>
                    <div class="flex-1">
                      <h4 class="font-medium text-gray-900 dark:text-white">{{ item.productName }}</h4>
                      <p class="text-sm text-gray-600 dark:text-gray-400">Số lượng: {{ item.quantity }}</p>
                    </div>
                    <div class="text-right">
                      <div class="font-semibold text-gray-900 dark:text-white">{{ formatPrice(item.price) }}</div>
                    </div>
                  </div>
                </div>
                
                <div class="mt-4 flex justify-end space-x-3">
                  <Button variant="outline" size="sm" @click="viewOrderDetail(order.id)">
                    Xem chi tiết
                  </Button>
                  <Button 
                    v-if="order.status === 'DELIVERED' && order.items && order.items.length > 0" 
                    size="sm"
                    @click="$router.push(`/app/products/${order.items[0].productId}`)"
                  >
                    Mua lại
                  </Button>
                  <Button 
                    v-if="canCancelOrder(order.status)" 
                    variant="danger" 
                    size="sm"
                    @click="handleCancelOrder(order.id, order.orderNumber)"
                  >
                    Hủy đơn
                  </Button>
                </div>
              </div>
            </div>
          </Card>

          <!-- Order Detail Modal -->
          <div v-if="selectedOrder" class="fixed inset-0 z-50 overflow-y-auto" @click.self="closeOrderDetail">
            <div class="flex items-center justify-center min-h-screen px-4 pt-4 pb-20 text-center sm:block sm:p-0">
              <div class="fixed inset-0 transition-opacity bg-gray-500 bg-opacity-75" @click="closeOrderDetail"></div>
              
              <div class="inline-block align-bottom bg-white dark:bg-gray-800 rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-4xl sm:w-full">
                <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-700 flex items-center justify-between">
                  <h3 class="text-xl font-semibold text-gray-900 dark:text-white">
                    Chi tiết đơn hàng #{{ selectedOrder.orderNumber }}
                  </h3>
                  <button @click="closeOrderDetail" class="text-gray-400 hover:text-gray-500 dark:hover:text-gray-300">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
                    </svg>
                  </button>
                </div>
                
                <div class="px-6 py-4 max-h-[70vh] overflow-y-auto">
                  <!-- Order Info -->
                  <div class="grid grid-cols-2 gap-6 mb-6">
                    <div>
                      <h4 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-2">Thông tin đơn hàng</h4>
                      <p class="text-sm text-gray-900 dark:text-white">Mã đơn: {{ selectedOrder.orderNumber }}</p>
                      <p class="text-sm text-gray-900 dark:text-white">Ngày đặt: {{ formatDate(selectedOrder.createdAt) }}</p>
                      <p class="text-sm text-gray-900 dark:text-white">
                        Trạng thái: 
                        <span :class="['inline-flex px-2 py-1 text-xs font-medium rounded-full', getStatusClass(selectedOrder.status)]">
                          {{ getStatusText(selectedOrder.status) }}
                        </span>
                      </p>
                    </div>
                    <div>
                      <h4 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-2">Thông tin giao hàng</h4>
                      <p class="text-sm text-gray-900 dark:text-white">{{ selectedOrder.shippingName }}</p>
                      <p class="text-sm text-gray-900 dark:text-white">{{ selectedOrder.shippingPhone }}</p>
                      <p class="text-sm text-gray-900 dark:text-white">{{ selectedOrder.shippingAddress }}</p>
                    </div>
                  </div>

                  <!-- Order Items -->
                  <div class="mb-6">
                    <h4 class="text-sm font-medium text-gray-500 dark:text-gray-400 mb-3">Sản phẩm</h4>
                    <div class="space-y-3">
                      <div v-for="item in selectedOrder.items" :key="item.id" class="flex items-center space-x-4 p-3 bg-gray-50 dark:bg-gray-700 rounded-lg">
                        <div class="w-16 h-16 bg-gray-200 dark:bg-gray-600 rounded-lg flex items-center justify-center flex-shrink-0 overflow-hidden">
                          <img v-if="item.productImage" :src="item.productImage" :alt="item.productName" class="w-full h-full object-cover" />
                          <svg v-else class="w-8 h-8 text-gray-400 dark:text-gray-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path>
                          </svg>
                        </div>
                        <div class="flex-1">
                          <h5 class="font-medium text-gray-900 dark:text-white">{{ item.productName }}</h5>
                          <p class="text-sm text-gray-600 dark:text-gray-400">Số lượng: {{ item.quantity }}</p>
                        </div>
                        <div class="text-right">
                          <div class="font-semibold text-gray-900 dark:text-white">{{ formatPrice(item.price) }}</div>
                          <div class="text-sm text-gray-600 dark:text-gray-400">Tổng: {{ formatPrice(item.subtotal) }}</div>
                        </div>
                      </div>
                    </div>
                  </div>

                  <!-- Order Summary -->
                  <div class="border-t border-gray-200 dark:border-gray-700 pt-4">
                    <div class="space-y-2">
                      <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                        <span>Tạm tính</span>
                        <span>{{ formatPrice(selectedOrder.total - selectedOrder.shippingFee + selectedOrder.discount) }}</span>
                      </div>
                      <div class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                        <span>Phí vận chuyển</span>
                        <span>{{ formatPrice(selectedOrder.shippingFee) }}</span>
                      </div>
                      <div v-if="selectedOrder.discount > 0" class="flex justify-between text-sm text-gray-600 dark:text-gray-400">
                        <span>Giảm giá</span>
                        <span class="text-green-600 dark:text-green-400">-{{ formatPrice(selectedOrder.discount) }}</span>
                      </div>
                      <div class="flex justify-between text-lg font-bold text-gray-900 dark:text-white pt-2 border-t border-gray-200 dark:border-gray-700">
                        <span>Tổng cộng</span>
                        <span>{{ formatPrice(selectedOrder.total) }}</span>
                      </div>
                    </div>
                  </div>
                </div>
                
                <div class="px-6 py-4 border-t border-gray-200 dark:border-gray-700 flex justify-end space-x-3">
                  <Button variant="outline" @click="closeOrderDetail">Đóng</Button>
                  <Button 
                    v-if="canCancelOrder(selectedOrder.status)" 
                    variant="danger" 
                    @click="handleCancelOrder(selectedOrder.id, selectedOrder.orderNumber)"
                  >
                    Hủy đơn
                  </Button>
                </div>
              </div>
            </div>
          </div>

          <!-- Settings Tab -->
          <Card v-if="activeTab === 'settings'">
            <div class="px-6 py-5 border-b border-gray-200 dark:border-gray-800">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">Cài đặt</h2>
            </div>
            
            <div class="p-6 space-y-6">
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
                  <div class="flex justify-end">
                    <Button type="submit">
                      Đổi mật khẩu
                    </Button>
                  </div>
                </form>
              </div>

              <!-- Logout -->
              <div class="border-t border-gray-200 dark:border-gray-800 pt-6">
                <Button variant="danger" @click="handleLogout" class="w-full">
                  Đăng xuất
                </Button>
              </div>
            </div>
          </Card>
        </div>
      </div>
    </main>

    <!-- Avatar Upload Modal -->
    <div v-if="showAvatarUpload" class="fixed inset-0 bg-black/50 dark:bg-black/70 flex items-center justify-center z-50" @click="showAvatarUpload = false">
      <Card class="w-96 max-w-full mx-4" @click.stop>
        <div class="p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">Đổi ảnh đại diện</h3>
          
          <div class="mb-6">
            <div v-if="avatarPreview" class="mb-4">
              <img :src="avatarPreview" alt="Preview" class="w-32 h-32 rounded-full object-cover mx-auto border-4 border-gray-200 dark:border-gray-700" />
            </div>
            <div v-else-if="userData?.avatarUrl" class="mb-4">
              <img :src="userData.avatarUrl" alt="Current" class="w-32 h-32 rounded-full object-cover mx-auto border-4 border-gray-200 dark:border-gray-700" />
            </div>
            <div v-else class="mb-4">
              <div class="w-32 h-32 rounded-full bg-gradient-to-br from-blue-500 to-purple-600 flex items-center justify-center text-white text-4xl font-bold mx-auto border-4 border-gray-200 dark:border-gray-700">
                {{ userInitials }}
              </div>
            </div>
            
            <label class="block">
              <input
                type="file"
                ref="avatarInput"
                @change="handleAvatarSelect"
                accept="image/*"
                class="hidden"
              />
              <div class="w-full px-4 py-3 border-2 border-dashed border-gray-300 dark:border-gray-600 rounded-lg text-center cursor-pointer hover:border-blue-500 dark:hover:border-blue-400 transition-colors">
                <svg class="w-8 h-8 text-gray-400 dark:text-gray-500 mx-auto mb-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"></path>
                </svg>
                <p class="text-sm text-gray-600 dark:text-gray-400">Chọn ảnh đại diện</p>
                <p class="text-xs text-gray-500 dark:text-gray-500 mt-1">JPG, PNG (tối đa 5MB)</p>
              </div>
            </label>
          </div>
          
          <div class="flex justify-end space-x-3">
            <Button variant="outline" @click="showAvatarUpload = false">
              Hủy
            </Button>
            <Button @click="uploadAvatar" :disabled="!selectedAvatarFile || isUploadingAvatar">
              {{ isUploadingAvatar ? 'Đang tải...' : 'Lưu' }}
            </Button>
          </div>
        </div>
      </Card>
    </div>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import Header from '@/components/app/Header.vue'
import Footer from '@/components/app/Footer.vue'
import Card from '@/components/app/Card.vue'
import Button from '@/components/app/Button.vue'
import Input from '@/components/app/Input.vue'
import { useFormatPrice, useTheme, useToast, useConfirm } from '@/composables'
import { authService, userService, addressService, orderService, type AddressDto } from '@/services'
import type { User, Order } from '@/types'

const router = useRouter()
const formatPrice = useFormatPrice()
const { initTheme } = useTheme()
const toast = useToast()
const { confirm } = useConfirm()

const activeTab = ref('personal')
const editMode = ref(false)
const orderFilter = ref('all')

const userData = ref<User | null>(null)
const orders = ref<Order[]>([])
const selectedOrder = ref<Order | null>(null)

// Address fields
const provinces = ref<AddressDto[]>([])
const districts = ref<AddressDto[]>([])
const wards = ref<AddressDto[]>([])
const selectedProvince = ref<AddressDto | null>(null)
const selectedDistrict = ref<AddressDto | null>(null)
const selectedWard = ref<AddressDto | null>(null)
const streetAddress = ref('')
const isLoadingAddresses = ref(false)

// Avatar upload
const showAvatarUpload = ref(false)
const selectedAvatarFile = ref<File | null>(null)
const avatarPreview = ref<string | null>(null)
const avatarInput = ref<HTMLInputElement | null>(null)
const isUploadingAvatar = ref(false)

const profileForm = ref({
  name: '',
  email: '',
  phone: ''
})

const passwordForm = ref({
  currentPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const tabs = [
  { id: 'personal', name: 'Thông tin cá nhân', icon: 'svg' },
  { id: 'orders', name: 'Đơn hàng', icon: 'svg' },
  { id: 'settings', name: 'Cài đặt', icon: 'svg' }
]

const userInitials = computed(() => {
  if (!userData.value?.name) return 'U'
  const names = userData.value.name.split(' ')
  if (names.length >= 2) {
    return (names[0][0] + names[names.length - 1][0]).toUpperCase()
  }
  return userData.value.name[0].toUpperCase()
})

const filteredOrders = computed(() => {
  if (orderFilter.value === 'all') return orders.value
  return orders.value.filter(order => order.status === orderFilter.value)
})

const getRoleBadgeClass = (role: string) => {
  switch (role) {
    case 'ADMIN':
      return 'bg-red-100 dark:bg-red-900 text-red-700 dark:text-red-300'
    case 'EMPLOYEE':
      return 'bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300'
    default:
      return 'bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300'
  }
}

const getRoleText = (role: string) => {
  switch (role) {
    case 'ADMIN':
      return 'Quản trị viên'
    case 'EMPLOYEE':
      return 'Nhân viên'
    default:
      return 'Khách hàng'
  }
}

const getStatusClass = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'bg-yellow-100 dark:bg-yellow-900 text-yellow-700 dark:text-yellow-300'
    case 'PROCESSING':
      return 'bg-blue-100 dark:bg-blue-900 text-blue-700 dark:text-blue-300'
    case 'SHIPPED':
      return 'bg-purple-100 dark:bg-purple-900 text-purple-700 dark:text-purple-300'
    case 'DELIVERED':
      return 'bg-green-100 dark:bg-green-900 text-green-700 dark:text-green-300'
    case 'CANCELLED':
      return 'bg-red-100 dark:bg-red-900 text-red-700 dark:text-red-300'
    default:
      return 'bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300'
  }
}

const getStatusText = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'Chờ xử lý'
    case 'PROCESSING':
      return 'Đang xử lý'
    case 'SHIPPED':
      return 'Đang giao'
    case 'DELIVERED':
      return 'Đã giao'
    case 'CANCELLED':
      return 'Đã hủy'
    default:
      return status
  }
}

const formatDate = (dateString?: string) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleDateString('vi-VN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  })
}

const canCancelOrder = (status: string): boolean => {
  return status === 'PENDING' || status === 'PROCESSING'
}

const viewOrderDetail = async (orderId: number) => {
  try {
    const order = await orderService.getOrderById(orderId)
    selectedOrder.value = order
  } catch (error: any) {
    console.error('Error loading order detail:', error)
    toast.error(error.message || 'Không thể tải chi tiết đơn hàng')
  }
}

const closeOrderDetail = () => {
  selectedOrder.value = null
}

const handleCancelOrder = async (orderId: number, orderNumber: string) => {
  const confirmed = await confirm({
    title: 'Xác nhận hủy đơn hàng',
    message: `Bạn có chắc muốn hủy đơn hàng #${orderNumber}?`,
    confirmText: 'Hủy đơn',
    cancelText: 'Không',
    type: 'danger'
  })
  
  if (!confirmed) return
  
  try {
    await orderService.cancelOrder(orderId)
    toast.success('Đã hủy đơn hàng thành công')
    await loadOrders()
    closeOrderDetail()
  } catch (error: any) {
    console.error('Error cancelling order:', error)
    toast.error(error.message || 'Không thể hủy đơn hàng')
  }
}

const loadProvinces = async () => {
  try {
    isLoadingAddresses.value = true
    provinces.value = await addressService.getProvinces()
  } catch (error) {
    console.error('Error loading provinces:', error)
    toast.error('Không thể tải danh sách tỉnh/thành phố')
  } finally {
    isLoadingAddresses.value = false
  }
}

const loadDistricts = async () => {
  if (!selectedProvince.value) {
    districts.value = []
    wards.value = []
    selectedDistrict.value = null
    selectedWard.value = null
    return
  }
  
  try {
    isLoadingAddresses.value = true
    districts.value = await addressService.getDistricts(selectedProvince.value.provinceCode)
    wards.value = []
    selectedDistrict.value = null
    selectedWard.value = null
  } catch (error) {
    console.error('Error loading districts:', error)
    toast.error('Không thể tải danh sách quận/huyện')
  } finally {
    isLoadingAddresses.value = false
  }
}

const loadWards = async () => {
  if (!selectedDistrict.value) {
    wards.value = []
    selectedWard.value = null
    return
  }
  
  try {
    isLoadingAddresses.value = true
    wards.value = await addressService.getWards(selectedDistrict.value.districtCode)
    selectedWard.value = null
  } catch (error) {
    console.error('Error loading wards:', error)
    toast.error('Không thể tải danh sách phường/xã')
  } finally {
    isLoadingAddresses.value = false
  }
}

const loadUserData = async () => {
  try {
    console.log('Loading user data...')
    const user = await userService.getCurrentUser()
    console.log('User data loaded:', user)
    
    if (!user) {
      toast.error('Không tìm thấy thông tin người dùng')
      return
    }
    
    userData.value = user
    profileForm.value = {
      name: user.name || '',
      email: user.email || '',
      phone: user.phone || ''
    }
    
    // Load user addresses
    try {
      const addresses = await addressService.getUserAddresses()
      console.log('User addresses loaded:', addresses)
      
      if (addresses && addresses.length > 0) {
        const defaultAddress = addresses.find(a => a.isDefault) || addresses[0]
        if (defaultAddress) {
          // Wait for provinces to load if not already loaded
          if (provinces.value.length === 0) {
            await loadProvinces()
          }
          
          // Find province
          const province = provinces.value.find(p => p.provinceCode === defaultAddress.provinceCode)
          if (province) {
            selectedProvince.value = province
            await loadDistricts()
            
            // Find district
            const district = districts.value.find(d => d.districtCode === defaultAddress.districtCode)
            if (district) {
              selectedDistrict.value = district
              await loadWards()
              
              // Find ward
              const ward = wards.value.find(w => w.wardCode === defaultAddress.wardCode)
              if (ward) {
                selectedWard.value = ward
              }
            }
          }
          streetAddress.value = defaultAddress.streetAddress || ''
        }
      }
    } catch (addressError: any) {
      console.error('Error loading addresses:', addressError)
      // Don't show error for addresses, just continue
    }
  } catch (error: any) {
    console.error('Error loading user data:', error)
    toast.error(error.message || 'Không thể tải thông tin người dùng')
  }
}

const loadOrders = async () => {
  try {
    console.log('Loading orders...')
    const response = await orderService.getUserOrders(0, 10)
    console.log('Orders loaded:', response)
    orders.value = response.content || []
  } catch (error: any) {
    console.error('Error loading orders:', error)
    toast.error(error.message || 'Không thể tải danh sách đơn hàng')
    orders.value = [] // Set empty array on error
  }
}

const updateProfile = async () => {
  try {
    const updatedUser = await userService.updateProfile({
      name: profileForm.value.name,
      phone: profileForm.value.phone
    })
    
    // Update address if provided
    if (selectedProvince.value && selectedDistrict.value && selectedWard.value) {
      const addresses = await addressService.getUserAddresses()
      const existingAddress = addresses.find(a => a.isDefault)
      
      const addressData = {
        provinceCode: selectedProvince.value.provinceCode,
        provinceName: selectedProvince.value.provinceName,
        districtCode: selectedDistrict.value.districtCode,
        districtName: selectedDistrict.value.districtName,
        wardCode: selectedWard.value.wardCode,
        wardName: selectedWard.value.wardName,
        streetAddress: streetAddress.value || undefined,
        isDefault: true
      }
      
      if (existingAddress) {
        await addressService.updateAddress(existingAddress.id!, addressData)
      } else {
        await addressService.createAddress(addressData)
      }
    }
    
    userData.value = updatedUser
    const token = authService.getToken()
    if (token) {
      authService.saveAuthData(token, updatedUser)
    }
    toast.success('Cập nhật thông tin thành công!')
    editMode.value = false
  } catch (error: any) {
    toast.error(error.message || 'Cập nhật thông tin thất bại')
  }
}

const changePassword = async () => {
  if (passwordForm.value.newPassword !== passwordForm.value.confirmPassword) {
    toast.error('Mật khẩu mới và xác nhận mật khẩu không khớp!')
    return
  }
  
  try {
    await userService.changePassword({
      currentPassword: passwordForm.value.currentPassword,
      newPassword: passwordForm.value.newPassword
    })
    toast.success('Đổi mật khẩu thành công!')
    passwordForm.value = {
      currentPassword: '',
      newPassword: '',
      confirmPassword: ''
    }
  } catch (error: any) {
    toast.error(error.message || 'Đổi mật khẩu thất bại')
  }
}

const handleAvatarSelect = (event: Event) => {
  const target = event.target as HTMLInputElement
  const file = target.files?.[0]
  
  if (file) {
    if (file.size > 5 * 1024 * 1024) {
      toast.error('Kích thước file không được vượt quá 5MB')
      return
    }
    
    if (!file.type.startsWith('image/')) {
      toast.error('File phải là hình ảnh')
      return
    }
    
    selectedAvatarFile.value = file
    const reader = new FileReader()
    reader.onload = (e) => {
      avatarPreview.value = e.target?.result as string
    }
    reader.readAsDataURL(file)
  }
}

const uploadAvatar = async () => {
  if (!selectedAvatarFile.value) return
  
  try {
    isUploadingAvatar.value = true
    const avatarUrl = await userService.uploadAvatar(selectedAvatarFile.value)
    
    const updatedUser = await userService.updateProfile({ avatarUrl })
    userData.value = updatedUser
    const token = authService.getToken()
    if (token) {
      authService.saveAuthData(token, updatedUser)
    }
    
    toast.success('Đổi ảnh đại diện thành công!')
    showAvatarUpload.value = false
    selectedAvatarFile.value = null
    avatarPreview.value = null
    if (avatarInput.value) {
      avatarInput.value.value = ''
    }
  } catch (error: any) {
    toast.error(error.message || 'Đổi ảnh đại diện thất bại')
  } finally {
    isUploadingAvatar.value = false
  }
}

onMounted(async () => {
  initTheme()
  
  if (!authService.isAuthenticated()) {
    toast.error('Vui lòng đăng nhập để xem hồ sơ')
    router.push('/app/login')
    return
  }
  
  console.log('Profile page mounted, loading data...')
  
  // Load provinces first (needed for address loading)
  try {
    await loadProvinces()
  } catch (error) {
    console.error('Error loading provinces:', error)
  }
  
  // Then load user data and orders in parallel
  try {
    await Promise.all([
      loadUserData(),
      loadOrders()
    ])
  } catch (error) {
    console.error('Error loading profile data:', error)
    // Individual errors are already handled in each function
  }
})
</script>

