import { requireNativeModule } from 'expo-modules-core';
import type { BottomTabBarHeightResult } from './BottomTabBarHeight.types';

const BottomTabBarHeightModule = requireNativeModule('BottomTabBarHeight');

/**
 * Get the current bottom tab bar height and related measurements.
 * This is a synchronous function that returns the current values.
 */
export function getBottomTabBarHeight(): BottomTabBarHeightResult {
  return BottomTabBarHeightModule.getBottomTabBarHeight();
}

/**
 * Default constants representing the bottom tab bar height.
 * These are captured at module load time.
 */
export const BottomTabBarHeightConstants: BottomTabBarHeightResult =
  BottomTabBarHeightModule.getBottomTabBarHeight();
