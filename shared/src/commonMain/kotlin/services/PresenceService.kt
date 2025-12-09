package com.chatapp.shared.services

import kotlinx.coroutines.flow.Flow

/**
 * Service for managing user presence (online/offline status)
 */
expect class PresenceService {
    /**
     * Initialize presence service
     */
    fun initialize(userId: String)
    
    /**
     * Set user as online
     */
    suspend fun setOnline(userId: String)
    
    /**
     * Set user as offline
     */
    suspend fun setOffline(userId: String)
    
    /**
     * Update last seen timestamp
     */
    suspend fun updateLastSeen(userId: String)
    
    /**
     * Observe user presence
     */
    fun observePresence(userId: String): Flow<Boolean>
    
    /**
     * Observe multiple users presence
     */
    fun observeMultiplePresence(userIds: List<String>): Flow<Map<String, Boolean>>
    
    /**
     * Clean up on disconnect
     */
    fun cleanup()
}
