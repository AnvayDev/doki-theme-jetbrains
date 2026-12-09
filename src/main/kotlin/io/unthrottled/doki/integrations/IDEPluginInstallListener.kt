package io.unthrottled.doki.integrations

import com.intellij.ide.plugins.DynamicPluginListener
import com.intellij.ide.plugins.IdeaPluginDescriptor
import io.unthrottled.doki.icon.IconPathReplacementComponent
import io.unthrottled.doki.laf.LookAndFeelInstaller
import io.unthrottled.doki.service.PluginService
import io.unthrottled.doki.util.Logging

// No compatibility bridges: they would call DynamicPluginListener methods that only exist in some IDE versions
// (pluginsUnloaded and beforePluginsUnloaded are missing in 2026.2). The IDE resolves the interface defaults itself.
@JvmDefaultWithoutCompatibility
class IDEPluginInstallListener : DynamicPluginListener, Logging {
  override fun beforePluginLoaded(pluginDescriptor: IdeaPluginDescriptor) {
  }

  override fun beforePluginUnload(
    pluginDescriptor: IdeaPluginDescriptor,
    isUpdate: Boolean,
  ) {
  }

  override fun pluginLoaded(pluginDescriptor: IdeaPluginDescriptor) {
    if (isDokiIconPlugin(pluginDescriptor)) {
      IconPathReplacementComponent.removePatchers()
      LookAndFeelInstaller.installAllUIComponents()
    }
  }

  private fun isDokiIconPlugin(pluginDescriptor: IdeaPluginDescriptor) =
    PluginService.isDokiIconsPlugin(pluginDescriptor.pluginId)

  override fun pluginUnloaded(
    pluginDescriptor: IdeaPluginDescriptor,
    isUpdate: Boolean,
  ) {
    if (isDokiIconPlugin(pluginDescriptor)) {
      IconPathReplacementComponent.installPatchers()
      LookAndFeelInstaller.installAllUIComponents()
    }
  }
}
