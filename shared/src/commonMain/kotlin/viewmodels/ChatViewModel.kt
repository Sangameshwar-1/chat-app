package com.chatapp.shared.viewmodels

import com.chatapp.shared.firebase.FirebaseChatRepository
import com.chatapp.shared.firebase.FirebaseStorageRepository
import com.chatapp.shared.firebase.FirebaseUserRepository
import com.chatapp.shared.models.Chat
import com.chatapp.shared.models.Message
import com.chatapp.shared.models.MessageType
import com.chatapp.shared.utils.Constants
import com.chatapp.shared.utils.Validators
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

/**
 * ViewModel for chat operations
 */
class ChatViewModel(
    private val chatRepository: FirebaseChatRepository,
    private val storageRepository: FirebaseStorageRepository,
    private val userRepository: FirebaseUserRepository,
    private val scope: CoroutineScope
) {
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    val chats: StateFlow<List<Chat>> = _chats.asStateFlow()
    
    private val _currentChat = MutableStateFlow<Chat?>(null)
    val currentChat: StateFlow<Chat?> = _currentChat.asStateFlow()
    
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    private val _typingUsers = MutableStateFlow<Map<String, Long>>(emptyMap())
    val typingUsers: StateFlow<Map<String, Long>> = _typingUsers.asStateFlow()
    
    private val _uploadProgress = MutableStateFlow(0f)
    val uploadProgress: StateFlow<Float> = _uploadProgress.asStateFlow()
    
    private var typingJob: Job? = null
    private var currentUserId: String = ""
    
    /**
     * Initialize with user ID
     */
    fun initialize(userId: String) {
        currentUserId = userId
        loadUserChats(userId)
    }
    
    /**
     * Load all chats for user
     */
    private fun loadUserChats(userId: String) {
        scope.launch {
            chatRepository.getUserChats(userId).collect { chatList ->
                _chats.value = chatList.sortedByDescending { it.lastMessageTimestamp }
            }
        }
    }
    
    /**
     * Select a chat
     */
    fun selectChat(chatId: String) {
        scope.launch {
            _isLoading.value = true
            
            chatRepository.getChatById(chatId)
                .onSuccess { chat ->
                    _currentChat.value = chat
                    loadMessages(chatId)
                    markChatAsRead(chatId)
                    observeTypingIndicators(chatId)
                }
                .onFailure { error ->
                    _error.value = error.message
                }
            
            _isLoading.value = false
        }
    }
    
    /**
     * Load messages for chat
     */
    private fun loadMessages(chatId: String) {
        scope.launch {
            chatRepository.getMessages(chatId, Constants.MESSAGES_PAGE_SIZE).collect { messageList ->
                _messages.value = messageList.sortedBy { it.timestamp }
            }
        }
    }
    
    /**
     * Send text message
     */
    suspend fun sendTextMessage(chatId: String, content: String): Result<Unit> {
        if (!Validators.isValidMessageContent(content)) {
            return Result.failure(Exception("Message content is invalid"))
        }
        
        val user = userRepository.getUserById(currentUserId).getOrNull()
            ?: return Result.failure(Exception("User not found"))
        
        val message = Message(
            chatId = chatId,
            senderId = currentUserId,
            senderName = user.displayName,
            senderPhotoUrl = user.photoUrl,
            content = content,
            type = MessageType.TEXT,
            timestamp = System.currentTimeMillis()
        )
        
        return chatRepository.sendMessage(message)
            .onSuccess {
                stopTyping(chatId)
            }
    }
    
    /**
     * Send image message
     */
    suspend fun sendImageMessage(chatId: String, imageData: ByteArray, fileName: String): Result<Unit> {
        if (!Validators.isValidFileSize(imageData.size.toLong(), Constants.MAX_IMAGE_SIZE.toLong())) {
            return Result.failure(Exception("Image size exceeds maximum allowed size"))
        }
        
        _isLoading.value = true
        
        val uploadResult = storageRepository.uploadWithProgress(
            path = "${Constants.CHAT_MEDIA_PATH}/$chatId",
            data = imageData,
            fileName = fileName
        ) { progress ->
            _uploadProgress.value = progress
        }
        
        return uploadResult.fold(
            onSuccess = { imageUrl ->
                val user = userRepository.getUserById(currentUserId).getOrNull()
                    ?: return Result.failure(Exception("User not found"))
                
                val message = Message(
                    chatId = chatId,
                    senderId = currentUserId,
                    senderName = user.displayName,
                    senderPhotoUrl = user.photoUrl,
                    content = "Photo",
                    type = MessageType.IMAGE,
                    mediaUrl = imageUrl,
                    mediaFileName = fileName,
                    mediaSize = imageData.size.toLong(),
                    timestamp = System.currentTimeMillis()
                )
                
                chatRepository.sendMessage(message).also {
                    _isLoading.value = false
                    _uploadProgress.value = 0f
                }
            },
            onFailure = { error ->
                _isLoading.value = false
                _uploadProgress.value = 0f
                Result.failure(error)
            }
        )
    }
    
    /**
     * Send video message
     */
    suspend fun sendVideoMessage(chatId: String, videoData: ByteArray, fileName: String, duration: Long): Result<Unit> {
        if (!Validators.isValidFileSize(videoData.size.toLong(), Constants.MAX_VIDEO_SIZE.toLong())) {
            return Result.failure(Exception("Video size exceeds maximum allowed size"))
        }
        
        _isLoading.value = true
        
        val uploadResult = storageRepository.uploadWithProgress(
            path = "${Constants.CHAT_MEDIA_PATH}/$chatId",
            data = videoData,
            fileName = fileName
        ) { progress ->
            _uploadProgress.value = progress
        }
        
        return uploadResult.fold(
            onSuccess = { videoUrl ->
                val user = userRepository.getUserById(currentUserId).getOrNull()
                    ?: return Result.failure(Exception("User not found"))
                
                val message = Message(
                    chatId = chatId,
                    senderId = currentUserId,
                    senderName = user.displayName,
                    senderPhotoUrl = user.photoUrl,
                    content = "Video",
                    type = MessageType.VIDEO,
                    mediaUrl = videoUrl,
                    mediaFileName = fileName,
                    mediaSize = videoData.size.toLong(),
                    mediaDuration = duration,
                    timestamp = System.currentTimeMillis()
                )
                
                chatRepository.sendMessage(message).also {
                    _isLoading.value = false
                    _uploadProgress.value = 0f
                }
            },
            onFailure = { error ->
                _isLoading.value = false
                _uploadProgress.value = 0f
                Result.failure(error)
            }
        )
    }
    
    /**
     * Send document message
     */
    suspend fun sendDocumentMessage(chatId: String, documentData: ByteArray, fileName: String): Result<Unit> {
        if (!Validators.isValidFileSize(documentData.size.toLong(), Constants.MAX_DOCUMENT_SIZE.toLong())) {
            return Result.failure(Exception("Document size exceeds maximum allowed size"))
        }
        
        _isLoading.value = true
        
        val uploadResult = storageRepository.uploadDocument(chatId, documentData, fileName)
        
        return uploadResult.fold(
            onSuccess = { documentUrl ->
                val user = userRepository.getUserById(currentUserId).getOrNull()
                    ?: return Result.failure(Exception("User not found"))
                
                val message = Message(
                    chatId = chatId,
                    senderId = currentUserId,
                    senderName = user.displayName,
                    senderPhotoUrl = user.photoUrl,
                    content = fileName,
                    type = MessageType.DOCUMENT,
                    mediaUrl = documentUrl,
                    mediaFileName = fileName,
                    mediaSize = documentData.size.toLong(),
                    timestamp = System.currentTimeMillis()
                )
                
                chatRepository.sendMessage(message).also {
                    _isLoading.value = false
                }
            },
            onFailure = { error ->
                _isLoading.value = false
                Result.failure(error)
            }
        )
    }
    
    /**
     * Delete message
     */
    suspend fun deleteMessage(messageId: String, chatId: String): Result<Unit> {
        return chatRepository.deleteMessage(messageId, chatId)
    }
    
    /**
     * Edit message
     */
    suspend fun editMessage(messageId: String, chatId: String, newContent: String): Result<Unit> {
        if (!Validators.isValidMessageContent(newContent)) {
            return Result.failure(Exception("Message content is invalid"))
        }
        return chatRepository.editMessage(messageId, chatId, newContent)
    }
    
    /**
     * Mark chat as read
     */
    private suspend fun markChatAsRead(chatId: String) {
        chatRepository.markChatAsRead(chatId, currentUserId)
    }
    
    /**
     * Start typing indicator
     */
    fun startTyping(chatId: String) {
        typingJob?.cancel()
        typingJob = scope.launch {
            chatRepository.updateTypingIndicator(chatId, currentUserId, true)
            delay(Constants.TYPING_TIMEOUT)
            chatRepository.updateTypingIndicator(chatId, currentUserId, false)
        }
    }
    
    /**
     * Stop typing indicator
     */
    private suspend fun stopTyping(chatId: String) {
        typingJob?.cancel()
        chatRepository.updateTypingIndicator(chatId, currentUserId, false)
    }
    
    /**
     * Observe typing indicators
     */
    private fun observeTypingIndicators(chatId: String) {
        scope.launch {
            chatRepository.observeTypingIndicators(chatId).collect { typingMap ->
                _typingUsers.value = typingMap.filterKeys { it != currentUserId }
            }
        }
    }
    
    /**
     * Create private chat
     */
    suspend fun createPrivateChat(otherUserId: String): Result<String> {
        _isLoading.value = true
        return chatRepository.createPrivateChat(currentUserId, otherUserId).also {
            _isLoading.value = false
        }
    }
    
    /**
     * Mute/unmute chat
     */
    suspend fun muteChat(chatId: String, mute: Boolean): Result<Unit> {
        return chatRepository.muteChat(chatId, currentUserId, mute)
    }
    
    /**
     * Pin/unpin chat
     */
    suspend fun pinChat(chatId: String, pin: Boolean): Result<Unit> {
        return chatRepository.pinChat(chatId, currentUserId, pin)
    }
    
    /**
     * Archive/unarchive chat
     */
    suspend fun archiveChat(chatId: String, archive: Boolean): Result<Unit> {
        return chatRepository.archiveChat(chatId, currentUserId, archive)
    }
    
    /**
     * Delete chat
     */
    suspend fun deleteChat(chatId: String): Result<Unit> {
        return chatRepository.deleteChat(chatId, currentUserId)
    }
    
    /**
     * Clear error
     */
    fun clearError() {
        _error.value = null
    }
}
