package com.chatapp.shared.firebase

import com.chatapp.shared.models.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository for User-related Firestore operations
 */
expect class FirebaseUserRepository {
    /**
     * Create or update user in Firestore
     */
    suspend fun saveUser(user: User): Result<Unit>
    
    /**
     * Get user by ID
     */
    suspend fun getUserById(uid: String): Result<User?>
    
    /**
     * Observe user changes
     */
    fun observeUser(uid: String): Flow<User?>
    
    /**
     * Update user online status
     */
    suspend fun updateOnlineStatus(uid: String, isOnline: Boolean): Result<Unit>
    
    /**
     * Update last seen timestamp
     */
    suspend fun updateLastSeen(uid: String, timestamp: Long): Result<Unit>
    
    /**
     * Update FCM token
     */
    suspend fun updateFcmToken(uid: String, token: String): Result<Unit>
    
    /**
     * Search users by name or email
     */
    suspend fun searchUsers(query: String, limit: Int = 50): Result<List<User>>
    
    /**
     * Get all users (paginated)
     */
    suspend fun getUsers(lastUser: User? = null, limit: Int = 50): Result<List<User>>
    
    /**
     * Block user
     */
    suspend fun blockUser(currentUserId: String, userIdToBlock: String): Result<Unit>
    
    /**
     * Unblock user
     */
    suspend fun unblockUser(currentUserId: String, userIdToUnblock: String): Result<Unit>
    
    /**
     * Get blocked users
     */
    suspend fun getBlockedUsers(uid: String): Result<List<String>>
    
    /**
     * Update user profile
     */
    suspend fun updateUserProfile(
        uid: String,
        displayName: String? = null,
        photoUrl: String? = null,
        bio: String? = null,
        phoneNumber: String? = null
    ): Result<Unit>
    
    /**
     * Delete user data
     */
    suspend fun deleteUser(uid: String): Result<Unit>
}
