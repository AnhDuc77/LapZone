# LapZone Frontend - Cấu trúc dự án

## Tổng quan
Dự án LapZone Frontend đã được tổ chức lại để tách riêng phần template và phần code chính của ứng dụng.

## Cấu trúc thư mục

```
src/
├── app/                    # Code chính của ứng dụng LapZone
│   ├── components/         # Components của app
│   │   ├── AppHeader.vue
│   │   └── AppFooter.vue
│   ├── views/             # Views của app
│   │   ├── Home.vue
│   │   ├── Products.vue
│   │   ├── Cart.vue
│   │   └── Profile.vue
│   ├── composables/       # Composables của app
│   ├── services/          # Services của app
│   └── types/             # TypeScript types
├── template/              # Template TailAdmin (đã có sẵn)
│   ├── components/        # Components template
│   ├── views/             # Views template
│   ├── composables/       # Composables template
│   ├── assets/           # Assets template
│   └── icons/            # Icons template
├── router/               # Router configuration
│   ├── index.ts          # Router chính
│   ├── app.ts            # Router cho app
│   └── template.ts       # Router cho template
├── assets/               # Assets chung
└── App.vue              # App component chính
```

## Routing

### App Routes (Code chính)
- `/app` - Trang chủ LapZone
- `/app/products` - Danh sách sản phẩm
- `/app/cart` - Giỏ hàng
- `/app/profile` - Hồ sơ người dùng

### Template Routes (Demo template)
- `/template/ecommerce` - Dashboard ecommerce
- `/template/calendar` - Calendar
- `/template/profile` - Profile template
- `/template/form-elements` - Form elements
- `/template/basic-tables` - Basic tables
- `/template/line-chart` - Line chart
- `/template/bar-chart` - Bar chart
- `/template/alerts` - Alerts
- `/template/avatars` - Avatars
- `/template/badge` - Badge
- `/template/buttons` - Buttons
- `/template/images` - Images
- `/template/videos` - Videos
- `/template/blank` - Blank page
- `/template/error-404` - 404 Error
- `/template/signin` - Sign in
- `/template/signup` - Sign up

## Cách sử dụng

### Chạy ứng dụng
```bash
npm run dev
```

### Truy cập
- **App chính**: http://localhost:5173/app
- **Template demo**: http://localhost:5173/template/ecommerce

### Chuyển đổi giữa App và Template
App.vue đã được cấu hình để tự động detect route và áp dụng layout phù hợp:
- Routes có `meta.isApp = true` sẽ sử dụng layout đơn giản
- Routes có `meta.isTemplate = true` sẽ sử dụng layout template với sidebar và theme provider

## Tính năng đã implement

### App LapZone
- ✅ Trang chủ với thông tin cửa hàng
- ✅ Danh sách sản phẩm với mock data
- ✅ Giỏ hàng với chức năng thêm/xóa/sửa số lượng
- ✅ Hồ sơ người dùng với form chỉnh sửa
- ✅ Navigation header và footer
- ✅ Responsive design với Tailwind CSS

### Template (Giữ nguyên)
- ✅ Tất cả components và views template
- ✅ Dashboard ecommerce
- ✅ Charts và tables
- ✅ Form elements
- ✅ UI components
- ✅ Authentication pages

## Cấu trúc Services

### ProductService
- `getProducts()` - Lấy danh sách sản phẩm
- `getProductById(id)` - Lấy sản phẩm theo ID

### CartService
- `addToCart(product, quantity)` - Thêm vào giỏ hàng
- `removeFromCart(itemId)` - Xóa khỏi giỏ hàng
- `updateQuantity(itemId, quantity)` - Cập nhật số lượng
- `clearCart()` - Xóa toàn bộ giỏ hàng
- `getTotalPrice()` - Tính tổng tiền

### UserService
- `getCurrentUser()` - Lấy thông tin user hiện tại
- `updateUser(userData)` - Cập nhật thông tin user

### OrderService
- `createOrder(cartItems, userId)` - Tạo đơn hàng
- `getUserOrders(userId)` - Lấy lịch sử đơn hàng

## Composables

### useCart()
- Quản lý state giỏ hàng
- Các methods để thao tác với giỏ hàng
- Computed properties cho total price và item count

### useFormatPrice()
- Format giá tiền theo định dạng VND

## Types
Đã định nghĩa các types TypeScript cho:
- Product
- CartItem
- User
- Order
- OrderStatus
- ApiResponse

## Lưu ý
- Template vẫn hoạt động bình thường với tất cả tính năng
- App chính đã có cấu trúc cơ bản để phát triển thêm
- Có thể dễ dàng thêm tính năng mới vào app mà không ảnh hưởng template
- Code được tổ chức rõ ràng, dễ maintain và scale

