import ExpoModulesCore
import UIKit

public class BottomTabBarHeightModule: Module {
  public func definition() -> ModuleDefinition {
    Name("BottomTabBarHeight")

    Function("getBottomTabBarHeight") { () -> [String: Any] in
      return getTabBarHeights()
    }
  }

  private func getTabBarHeights() -> [String: Any] {
    var tabBarHeight: CGFloat = 0
    var bottomInset: CGFloat = 0
    var hasTabBar = false

    DispatchQueue.main.sync {
      guard let window = getKeyWindow() else {
        return
      }

      bottomInset = window.safeAreaInsets.bottom

      if let tabBarController = findTabBarController(from: window.rootViewController) {
        let tabBar = tabBarController.tabBar
        if !tabBar.isHidden {
          hasTabBar = true
          // tabBar.bounds.height includes the safe area on newer devices
          // We need to subtract the safe area to get just the tab bar height
          tabBarHeight = tabBar.bounds.height - bottomInset

          // Ensure we don't have negative values
          if tabBarHeight < 0 {
            tabBarHeight = tabBar.bounds.height
          }
        }
      }

      // If no tab bar found but using standard iOS tab bar, use default height
      if !hasTabBar {
        // Standard iOS tab bar height is 49pt (compact) or 83pt (regular with safe area)
        // We return 49 as the default tab bar height
        tabBarHeight = 49
      }
    }

    let totalHeight = tabBarHeight + bottomInset

    return [
      "tabBarHeight": tabBarHeight,
      "bottomInset": bottomInset,
      "totalHeight": totalHeight,
      "hasTabBar": hasTabBar
    ]
  }

  private func getKeyWindow() -> UIWindow? {
    // iOS 13+ approach using connected scenes
    let scenes = UIApplication.shared.connectedScenes
    let windowScene = scenes.first { $0.activationState == .foregroundActive } as? UIWindowScene

    if let window = windowScene?.windows.first(where: { $0.isKeyWindow }) {
      return window
    }

    // Fallback to any visible window
    return windowScene?.windows.first
  }

  private func findTabBarController(from viewController: UIViewController?) -> UITabBarController? {
    guard let vc = viewController else {
      return nil
    }

    // Check if current view controller is a tab bar controller
    if let tabBarController = vc as? UITabBarController {
      return tabBarController
    }

    // Check presented view controller
    if let presented = vc.presentedViewController {
      if let found = findTabBarController(from: presented) {
        return found
      }
    }

    // Check child view controllers
    for child in vc.children {
      if let found = findTabBarController(from: child) {
        return found
      }
    }

    // Check navigation controller's view controllers
    if let navController = vc as? UINavigationController {
      for child in navController.viewControllers {
        if let found = findTabBarController(from: child) {
          return found
        }
      }
    }

    return nil
  }
}
