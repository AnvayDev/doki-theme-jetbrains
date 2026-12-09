package io.unthrottled.doki.service

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.extensions.PluginId

// Doki Icons 2.1.0 split into an "original" and a "custom" plugin, each with its own ID.
// Older releases used the base ID.
private val DOKI_ICONS_PLUGIN_IDS =
  listOf(
    "io.unthrottled.doki.icons",
    "io.unthrottled.doki.icons.original",
    "io.unthrottled.doki.icons.custom",
  )

object PluginService {
  fun isDokiIconsPlugin(pluginId: PluginId): Boolean = pluginId.idString in DOKI_ICONS_PLUGIN_IDS

  fun areIconsInstalled(): Boolean =
    DOKI_ICONS_PLUGIN_IDS.any { PluginManagerCore.isPluginInstalled(PluginId.getId(it)) }
}
