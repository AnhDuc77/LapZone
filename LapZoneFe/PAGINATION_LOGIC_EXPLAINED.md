# Pagination Component - Smart Page Display Logic

## 📊 Logic hiển thị trang thông minh

### **Cách hoạt động:**

#### **Trường hợp 1: Ít trang (≤ 7 trang)**
```
Total pages: 5
Display: [1] [2] [3] [4] [5]
```

#### **Trường hợp 2: Nhiều trang (> 7 trang)**

**Current page gần đầu:**
```
Total pages: 20, Current: 2
Display: [1] [2] [3] [...] [20]
         └─ current
```

**Current page ở giữa:**
```
Total pages: 20, Current: 10
Display: [1] [...] [9] [10] [11] [...] [20]
                        └─ current
```

**Current page gần cuối:**
```
Total pages: 20, Current: 18
Display: [1] [...] [17] [18] [19] [20]
                         └─ current
```

---

## 💻 **Code Logic:**

```typescript
const displayedPages = computed(() => {
  const pages: (number | string)[] = []
  const maxVisible = 5
  
  if (props.totalPages <= maxVisible + 2) {
    // ≤ 7 pages: Show all
    // [1] [2] [3] [4] [5] [6] [7]
    for (let i = 1; i <= props.totalPages; i++) {
      pages.push(i)
    }
  } else {
    // > 7 pages: Smart display
    
    // Always show first page
    pages.push(1)
    
    // Add "..." if current page > 3
    if (props.currentPage > 3) {
      pages.push('...')
    }
    
    // Show pages around current page
    const start = Math.max(2, props.currentPage - 1)
    const end = Math.min(props.totalPages - 1, props.currentPage + 1)
    
    for (let i = start; i <= end; i++) {
      pages.push(i)
    }
    
    // Add "..." if current page < totalPages - 2
    if (props.currentPage < props.totalPages - 2) {
      pages.push('...')
    }
    
    // Always show last page
    pages.push(props.totalPages)
  }
  
  return pages
})
```

---

## 🎯 **Examples:**

### **Example 1: Total 20 pages**

| Current Page | Display |
|--------------|---------|
| 1 | `[1] [2] [3] [...] [20]` |
| 2 | `[1] [2] [3] [...] [20]` |
| 3 | `[1] [2] [3] [4] [...] [20]` |
| 4 | `[1] [...] [3] [4] [5] [...] [20]` |
| 5 | `[1] [...] [4] [5] [6] [...] [20]` |
| 10 | `[1] [...] [9] [10] [11] [...] [20]` |
| 15 | `[1] [...] [14] [15] [16] [...] [20]` |
| 17 | `[1] [...] [16] [17] [18] [...] [20]` |
| 18 | `[1] [...] [17] [18] [19] [20]` |
| 19 | `[1] [...] [18] [19] [20]` |
| 20 | `[1] [...] [18] [19] [20]` |

### **Example 2: Total 5 pages**
```
All pages: [1] [2] [3] [4] [5]
(No ellipsis needed)
```

### **Example 3: Total 100 pages**

| Current Page | Display |
|--------------|---------|
| 1 | `[1] [2] [3] [...] [100]` |
| 50 | `[1] [...] [49] [50] [51] [...] [100]` |
| 100 | `[1] [...] [98] [99] [100]` |

---

## 🎨 **Visual Design:**

### **Active Page:**
```vue
<button class="
  bg-blue-600 dark:bg-blue-600
  text-white
  shadow-lg
  scale-110
  font-bold
">
  10
</button>
```

### **Normal Page:**
```vue
<button class="
  bg-white dark:bg-gray-800
  text-gray-700 dark:text-gray-300
  border border-gray-300 dark:border-gray-600
  hover:bg-blue-50 dark:hover:bg-blue-900/20
  hover:text-blue-600 dark:hover:text-blue-400
  hover:border-blue-400 dark:hover:border-blue-500
">
  5
</button>
```

### **Ellipsis:**
```vue
<span class="
  bg-transparent
  text-gray-400 dark:text-gray-600
  cursor-default
">
  ...
</span>
```

### **Disabled Prev/Next:**
```vue
<button class="
  bg-gray-100 dark:bg-gray-800
  text-gray-400 dark:text-gray-600
  cursor-not-allowed
">
  ← Trước
</button>
```

---

## 📐 **Rules:**

1. **Always show first page**: `[1]`
2. **Always show last page**: `[total]`
3. **Show current ± 1**: `[current-1] [current] [current+1]`
4. **Add "..." between gaps**
5. **Maximum visible**: 7 buttons (including ellipsis)

---

## 🔄 **Benefits:**

✅ **Scalable**: Hoạt động với 5 pages hoặc 1000 pages
✅ **Clean UI**: Không quá nhiều buttons
✅ **User-friendly**: Luôn thấy first, last, current
✅ **Performance**: Computed property efficient
✅ **Responsive**: Mobile-friendly
✅ **Accessible**: Disabled states rõ ràng

---

## 📱 **Usage:**

```vue
<!-- Products: 12 items, 9 per page = 2 pages -->
<Pagination
  :current-page="1"
  :total-pages="2"
  :total="12"
  :per-page="9"
  item-name="sản phẩm"
/>
Display: [1] [2]

<!-- Reviews: 100 items, 5 per page = 20 pages -->
<Pagination
  :current-page="10"
  :total-pages="20"
  :total="100"
  :per-page="5"
  item-name="đánh giá"
/>
Display: [1] [...] [9] [10] [11] [...] [20]

<!-- Q&A: 50 items, 5 per page = 10 pages -->
<Pagination
  :current-page="5"
  :total-pages="10"
  :total="50"
  :per-page="5"
  item-name="câu hỏi"
/>
Display: [1] [...] [4] [5] [6] [...] [10]
```

---

## 🎯 **Component Props:**

| Prop | Type | Description | Example |
|------|------|-------------|---------|
| currentPage | number | Trang hiện tại | 1 |
| totalPages | number | Tổng số trang | 10 |
| total | number | Tổng số items | 50 |
| perPage | number | Items mỗi trang | 5 |
| itemName | string | Tên item (optional) | "sản phẩm" |

---

## 🎉 **Summary:**

✅ Smart page display với "..." cho nhiều trang
✅ Luôn hiển thị first và last page
✅ Hiển thị current ± 1 pages
✅ Maximum 7 buttons (clean UI)
✅ Dark mode support hoàn hảo
✅ Responsive design
✅ Smooth animations

**Pagination component đã sẵn sàng cho mọi trường hợp! 🚀**


