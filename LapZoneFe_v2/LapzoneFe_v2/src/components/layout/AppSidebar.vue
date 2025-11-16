<template>
  <aside
    :class="[
      'fixed mt-16 flex flex-col lg:mt-0 top-0 px-5 left-0 bg-white dark:bg-gray-900 dark:border-gray-800 text-gray-900 h-screen transition-all duration-300 ease-in-out z-99999 border-r border-gray-200',
      {
        'lg:w-[290px]': isExpanded || isMobileOpen,
        'lg:w-[90px]': !isExpanded,
        'translate-x-0 w-[290px]': isMobileOpen,
        '-translate-x-full': !isMobileOpen,
        'lg:translate-x-0': true,
      },
    ]"
  >
    <div
      :class="[
        'py-8 flex',
        !isExpanded ? 'lg:justify-center' : 'justify-start',
      ]"
    >
      <router-link to="/admin/dashboard">
        <img
          v-if="isExpanded || isMobileOpen"
          class="dark:hidden h-20 w-auto"
          src="/images/logo/logo.svg"
          alt="LapZone Logo"
        />
        <img
          v-if="isExpanded || isMobileOpen"
          class="hidden dark:block h-20 w-auto"
          src="/images/logo/logo-dark.svg"
          alt="LapZone Logo"
        />
        <img
          v-else
          class="h-12 w-12"
          src="/images/logo/logo-icon.svg"
          alt="LapZone Logo"
        />
      </router-link>
    </div>
    <div
      class="flex flex-col overflow-y-auto duration-300 ease-linear no-scrollbar"
    >
      <nav class="mb-6" v-if="menuGroups && menuGroups.length > 0">
        <div class="flex flex-col gap-4">
          <div v-for="(menuGroup, groupIndex) in menuGroups" :key="groupIndex">
            <h2
              :class="[
                'mb-4 text-xs uppercase flex leading-[20px] text-gray-400',
                !isExpanded
                  ? 'lg:justify-center'
                  : 'justify-start',
              ]"
            >
              <template v-if="isExpanded || isMobileOpen">
                {{ menuGroup.title }}
              </template>
              <HorizontalDots v-else />
            </h2>
            <ul class="flex flex-col gap-4">
              <li v-for="(item, index) in menuGroup.items" :key="item.name">
                <button
                  v-if="item.subItems"
                  @click="toggleSubmenu(groupIndex, index)"
                  :class="[
                    'menu-item group w-full',
                    {
                      'menu-item-active': isSubmenuOpen(groupIndex, index),
                      'menu-item-inactive': !isSubmenuOpen(groupIndex, index),
                    },
                    !isExpanded
                      ? 'lg:justify-center'
                      : 'lg:justify-start',
                  ]"
                >
                  <span
                    :class="[
                      isSubmenuOpen(groupIndex, index)
                        ? 'menu-item-icon-active'
                        : 'menu-item-icon-inactive',
                    ]"
                  >
                    <component :is="item.icon" />
                  </span>
                  <span
                    v-if="isExpanded || isMobileOpen"
                    class="menu-item-text"
                    >{{ item.name }}</span
                  >
                  <ChevronDownIcon
                    v-if="isExpanded || isMobileOpen"
                    :class="[
                      'ml-auto w-5 h-5 transition-transform duration-200',
                      {
                        'rotate-180 text-brand-500': isSubmenuOpen(
                          groupIndex,
                          index
                        ),
                      },
                    ]"
                  />
                </button>
                <router-link
                  v-else-if="item.path"
                  :to="item.path"
                  :class="[
                    'menu-item group',
                    {
                      'menu-item-active': isActive(item.path),
                      'menu-item-inactive': !isActive(item.path),
                    },
                  ]"
                >
                  <span
                    :class="[
                      isActive(item.path)
                        ? 'menu-item-icon-active'
                        : 'menu-item-icon-inactive',
                    ]"
                  >
                    <component :is="item.icon" />
                  </span>
                  <span
                    v-if="isExpanded || isMobileOpen"
                    class="menu-item-text"
                    >{{ item.name }}</span
                  >
                </router-link>
                <transition
                  @enter="startTransition"
                  @after-enter="endTransition"
                  @before-leave="startTransition"
                  @after-leave="endTransition"
                >
                  <div
                    v-show="
                      isSubmenuOpen(groupIndex, index) &&
                      (isExpanded || isMobileOpen)
                    "
                  >
                    <ul class="mt-2 space-y-1 ml-9">
                      <li v-for="subItem in item.subItems" :key="subItem.name">
                        <router-link
                          :to="subItem.path"
                          :class="[
                            'menu-dropdown-item',
                            {
                              'menu-dropdown-item-active': isActive(
                                subItem.path
                              ),
                              'menu-dropdown-item-inactive': !isActive(
                                subItem.path
                              ),
                            },
                          ]"
                        >
                          {{ subItem.name }}
                          <span class="flex items-center gap-1 ml-auto">
                            <span
                              v-if="subItem.new"
                              :class="[
                                'menu-dropdown-badge',
                                {
                                  'menu-dropdown-badge-active': isActive(
                                    subItem.path
                                  ),
                                  'menu-dropdown-badge-inactive': !isActive(
                                    subItem.path
                                  ),
                                },
                              ]"
                            >
                              new
                            </span>
                            <span
                              v-if="subItem.pro"
                              :class="[
                                'menu-dropdown-badge',
                                {
                                  'menu-dropdown-badge-active': isActive(
                                    subItem.path
                                  ),
                                  'menu-dropdown-badge-inactive': !isActive(
                                    subItem.path
                                  ),
                                },
                              ]"
                            >
                              pro
                            </span>
                          </span>
                        </router-link>
                      </li>
                    </ul>
                  </div>
                </transition>
              </li>
            </ul>
          </div>
        </div>
      </nav>
      <!-- SidebarWidget removed -->
    </div>
  </aside>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from "vue";
import { useRoute } from "vue-router";

import {
  GridIcon,
  UserCircleIcon,
  DocsIcon,
  PieChartIcon,
  ChevronDownIcon,
  HorizontalDots,
  PageIcon,
  TableIcon,
  ListIcon,
  PlugInIcon,
} from "../../icons";
import BoxCubeIcon from "@/icons/BoxCubeIcon.vue";
import { useSidebar } from "@/composables/useSidebar";
import { authService } from "@/services";

const route = useRoute();

const { isExpanded, isMobileOpen, openSubmenu } = useSidebar();

const isAdmin = ref(false);

// Check admin status on mount and watch for changes
const checkAdminStatus = () => {
  const user = authService.getCurrentUser();
  isAdmin.value = user?.role === 'ADMIN';
};

onMounted(() => {
  checkAdminStatus();
  // Watch for storage changes (e.g., login/logout)
  window.addEventListener('storage', checkAdminStatus);
});

onUnmounted(() => {
  window.removeEventListener('storage', checkAdminStatus);
});

const menuGroups = computed(() => {
  // Template menu items are now hidden
  // Only show admin menu if user is admin
  const baseMenu: any[] = [];

  // Add admin menu if user is admin
  if (isAdmin.value) {
    baseMenu.push({
      title: "Admin",
      items: [
        {
          icon: GridIcon,
          name: "Dashboard",
          path: "/admin/dashboard",
        },
        {
          icon: GridIcon,
          name: "Trang chủ khách hàng",
          path: "/app",
        },
        {
          icon: BoxCubeIcon,
          name: "Sản phẩm",
          path: "/admin/products",
        },
        {
          icon: UserCircleIcon,
          name: "Người dùng",
          path: "/admin/users",
        },
        {
          icon: TableIcon,
          name: "Thương hiệu",
          path: "/admin/brands",
        },
        {
          icon: ListIcon,
          name: "Danh mục",
          path: "/admin/categories",
        },
        {
          icon: DocsIcon,
          name: "Đơn hàng",
          path: "/admin/orders",
        },
        {
          icon: PieChartIcon,
          name: "Thống kê",
          path: "/admin/stats",
        },
        {
          icon: UserCircleIcon,
          name: "Hồ sơ",
          path: "/admin/profile",
        },
      ],
    });
  }

  return baseMenu;
});

const isActive = (path: string): boolean => route.path === path;

const toggleSubmenu = (groupIndex: number, itemIndex: number) => {
  const key = `${groupIndex}-${itemIndex}`;
  openSubmenu.value = openSubmenu.value === key ? null : key;
};

const isAnySubmenuRouteActive = computed(() => {
  if (!menuGroups.value || menuGroups.value.length === 0) return false;
  return menuGroups.value.some((group) =>
    group.items?.some(
      (item) =>
        item.subItems && item.subItems.some((subItem) => isActive(subItem.path))
    )
  );
});

const isSubmenuOpen = (groupIndex: number, itemIndex: number): boolean => {
  const key = `${groupIndex}-${itemIndex}`;
  if (!menuGroups.value[groupIndex]?.items[itemIndex]) return false;
  return (
    openSubmenu.value === key ||
    (isAnySubmenuRouteActive.value &&
      menuGroups.value[groupIndex]?.items[itemIndex]?.subItems?.some((subItem) =>
        isActive(subItem.path)
      ))
  );
};

const startTransition = (el: HTMLElement) => {
  el.style.height = "auto";
  const height = el.scrollHeight;
  el.style.height = "0px";
  el.offsetHeight; // force reflow
  el.style.height = height + "px";
};

const endTransition = (el: HTMLElement) => {
  el.style.height = "";
};
</script>
