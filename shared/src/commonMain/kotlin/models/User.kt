package com.chatapp.shared.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val photoUrl: String = "",
    val phoneNumber: String = "",
    val bio: String = "",
    val isOnline: Boolean = false,
    val lastSeen: Long = 0L,
    val createdAt: Long = System.currentTimeMillis(),
    val fcmToken: String = "",
    val blockedUsers: List<String> = emptyList()
) {
    companion object {
        fun empty() = User()
    }
}
