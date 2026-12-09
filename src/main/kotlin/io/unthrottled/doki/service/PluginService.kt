package io.unthrottled.doki.service

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.extensions.PluginId

const val DOKI_ICONS_PLUGIN_ID = "io.unthrottled.doki.icons"

object PluginService {
  fun areIconsInstalled(): Boolean =
    PluginManagerCore.isPluginInstalled(
      PluginId.getId(DOKI_ICONS_PLUGIN_ID),
    )
}
