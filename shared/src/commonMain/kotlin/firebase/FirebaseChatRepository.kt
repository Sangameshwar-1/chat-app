package com.chatapp.shared.firebase

import com.chatapp.shared.models.Chat
import com.chatapp.shared.models.Message
import com.chatapp.shared.models.Group
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Chat and Message operations
 */
expect class FirebaseChatRepository {
    /**
     * Create a new one-on-one chat
     */
    suspend fun createPrivateChat(currentUserId: String, otherUserId: String): Result<String>
    
    /**
     * Create a new group chat
     */
    suspend fun createGroupChat(group: Group, creatorId: String): Result<String>
    
    /**
     * Get chat by ID
     */
    suspend fun getChatById(chatId: String): Result<Chat?>
    
    /**
     * Get all chats for a user
     */
    suspend fun getUserChats(userId: String): Flow<List<Chat>>
    
    /**
     * Send a message
     */
    suspend fun sendMessage(message: Message): Result<String>
    
    /**
     * Get messages for a chat (paginated)
     */
    fun getMessages(chatId: String, limit: Int = 50): Flow<List<Message>>
    
    /**
     * Get messages with pagination cursor
     */
    suspend fun getMessagesPaginated(
        chatId: String,
        lastMessage: Message? = null,
        limit: Int = 50
    ): Result<List<Message>>
    
    /**
     * Mark message as read
     */
    suspend fun markMessageAsRead(messageId: String, userId: String): Result<Unit>
    
    /**
     * Mark all messages in chat as read
     */
    suspend fun markChatAsRead(chatId: String, userId: String): Result<Unit>
    
    /**
     * Delete message
     */
    suspend fun deleteMessage(messageId: String, chatId: String): Result<Unit>
    
    /**
     * Edit message
     */
    suspend fun editMessage(messageId: String, chatId: String, newContent: String): Result<Unit>
    
    /**
     * React to message
     */
    suspend fun reactToMessage(messageId: String, chatId: String, userId: String, emoji: String): Result<Unit>
    
    /**
     * Remove reaction from message
     */
    suspend fun removeReaction(messageId: String, chatId: String, userId: String): Result<Unit>
    
    /**
     * Update typing indicator
     */
    suspend fun updateTypingIndicator(chatId: String, userId: String, isTyping: Boolean): Result<Unit>
    
    /**
     * Observe typing indicators
     */
    fun observeTypingIndicators(chatId: String): Flow<Map<String, Long>>
    
    /**
     * Mute/unmute chat
     */
    suspend fun muteChat(chatId: String, userId: String, mute: Boolean): Result<Unit>
    
    /**
     * Pin/unpin chat
     */
    suspend fun pinChat(chatId: String, userId: String, pin: Boolean): Result<Unit>
    
    /**
     * Archive/unarchive chat
     */
    suspend fun archiveChat(chatId: String, userId: String, archive: Boolean): Result<Unit>
    
    /**
     * Delete chat for user
     */
    suspend fun deleteChat(chatId: String, userId: String): Result<Unit>
    
    /**
     * Add member to group
     */
    suspend fun addGroupMember(groupId: String, userId: String): Result<Unit>
    
    /**
     * Remove member from group
     */
    suspend fun removeGroupMember(groupId: String, userId: String): Result<Unit>
    
    /**
     * Make user admin
     */
    suspend fun makeAdmin(groupId: String, userId: String): Result<Unit>
    
    /**
     * Remove admin
     */
    suspend fun removeAdmin(groupId: String, userId: String): Result<Unit>
    
    /**
     * Update group info
     */
    suspend fun updateGroupInfo(
        groupId: String,
        name: String? = null,
        description: String? = null,
        photoUrl: String? = null
    ): Result<Unit>
    
    /**
     * Leave group
     */
    suspend fun leaveGroup(groupId: String, userId: String): Result<Unit>
    
    /**
     * Get unread message count for user
     */
    suspend fun getUnreadCount(userId: String): Flow<Int>
}
