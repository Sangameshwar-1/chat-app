package com.chatapp.shared.firebase

import com.chatapp.shared.models.User
import com.chatapp.shared.utils.Constants
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Firebase Authentication operations
 * Platform-specific implementations in androidMain and jsMain
 */
expect class FirebaseAuthRepository {
    /**
     * Sign in with email and password
     */
    suspend fun signInWithEmail(email: String, password: String): Result<User>
    
    /**
     * Sign up with email and password
     */
    suspend fun signUpWithEmail(email: String, password: String, displayName: String): Result<User>
    
    /**
     * Sign in with Google
     */
    suspend fun signInWithGoogle(): Result<User>
    
    /**
     * Sign out current user
     */
    suspend fun signOut(): Result<Unit>
    
    /**
     * Get current authenticated user
     */
    suspend fun getCurrentUser(): User?
    
    /**
     * Observe authentication state changes
     */
    fun observeAuthState(): Flow<User?>
    
    /**
     * Send password reset email
     */
    suspend fun sendPasswordResetEmail(email: String): Result<Unit>
    
    /**
     * Update user profile
     */
    suspend fun updateProfile(displayName: String?, photoUrl: String?): Result<Unit>
    
    /**
     * Update email
     */
    suspend fun updateEmail(newEmail: String): Result<Unit>
    
    /**
     * Update password
     */
    suspend fun updatePassword(newPassword: String): Result<Unit>
    
    /**
     * Delete account
     */
    suspend fun deleteAccount(): Result<Unit>
    
    /**
     * Reauthenticate user
     */
    suspend fun reauthenticate(email: String, password: String): Result<Unit>
}
