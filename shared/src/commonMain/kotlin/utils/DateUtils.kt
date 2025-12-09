package com.chatapp.shared.utils

import kotlinx.datetime.*

object DateUtils {
    /**
     * Formats timestamp to readable string
     * Today: "10:30 AM"
     * Yesterday: "Yesterday"
     * This week: "Monday"
     * Older: "12/09/2023"
     */
    fun formatTimestamp(timestamp: Long): String {
        val messageTime = Instant.fromEpochMilliseconds(timestamp)
            .toLocalDateTime(TimeZone.currentSystemDefault())
        val now = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
        
        val messageDate = messageTime.date
        val today = now.date
        
        return when {
            messageDate == today -> formatTime(messageTime)
            messageDate == today.minus(1, DateTimeUnit.DAY) -> "Yesterday"
            messageDate.daysUntil(today) < 7 -> messageDate.dayOfWeek.name.lowercase()
                .replaceFirstChar { it.uppercase() }
            else -> "${messageDate.dayOfMonth}/${messageDate.monthNumber}/${messageDate.year}"
        }
    }
    
    /**
     * Formats time to "10:30 AM" format
     */
    fun formatTime(localDateTime: LocalDateTime): String {
        val hour = localDateTime.hour
        val minute = localDateTime.minute
        val amPm = if (hour >= 12) "PM" else "AM"
        val displayHour = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        return String.format("%d:%02d %s", displayHour, minute, amPm)
    }
    
    /**
     * Formats time from timestamp
     */
    fun formatTime(timestamp: Long): String {
        val localDateTime = Instant.fromEpochMilliseconds(timestamp)
            .toLocalDateTime(TimeZone.currentSystemDefault())
        return formatTime(localDateTime)
    }
    
    /**
     * Returns relative time string like "2 min ago", "1 hour ago"
     */
    fun getRelativeTimeString(timestamp: Long): String {
        val now = Clock.System.now().toEpochMilliseconds()
        val diff = now - timestamp
        
        return when {
            diff < 60_000 -> "Just now"
            diff < 3600_000 -> "${diff / 60_000} min ago"
            diff < 86400_000 -> "${diff / 3600_000} hour${if (diff / 3600_000 > 1) "s" else ""} ago"
            diff < 604800_000 -> "${diff / 86400_000} day${if (diff / 86400_000 > 1) "s" else ""} ago"
            else -> formatTimestamp(timestamp)
        }
    }
    
    /**
     * Formats last seen timestamp
     */
    fun formatLastSeen(timestamp: Long): String {
        if (timestamp == 0L) return "Last seen recently"
        return "Last seen ${getRelativeTimeString(timestamp)}"
    }
    
    /**
     * Formats message date header
     */
    fun formatMessageDateHeader(timestamp: Long): String {
        val messageTime = Instant.fromEpochMilliseconds(timestamp)
            .toLocalDateTime(TimeZone.currentSystemDefault())
        val now = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
        
        val messageDate = messageTime.date
        val today = now.date
        
        return when {
            messageDate == today -> "Today"
            messageDate == today.minus(1, DateTimeUnit.DAY) -> "Yesterday"
            else -> "${messageDate.dayOfMonth} ${messageDate.month.name.lowercase()
                .replaceFirstChar { it.uppercase() }} ${messageDate.year}"
        }
    }
    
    /**
     * Formats duration in seconds to readable format (for audio/video)
     */
    fun formatDuration(durationSeconds: Long): String {
        val hours = durationSeconds / 3600
        val minutes = (durationSeconds % 3600) / 60
        val seconds = durationSeconds % 60
        
        return when {
            hours > 0 -> String.format("%d:%02d:%02d", hours, minutes, seconds)
            else -> String.format("%d:%02d", minutes, seconds)
        }
    }
    
    /**
     * Formats file size to readable format
     */
    fun formatFileSize(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> "${bytes / 1024} KB"
            bytes < 1024 * 1024 * 1024 -> String.format("%.1f MB", bytes / (1024.0 * 1024.0))
            else -> String.format("%.1f GB", bytes / (1024.0 * 1024.0 * 1024.0))
        }
    }
}
