<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <Header />
    
    <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <!-- Hero Section -->
      <div class="text-center mb-16">
        <h1 class="text-4xl font-bold text-gray-900 dark:text-white mb-4">
          Chính sách LapZone
        </h1>
        <p class="text-xl text-gray-600 dark:text-gray-300 max-w-3xl mx-auto">
          Chúng tôi cam kết mang đến dịch vụ tốt nhất với các chính sách minh bạch và công bằng cho khách hàng.
        </p>
      </div>

      <!-- Policies Grid -->
      <div class="grid lg:grid-cols-2 gap-8 mb-16">
        <!-- Return Policy -->
        <Card class="p-8">
          <div class="flex items-center mb-6">
            <div class="w-12 h-12 bg-green-100 dark:bg-green-900 rounded-lg flex items-center justify-center mr-4">
              <svg class="w-6 h-6 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Chính sách đổi trả</h2>
          </div>
          <div class="space-y-4 text-gray-600 dark:text-gray-300">
            <p><strong class="text-gray-900 dark:text-white">Thời gian đổi trả:</strong> 30 ngày kể từ ngày mua hàng</p>
            <p><strong class="text-gray-900 dark:text-white">Điều kiện:</strong> Sản phẩm còn nguyên vẹn, có đầy đủ phụ kiện và hóa đơn</p>
            <p><strong class="text-gray-900 dark:text-white">Phí đổi trả:</strong> Miễn phí nếu sản phẩm có lỗi từ nhà sản xuất</p>
            <p><strong class="text-gray-900 dark:text-white">Hình thức hoàn tiền:</strong> Hoàn tiền qua tài khoản ngân hàng hoặc ví điện tử</p>
          </div>
        </Card>

        <!-- Warranty Policy -->
        <Card class="p-8">
          <div class="flex items-center mb-6">
            <div class="w-12 h-12 bg-blue-100 dark:bg-blue-900 rounded-lg flex items-center justify-center mr-4">
              <svg class="w-6 h-6 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z"></path>
              </svg>
            </div>
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Chính sách bảo hành</h2>
          </div>
          <div class="space-y-4 text-gray-600 dark:text-gray-300">
            <p><strong class="text-gray-900 dark:text-white">Thời gian bảo hành:</strong> 12-24 tháng tùy theo sản phẩm</p>
            <p><strong class="text-gray-900 dark:text-white">Phạm vi bảo hành:</strong> Lỗi phần cứng từ nhà sản xuất</p>
            <p><strong class="text-gray-900 dark:text-white">Địa điểm bảo hành:</strong> Tất cả cửa hàng LapZone trên toàn quốc</p>
            <p><strong class="text-gray-900 dark:text-white">Thời gian sửa chữa:</strong> 7-14 ngày làm việc</p>
          </div>
        </Card>

        <!-- Privacy Policy -->
        <Card class="p-8">
          <div class="flex items-center mb-6">
            <div class="w-12 h-12 bg-purple-100 dark:bg-purple-900 rounded-lg flex items-center justify-center mr-4">
              <svg class="w-6 h-6 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z"></path>
              </svg>
            </div>
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Chính sách bảo mật</h2>
          </div>
          <div class="space-y-4 text-gray-600 dark:text-gray-300">
            <p><strong class="text-gray-900 dark:text-white">Thu thập thông tin:</strong> Chỉ thu thập thông tin cần thiết để phục vụ khách hàng</p>
            <p><strong class="text-gray-900 dark:text-white">Bảo vệ dữ liệu:</strong> Mã hóa SSL và các biện pháp bảo mật tiên tiến</p>
            <p><strong class="text-gray-900 dark:text-white">Chia sẻ thông tin:</strong> Không chia sẻ thông tin cá nhân với bên thứ ba</p>
            <p><strong class="text-gray-900 dark:text-white">Quyền của khách hàng:</strong> Có thể yêu cầu xóa hoặc chỉnh sửa thông tin cá nhân</p>
          </div>
        </Card>

        <!-- Shipping Policy -->
        <Card class="p-8">
          <div class="flex items-center mb-6">
            <div class="w-12 h-12 bg-orange-100 dark:bg-orange-900 rounded-lg flex items-center justify-center mr-4">
              <svg class="w-6 h-6 text-orange-600 dark:text-orange-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-10L4 7m8 4v10M4 7v10l8 4"></path>
              </svg>
            </div>
            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">Chính sách giao hàng</h2>
          </div>
          <div class="space-y-4 text-gray-600 dark:text-gray-300">
            <p><strong class="text-gray-900 dark:text-white">Phí giao hàng:</strong> Miễn phí cho đơn hàng từ 2 triệu đồng</p>
            <p><strong class="text-gray-900 dark:text-white">Thời gian giao hàng:</strong> 1-3 ngày làm việc trong nội thành</p>
            <p><strong class="text-gray-900 dark:text-white">Khu vực giao hàng:</strong> Toàn quốc với phí giao hàng khác nhau</p>
            <p><strong class="text-gray-900 dark:text-white">Kiểm tra hàng:</strong> Kiểm tra sản phẩm trước khi thanh toán</p>
          </div>
        </Card>
      </div>

      <!-- Terms of Service -->
      <Card class="p-8 mb-16">
        <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-6">Điều khoản sử dụng</h2>
        <div class="space-y-6 text-gray-600 dark:text-gray-300">
          <div>
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-3">1. Chấp nhận điều khoản</h3>
            <p>Bằng việc sử dụng dịch vụ của LapZone, bạn đồng ý tuân thủ các điều khoản và điều kiện được nêu trong tài liệu này.</p>
          </div>
          
          <div>
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-3">2. Quyền sở hữu trí tuệ</h3>
            <p>Tất cả nội dung trên website LapZone bao gồm hình ảnh, văn bản, logo đều thuộc quyền sở hữu của LapZone và được bảo vệ bởi luật bản quyền.</p>
          </div>
          
          <div>
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-3">3. Trách nhiệm của người dùng</h3>
            <p>Khách hàng có trách nhiệm cung cấp thông tin chính xác và đầy đủ khi đặt hàng, đồng thời tuân thủ các quy định về thanh toán.</p>
          </div>
          
          <div>
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-3">4. Giới hạn trách nhiệm</h3>
            <p>LapZone không chịu trách nhiệm cho bất kỳ thiệt hại nào phát sinh từ việc sử dụng sản phẩm hoặc dịch vụ của chúng tôi.</p>
          </div>
        </div>
      </Card>

      <!-- Contact for Questions -->
      <div class="text-center bg-slate-100 dark:bg-slate-800 rounded-2xl p-8">
        <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-4">
          Có câu hỏi về chính sách?
        </h2>
        <p class="text-gray-600 dark:text-gray-300 mb-6">
          Đội ngũ hỗ trợ của chúng tôi luôn sẵn sàng giải đáp mọi thắc mắc của bạn.
        </p>
        <div class="flex flex-col sm:flex-row gap-4 justify-center">
          <Button @click="$router.push('/app/contact')" size="lg">
            Liên hệ hỗ trợ
          </Button>
          <Button @click="$router.push('/app/support')" variant="outline" size="lg">
            Trung tâm trợ giúp
          </Button>
        </div>
      </div>
    </main>

    <Footer />
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import Card from '../components/Card.vue'
import Button from '../components/Button.vue'

// Initialize dark mode on mount
onMounted(() => {
  const savedTheme = localStorage.getItem('theme')
  const htmlElement = document.documentElement
  
  if (savedTheme === 'dark') {
    htmlElement.classList.add('dark')
    htmlElement.style.colorScheme = 'dark'
    htmlElement.style.backgroundColor = '#111827'
  }
})
</script>


