package at.flauschigesalex.lucko.utils.bstats

import at.flauschigesalex.lucko.SimpleLuckoPlugin
import at.flauschigesalex.lucko.config.SimpleLuckoConfig
import org.bstats.bukkit.Metrics
import org.bstats.charts.AdvancedPie
import org.bstats.charts.SimplePie

object BStats {
    init {

        // BEGIN BSTATS
        val metrics = Metrics(SimpleLuckoPlugin.instance, 31006)

        metrics.addCustomChart(AdvancedPie("enabled_features") {
            buildMap {
                if (SimpleLuckoConfig.useChatDisplay) put("Chat", 1)
                if (SimpleLuckoConfig.useDisplayName) put("DisplayNames", 1)
                if (SimpleLuckoConfig.useTabDisplay) put("PlayerList", 1)
                if (SimpleLuckoConfig.useScoreboardTeams) put("ScoreboardTeams", 1)
                if (SimpleLuckoConfig.useWaypointColor) put("Waypoints", 1)
                if (SimpleLuckoConfig.usePrivateScoreboard) put("PrivateScoreboards", 1)
                if (SimpleLuckoConfig.useScoreboardPrefix) put("ScoreboardPrefix", 1)
                if (SimpleLuckoConfig.useScoreboardSuffix) put("ScoreboardSuffix", 1)
            }
        })

        metrics.addCustomChart(SimplePie("PlayerCompanionVisibility") {
            SimpleLuckoConfig.companionVisibility.name
        })
    }
}