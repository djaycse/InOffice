package net.qs.inoffice

enum class WorkLocation {
    HOME,
    BASE,
    OTHER,
    LEAVE
}

enum class AppTheme(val label: String) {
    DEFAULT("Android default"),
    LIGHT("Light"),
    DARK("Dark");

    override fun toString(): String = label
}

enum class TapMode(val label: String, val shortLabel: String) {
    DO_NOTHING("Do nothing", "N/A"),
    TEAM_HUB_PLAN("Team hub \uD83E\uDD1E", "Team hub \uD83E\uDD1E"),
    OTHER_OFFICE_PLAN("Other office \uD83E\uDD1E", "Other office \uD83E\uDD1E"),
    TEAM_HUB_ACTUAL("Team hub \uD83D\uDC4D", "Team hub \uD83D\uDC4D"),
    OTHER_OFFICE_ACTUAL("Other office \uD83D\uDC4D", "Other office \uD83D\uDC4D"),
    DAY_OFF("Day off", "Day off"),
    WFH("Work-from-home", "WFH"),
    SET_HOURS("Set work hours", "Set hours")
}

data class DayState(
    val planned: WorkLocation = WorkLocation.HOME,
    val actual: WorkLocation = WorkLocation.HOME,
    val locationName: String? = null,
    val hours: Double = 0.0
)

data class MonthStats(
    val actualNonWfhPercent: Int,
    val actualBaseCount: Int,
    val plannedNonWfhPercent: Int,
    val plannedBaseCount: Int,
    val totalDays: Int
)

data class MonthInsights(
    val longestStreak: Int,
    val currentStreak: Int,
    val warningText: String?
)

data class OfficeLocation(
    val name: String,
    val lat: Double,
    val lng: Double,
    val type: WorkLocation
)
