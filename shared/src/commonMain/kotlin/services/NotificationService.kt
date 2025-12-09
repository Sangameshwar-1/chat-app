package com.chatapp.shared.services

/**
 * Service for handling push notifications
 */
expect class NotificationService {
    /**
     * Initialize notification service
     */
    fun initialize()
    
    /**
     * Request notification permission
     */
    suspend fun requestPermission(): Boolean
    
    /**
     * Get FCM token
     */
    suspend fun getFcmToken(): String?
    
    /**
     * Show notification
     */
    fun showNotification(
        title: String,
        message: String,
        chatId: String,
        senderId: String
    )
    
    /**
     * Cancel notification
     */
    fun cancelNotification(chatId: String)
    
    /**
     * Cancel all notifications
     */
    fun cancelAllNotifications()
    
    /**
     * Create notification channel (Android only)
     */
    fun createNotificationChannel()
    
    /**
     * Handle notification click
     */
    fun handleNotificationClick(chatId: String)
}
