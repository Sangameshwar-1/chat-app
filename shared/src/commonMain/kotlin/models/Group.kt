package com.chatapp.shared.models

import kotlinx.serialization.Serializable

@Serializable
data class Group(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val photoUrl: String = "",
    val createdBy: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val members: List<String> = emptyList(),
    val admins: List<String> = emptyList(),
    val lastMessage: Message? = null,
    val lastMessageTimestamp: Long = 0L,
    val unreadCount: Map<String, Int> = emptyMap(), // userId -> count
    val isTyping: Map<String, Long> = emptyMap(), // userId -> timestamp
    val settings: GroupSettings = GroupSettings()
) {
    companion object {
        fun empty() = Group()
    }
}

@Serializable
data class GroupSettings(
    val onlyAdminsCanPost: Boolean = false,
    val onlyAdminsCanEditGroupInfo: Boolean = true,
    val membersCanAddOthers: Boolean = false,
    val disappearingMessages: Boolean = false,
    val disappearingMessagesDuration: Long = 0L // in milliseconds
)

@Serializable
data class Chat(
    val id: String = "",
    val isGroup: Boolean = false,
    val participants: List<String> = emptyList(),
    val lastMessage: Message? = null,
    val lastMessageTimestamp: Long = 0L,
    val unreadCount: Map<String, Int> = emptyMap(), // userId -> count
    val isTyping: Map<String, Long> = emptyMap(), // userId -> timestamp
    val createdAt: Long = System.currentTimeMillis(),
    val mutedBy: List<String> = emptyList(),
    val pinnedBy: List<String> = emptyList(),
    val archivedBy: List<String> = emptyList(),
    val groupInfo: Group? = null
) {
    companion object {
        fun empty() = Chat()
    }
}
