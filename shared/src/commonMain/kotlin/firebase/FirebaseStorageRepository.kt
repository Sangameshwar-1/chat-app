package com.chatapp.shared.firebase

import com.chatapp.shared.models.MessageType

/**
 * Repository for Firebase Storage operations
 */
expect class FirebaseStorageRepository {
    /**
     * Upload profile image
     */
    suspend fun uploadProfileImage(userId: String, imageData: ByteArray, fileName: String): Result<String>
    
    /**
     * Upload group image
     */
    suspend fun uploadGroupImage(groupId: String, imageData: ByteArray, fileName: String): Result<String>
    
    /**
     * Upload chat media (image, video, audio)
     */
    suspend fun uploadChatMedia(
        chatId: String,
        mediaData: ByteArray,
        fileName: String,
        mediaType: MessageType
    ): Result<String>
    
    /**
     * Upload document/file
     */
    suspend fun uploadDocument(chatId: String, documentData: ByteArray, fileName: String): Result<String>
    
    /**
     * Upload with progress callback
     */
    suspend fun uploadWithProgress(
        path: String,
        data: ByteArray,
        fileName: String,
        onProgress: (Float) -> Unit
    ): Result<String>
    
    /**
     * Delete file from storage
     */
    suspend fun deleteFile(fileUrl: String): Result<Unit>
    
    /**
     * Get download URL for file
     */
    suspend fun getDownloadUrl(path: String): Result<String>
    
    /**
     * Generate thumbnail for image
     */
    suspend fun generateThumbnail(imageData: ByteArray, maxSize: Int = 200): ByteArray
    
    /**
     * Compress image
     */
    suspend fun compressImage(imageData: ByteArray, quality: Int = 80): ByteArray
}
