package com.chatapp.shared.models

import kotlinx.serialization.Serializable

@Serializable
data class Message(
    val id: String = "",
    val chatId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val senderPhotoUrl: String = "",
    val content: String = "",
    val type: MessageType = MessageType.TEXT,
    val timestamp: Long = System.currentTimeMillis(),
    val mediaUrl: String = "",
    val mediaFileName: String = "",
    val mediaSize: Long = 0L,
    val mediaDuration: Long = 0L, // For audio/video in seconds
    val thumbnailUrl: String = "",
    val readBy: List<String> = emptyList(),
    val deliveredTo: List<String> = emptyList(),
    val isEdited: Boolean = false,
    val editedAt: Long = 0L,
    val isDeleted: Boolean = false,
    val replyToMessageId: String = "",
    val reactions: Map<String, String> = emptyMap() // userId -> emoji
) {
    companion object {
        fun empty() = Message()
    }
}

@Serializable
enum class MessageType {
    TEXT,
    IMAGE,
    VIDEO,
    AUDIO,
    DOCUMENT,
    LOCATION,
    CONTACT
}
