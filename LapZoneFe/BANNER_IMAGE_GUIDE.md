# LapZone Store - Banner Image Guide

## 🖼️ Hướng dẫn thay banner bằng ảnh

### 📍 **Vị trí banner trong Home.vue:**

Banner hiện tại nằm trong file `src/app/views/Home.vue` tại dòng 8-15:

```vue
<!-- Background Image (can be replaced) -->
<div class="absolute inset-0 bg-gradient-to-br from-blue-600 via-purple-600 to-indigo-700">
  <!-- Placeholder for background image -->
  <div class="absolute inset-0 bg-black/30"></div>
  <!-- You can replace the gradient above with: -->
  <!-- <img src="/path/to/your/banner-image.jpg" alt="Banner" class="w-full h-full object-cover" /> -->
</div>
```

### 🔄 **Cách thay thế:**

#### **Option 1: Thay thế hoàn toàn gradient**
```vue
<!-- Thay thế dòng 9-12 bằng: -->
<img src="/images/banner-laptop.jpg" alt="Laptop Banner" class="w-full h-full object-cover" />
<div class="absolute inset-0 bg-black/30"></div>
```

#### **Option 2: Giữ gradient làm fallback**
```vue
<!-- Thay thế dòng 9-12 bằng: -->
<img src="/images/banner-laptop.jpg" alt="Laptop Banner" class="w-full h-full object-cover" />
<div class="absolute inset-0 bg-gradient-to-br from-blue-600/50 via-purple-600/50 to-indigo-700/50"></div>
<div class="absolute inset-0 bg-black/20"></div>
```

#### **Option 3: Responsive images**
```vue
<!-- Thay thế dòng 9-12 bằng: -->
<picture>
  <source media="(min-width: 768px)" srcset="/images/banner-desktop.jpg">
  <source media="(min-width: 480px)" srcset="/images/banner-tablet.jpg">
  <img src="/images/banner-mobile.jpg" alt="Laptop Banner" class="w-full h-full object-cover" />
</picture>
<div class="absolute inset-0 bg-black/30"></div>
```

### 📁 **Cấu trúc thư mục đề xuất:**

```
LapZoneFe/
├── public/
│   └── images/
│       ├── banner-laptop.jpg
│       ├── banner-desktop.jpg
│       ├── banner-tablet.jpg
│       └── banner-mobile.jpg
```

### 🎨 **Styling cho banner:**

#### **CSS classes có sẵn:**
- `w-full h-full` - Full width và height
- `object-cover` - Crop ảnh để fit container
- `object-center` - Center ảnh
- `object-top` - Align ảnh ở top
- `object-bottom` - Align ảnh ở bottom

#### **Custom styling:**
```vue
<img 
  src="/images/banner-laptop.jpg" 
  alt="Laptop Banner" 
  class="w-full h-full object-cover object-center"
  style="filter: brightness(0.8) contrast(1.1);"
/>
```

### 📱 **Responsive considerations:**

#### **Aspect ratio cho banner:**
- **Desktop**: 1920x800px (2.4:1 ratio)
- **Tablet**: 1024x600px (1.7:1 ratio)  
- **Mobile**: 480x400px (1.2:1 ratio)

#### **Container height:**
```vue
<!-- Thay đổi py-24 thành: -->
<section class="relative overflow-hidden h-[600px] md:h-[500px] lg:h-[600px]">
```

### 🎯 **Best practices:**

1. **Optimize images**: Sử dụng WebP format cho performance tốt hơn
2. **Lazy loading**: Thêm `loading="lazy"` cho images
3. **Alt text**: Luôn có alt text mô tả ảnh
4. **Fallback**: Giữ gradient làm fallback khi ảnh không load được

### 🔧 **Implementation example:**

```vue
<section class="relative overflow-hidden">
  <!-- Background Image -->
  <div class="absolute inset-0">
    <img 
      src="/images/laptop-banner.jpg" 
      alt="Laptop Collection Banner" 
      class="w-full h-full object-cover"
      loading="lazy"
    />
    <div class="absolute inset-0 bg-gradient-to-br from-blue-600/40 via-purple-600/40 to-indigo-700/40"></div>
    <div class="absolute inset-0 bg-black/20"></div>
  </div>
  
  <!-- Rest of banner content remains the same -->
  <div class="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-24">
    <!-- ... existing content ... -->
  </div>
</section>
```

### 🎨 **Dark mode considerations:**

```vue
<!-- Conditional banner based on theme -->
<div class="absolute inset-0">
  <img 
    :src="isDark ? '/images/banner-dark.jpg' : '/images/banner-light.jpg'" 
    alt="Laptop Banner" 
    class="w-full h-full object-cover"
  />
  <div class="absolute inset-0 bg-black/30 dark:bg-black/50"></div>
</div>
```

### 📊 **Performance tips:**

1. **Image compression**: Sử dụng tools như TinyPNG để compress
2. **CDN**: Host images trên CDN để load nhanh hơn
3. **Preload**: Thêm `<link rel="preload">` cho banner image
4. **WebP support**: Detect browser support và serve WebP khi có thể

Banner hiện tại đã được thiết kế để dễ dàng thay thế bằng ảnh thật!


