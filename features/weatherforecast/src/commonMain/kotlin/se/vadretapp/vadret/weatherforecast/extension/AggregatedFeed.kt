package se.vadretapp.vadret.weatherforecast.extension

import kotlinx.collections.immutable.toImmutableList
import se.vadretapp.vadret.aggregatedfeed.model.AggregatedFeed
import se.vadretapp.vadret.icons.Aurora
import se.vadretapp.vadret.icons.Slipperiness
import se.vadretapp.vadret.icons.VadretIcons
import se.vadretapp.vadret.weatherforecast.model.LatestWarning

internal fun List<AggregatedFeed>.toLatestWarning(): LatestWarning? {
    val latest: AggregatedFeed = firstOrNull() ?: return null
    return LatestWarning(
        warningLevel = latest.warningLevel,
        slipperinessRisk = latest.slipperiness?.risk,
        auroraChance = latest.aurora?.chance,
        icon = when {
            latest.slipperiness != null -> VadretIcons.Alert.Slipperiness
            latest.aurora != null -> VadretIcons.Alert.Aurora
            else -> null
        },
        source = latest.source,
        isPublicAlert = latest.isPublicAlert,
        headline = latest.headline,
        warningIdentifiers = map { aggregatedFeed: AggregatedFeed -> aggregatedFeed.identifier }.toImmutableList()
    )
}