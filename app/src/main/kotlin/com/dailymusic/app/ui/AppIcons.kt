package com.dailymusic.app.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/**
 * 统一图标表：路径来自 Lucide（ISC），与 morphicons 示例使用的图标体系一致。
 *
 * 全部是 24×24 网格、2dp 圆头圆角描边；实心图标只用于播放/暂停/收藏态。
 * 直接把 path data 喂给 [ImageVector.Builder]，不依赖 material-icons-extended，也不依赖 JS 运行时。
 */
private fun icon(name: String, paths: List<String>, filled: Boolean = false): ImageVector {
    val builder = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
    paths.forEach { data ->
        val nodes = PathParser().parsePathString(data).toNodes()
        if (filled) {
            builder.addPath(pathData = nodes, fill = SolidColor(Color.Black))
        } else {
            builder.addPath(
                pathData = nodes,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            )
        }
    }
    return builder.build()
}

object AppIcons {

    /** 首页。Lucide: house */
    val Home: ImageVector = icon(
        "home",
        paths = listOf(
            "M15 21v-8a1 1 0 0 0-1-1h-4a1 1 0 0 0-1 1v8",
            "M3 10a2 2 0 0 1 .709-1.528l7-6a2 2 0 0 1 2.582 0l7 6A2 2 0 0 1 21 10v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z",
        ),
    )

    /** 搜索。Lucide: search */
    val Search: ImageVector = icon(
        "search",
        paths = listOf(
            "m21 21-4.34-4.34",
            "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0",
        ),
    )

    /** 我的。Lucide: user */
    val Person: ImageVector = icon(
        "person",
        paths = listOf(
            "M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2",
            "M8 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0",
        ),
    )

    /** 播放。Lucide: play */
    val Play: ImageVector = icon(
        "play",
        paths = listOf(
            "M5 5a2 2 0 0 1 3.008-1.728l11.997 6.998a2 2 0 0 1 .003 3.458l-12 7A2 2 0 0 1 5 19z",
        ),
        filled = true,
    )

    /** 暂停。Lucide: pause */
    val Pause: ImageVector = icon(
        "pause",
        paths = listOf(
            "M15 3h3a1 1 0 0 1 1 1v16a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-16a1 1 0 0 1 1 -1Z",
            "M6 3h3a1 1 0 0 1 1 1v16a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-16a1 1 0 0 1 1 -1Z",
        ),
        filled = true,
    )

    /** 下一首。Lucide: skip-forward */
    val SkipNext: ImageVector = icon(
        "skip_next",
        paths = listOf(
            "M21 4v16",
            "M6.029 4.285A2 2 0 0 0 3 6v12a2 2 0 0 0 3.029 1.715l9.997-5.998a2 2 0 0 0 .003-3.432z",
        ),
    )

    /** 上一首。Lucide: skip-back */
    val SkipPrevious: ImageVector = icon(
        "skip_previous",
        paths = listOf(
            "M17.971 4.285A2 2 0 0 1 21 6v12a2 2 0 0 1-3.029 1.715l-9.997-5.998a2 2 0 0 1-.003-3.432z",
            "M3 20V4",
        ),
    )

    /** 收藏（实心）。Lucide: heart */
    val Heart: ImageVector = icon(
        "heart",
        paths = listOf(
            "M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5",
        ),
        filled = true,
    )

    /** 收藏（描边）。Lucide: heart */
    val HeartOutline: ImageVector = icon(
        "heart_outline",
        paths = listOf(
            "M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5",
        ),
    )

    /** 收起。Lucide: chevron-down */
    val ChevronDown: ImageVector = icon(
        "chevron_down",
        paths = listOf(
            "m6 9 6 6 6-6",
        ),
    )

    /** 返回。Lucide: arrow-left */
    val ArrowBack: ImageVector = icon(
        "arrow_back",
        paths = listOf(
            "m12 19-7-7 7-7",
            "M19 12H5",
        ),
    )

    /** 播放队列。Lucide: list-music */
    val QueueMusic: ImageVector = icon(
        "queue_music",
        paths = listOf(
            "M16 5H3",
            "M11 12H3",
            "M11 19H3",
            "M21 16V5",
            "M15 16a3 3 0 1 0 6 0a3 3 0 1 0 -6 0",
        ),
    )

    /** 刷新。Lucide: refresh-cw */
    val Refresh: ImageVector = icon(
        "refresh",
        paths = listOf(
            "M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8",
            "M21 3v5h-5",
            "M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16",
            "M8 16H3v5",
        ),
    )

    /** 音乐。Lucide: music */
    val MusicNote: ImageVector = icon(
        "music_note",
        paths = listOf(
            "M9 18V5l12-2v13",
            "M3 18a3 3 0 1 0 6 0a3 3 0 1 0 -6 0",
            "M15 16a3 3 0 1 0 6 0a3 3 0 1 0 -6 0",
        ),
    )

    /** 关闭。Lucide: x */
    val Close: ImageVector = icon(
        "close",
        paths = listOf(
            "M18 6 6 18",
            "m6 6 12 12",
        ),
    )

    /** 添加/签到。Lucide: plus */
    val Add: ImageVector = icon(
        "add",
        paths = listOf(
            "M5 12h14",
            "M12 5v14",
        ),
    )

    /** 完成。Lucide: check */
    val Check: ImageVector = icon(
        "check",
        paths = listOf(
            "M20 6 9 17l-5-5",
        ),
    )

    /** 日历。Lucide: calendar-days */
    val Calendar: ImageVector = icon(
        "calendar",
        paths = listOf(
            "M8 2v3",
            "M16 2v3",
            "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
            "M3 9h18",
            "M8 13h.01",
            "M12 13h.01",
            "M16 13h.01",
            "M8 17h.01",
            "M12 17h.01",
            "M16 17h.01",
        ),
    )

    /** 耳机/音质。Lucide: headphones */
    val Headphones: ImageVector = icon(
        "headphones",
        paths = listOf(
            "M3 14h3a2 2 0 0 1 2 2v3a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-7a9 9 0 0 1 18 0v7a2 2 0 0 1-2 2h-1a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h3",
        ),
    )

    /** 音乐库。Lucide: layout-grid */
    val Library: ImageVector = icon(
        "library",
        paths = listOf(
            "M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
            "M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
            "M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
            "M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        ),
    )

    /** 设置。Lucide: sliders-horizontal */
    val Tune: ImageVector = icon(
        "tune",
        paths = listOf(
            "M10 5H3",
            "M12 19H3",
            "M14 3v4",
            "M16 17v4",
            "M21 12h-9",
            "M21 19h-5",
            "M21 5h-7",
            "M8 10v4",
            "M8 12H3",
        ),
    )

    /** 更多。Lucide: ellipsis */
    val MoreHoriz: ImageVector = icon(
        "more_horiz",
        paths = listOf(
            "M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0",
            "M18 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0",
            "M4 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0",
        ),
    )

    /** 每日推荐。Lucide: sparkles */
    val Sparkle: ImageVector = icon(
        "sparkle",
        paths = listOf(
            "M11.017 2.814a1 1 0 0 1 1.966 0l1.051 5.558a2 2 0 0 0 1.594 1.594l5.558 1.051a1 1 0 0 1 0 1.966l-5.558 1.051a2 2 0 0 0-1.594 1.594l-1.051 5.558a1 1 0 0 1-1.966 0l-1.051-5.558a2 2 0 0 0-1.594-1.594l-5.558-1.051a1 1 0 0 1 0-1.966l5.558-1.051a2 2 0 0 0 1.594-1.594z",
            "M20 2v4",
            "M22 4h-4",
            "M2 20a2 2 0 1 0 4 0a2 2 0 1 0 -4 0",
        ),
    )

    /** 排行榜。Lucide: chart-column */
    val Chart: ImageVector = icon(
        "chart",
        paths = listOf(
            "M3 3v16a2 2 0 0 0 2 2h16",
            "M18 17V9",
            "M13 17V5",
            "M8 17v-3",
        ),
    )

    /** 列表。Lucide: list */
    val ListBullet: ImageVector = icon(
        "list_bullet",
        paths = listOf(
            "M3 5h.01",
            "M3 12h.01",
            "M3 19h.01",
            "M8 5h13",
            "M8 12h13",
            "M8 19h13",
        ),
    )

    /** 识曲。Lucide: mic */
    val Mic: ImageVector = icon(
        "mic",
        paths = listOf(
            "M12 19v3",
            "M19 10v2a7 7 0 0 1-14 0v-2",
            "M12 2h0a3 3 0 0 1 3 3v7a3 3 0 0 1 -3 3h0a3 3 0 0 1 -3 -3v-7a3 3 0 0 1 3 -3Z",
        ),
    )

    /** 定时关闭。Lucide: clock */
    val Clock: ImageVector = icon(
        "clock",
        paths = listOf(
            "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0",
            "M12 6v6l4 2",
        ),
    )

    /** 列表循环。Lucide: repeat */
    val Repeat: ImageVector = icon(
        "repeat",
        paths = listOf(
            "m17 2 4 4-4 4",
            "M3 11v-1a4 4 0 0 1 4-4h14",
            "m7 22-4-4 4-4",
            "M21 13v1a4 4 0 0 1-4 4H3",
        ),
    )

    /** 单曲循环。Lucide: repeat-1 */
    val RepeatOne: ImageVector = icon(
        "repeat_one",
        paths = listOf(
            "m17 2 4 4-4 4",
            "M3 11v-1a4 4 0 0 1 4-4h14",
            "m7 22-4-4 4-4",
            "M21 13v1a4 4 0 0 1-4 4H3",
            "M11 10h1v4",
        ),
    )

    /** 随机播放。Lucide: shuffle */
    val Shuffle: ImageVector = icon(
        "shuffle",
        paths = listOf(
            "m18 14 4 4-4 4",
            "m18 2 4 4-4 4",
            "M2 18h1.973a4 4 0 0 0 3.3-1.7l5.454-8.6a4 4 0 0 1 3.3-1.7H22",
            "M2 6h1.972a4 4 0 0 1 3.6 2.2",
            "M22 18h-6.041a4 4 0 0 1-3.3-1.8l-.359-.45",
        ),
    )

    /** 评论。Lucide: message-circle */
    val Comment: ImageVector = icon(
        "comment",
        paths = listOf(
            "M2.992 16.342a2 2 0 0 1 .094 1.167l-1.065 3.29a1 1 0 0 0 1.236 1.168l3.413-.998a2 2 0 0 1 1.099.092 10 10 0 1 0-4.777-4.719",
        ),
    )
}
