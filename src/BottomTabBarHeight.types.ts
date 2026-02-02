export interface BottomTabBarHeightResult {
  /**
   * Height of the tab bar only (49pt on iOS, 56dp on Android)
   */
  tabBarHeight: number;

  /**
   * Safe area bottom inset on iOS, system navigation bar height on Android
   */
  bottomInset: number;

  /**
   * Combined height (tabBarHeight + bottomInset)
   */
  totalHeight: number;

  /**
   * Whether a tab bar was found in the view hierarchy
   */
  hasTabBar: boolean;
}
