package com.chatapp.shared.utils

object Constants {
    // Firebase Collections
    const val USERS_COLLECTION = "users"
    const val CHATS_COLLECTION = "chats"
    const val MESSAGES_COLLECTION = "messages"
    const val GROUPS_COLLECTION = "groups"
    
    // Firebase Storage Paths
    const val PROFILE_IMAGES_PATH = "profile_images"
    const val GROUP_IMAGES_PATH = "group_images"
    const val CHAT_MEDIA_PATH = "chat_media"
    const val CHAT_DOCUMENTS_PATH = "chat_documents"
    
    // Realtime Database Paths
    const val PRESENCE_PATH = "presence"
    const val TYPING_PATH = "typing"
    
    // Pagination
    const val MESSAGES_PAGE_SIZE = 50
    const val CHATS_PAGE_SIZE = 30
    const val USERS_PAGE_SIZE = 50
    
    // File Upload
    const val MAX_IMAGE_SIZE = 5 * 1024 * 1024 // 5 MB
    const val MAX_VIDEO_SIZE = 50 * 1024 * 1024 // 50 MB
    const val MAX_DOCUMENT_SIZE = 10 * 1024 * 1024 // 10 MB
    const val MAX_AUDIO_SIZE = 5 * 1024 * 1024 // 5 MB
    
    // Typing Indicator
    const val TYPING_TIMEOUT = 3000L // 3 seconds
    
    // Presence
    const val ONLINE_TIMEOUT = 60000L // 1 minute
    
    // Notification
    const val NOTIFICATION_CHANNEL_ID = "chat_messages"
    const val NOTIFICATION_CHANNEL_NAME = "Chat Messages"
    
    // SharedPreferences / LocalStorage Keys
    const val PREF_USER_ID = "user_id"
    const val PREF_THEME_MODE = "theme_mode"
    const val PREF_NOTIFICATIONS_ENABLED = "notifications_enabled"
}
