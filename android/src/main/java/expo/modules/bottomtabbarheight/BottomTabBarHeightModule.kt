package expo.modules.bottomtabbarheight

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import com.google.android.material.bottomnavigation.BottomNavigationView
import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

class BottomTabBarHeightModule : Module() {
  override fun definition() = ModuleDefinition {
    Name("BottomTabBarHeight")

    Function("getBottomTabBarHeight") {
      getTabBarHeights()
    }
  }

  private fun getTabBarHeights(): Map<String, Any> {
    val activity = appContext.currentActivity
    val displayMetrics = appContext.reactContext?.resources?.displayMetrics

    if (activity == null || displayMetrics == null) {
      return mapOf(
        "tabBarHeight" to 0,
        "bottomInset" to 0,
        "totalHeight" to 0,
        "hasTabBar" to false
      )
    }

    val density = displayMetrics.density

    // Standard Material Design bottom navigation height is 56dp
    val standardTabBarHeightDp = 56f
    var tabBarHeight = (standardTabBarHeightDp * density).toInt()
    var hasTabBar = false

    // Try to find an actual BottomNavigationView
    val rootView = activity.window.decorView.rootView
    val bottomNavView = findBottomNavigationView(rootView)

    if (bottomNavView != null && bottomNavView.visibility == View.VISIBLE) {
      hasTabBar = true
      tabBarHeight = bottomNavView.height
    }

    // Get system navigation bar height
    val bottomInset = getNavigationBarHeight(activity)

    val totalHeight = tabBarHeight + bottomInset

    return mapOf(
      "tabBarHeight" to tabBarHeight,
      "bottomInset" to bottomInset,
      "totalHeight" to totalHeight,
      "hasTabBar" to hasTabBar
    )
  }

  private fun getNavigationBarHeight(activity: Activity): Int {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
      // API 30+: Use WindowInsets
      val windowInsets = activity.window.decorView.rootWindowInsets
      if (windowInsets != null) {
        val insets = windowInsets.getInsets(WindowInsets.Type.navigationBars())
        insets.bottom
      } else {
        getNavigationBarHeightFallback(activity)
      }
    } else {
      getNavigationBarHeightFallback(activity)
    }
  }

  private fun getNavigationBarHeightFallback(activity: Activity): Int {
    val resources = activity.resources
    val resourceId = resources.getIdentifier(
      "navigation_bar_height",
      "dimen",
      "android"
    )

    return if (resourceId > 0) {
      resources.getDimensionPixelSize(resourceId)
    } else {
      0
    }
  }

  private fun findBottomNavigationView(view: View?): BottomNavigationView? {
    if (view == null) return null

    if (view is BottomNavigationView) {
      return view
    }

    if (view is ViewGroup) {
      for (i in 0 until view.childCount) {
        val result = findBottomNavigationView(view.getChildAt(i))
        if (result != null) {
          return result
        }
      }
    }

    return null
  }
}
