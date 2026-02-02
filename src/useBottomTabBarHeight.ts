import { useState, useEffect, useCallback } from 'react';
import { Dimensions } from 'react-native';
import { getBottomTabBarHeight } from './BottomTabBarHeight';
import type { BottomTabBarHeightResult } from './BottomTabBarHeight.types';

/**
 * React hook that returns the current bottom tab bar height measurements.
 * Automatically updates when the device orientation changes.
 */
export function useBottomTabBarHeight(): BottomTabBarHeightResult {
  const [heights, setHeights] = useState<BottomTabBarHeightResult>(() =>
    getBottomTabBarHeight()
  );

  const updateHeights = useCallback(() => {
    setHeights(getBottomTabBarHeight());
  }, []);

  useEffect(() => {
    const subscription = Dimensions.addEventListener('change', updateHeights);
    return () => subscription.remove();
  }, [updateHeights]);

  return heights;
}

/**
 * React hook that returns only the total height (tab bar + bottom inset).
 * Automatically updates when the device orientation changes.
 */
export function useBottomTabBarTotalHeight(): number {
  const { totalHeight } = useBottomTabBarHeight();
  return totalHeight;
}
