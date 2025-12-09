package com.chatapp.shared.viewmodels

import com.chatapp.shared.firebase.FirebaseChatRepository
import com.chatapp.shared.firebase.FirebaseStorageRepository
import com.chatapp.shared.models.Group
import com.chatapp.shared.models.GroupSettings
import com.chatapp.shared.utils.Validators
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for group operations
 */
class GroupsViewModel(
    private val chatRepository: FirebaseChatRepository,
    private val storageRepository: FirebaseStorageRepository,
    private val scope: CoroutineScope
) {
    private val _selectedGroup = MutableStateFlow<Group?>(null)
    val selectedGroup: StateFlow<Group?> = _selectedGroup.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    private val _uploadProgress = MutableStateFlow(0f)
    val uploadProgress: StateFlow<Float> = _uploadProgress.asStateFlow()
    
    /**
     * Create a new group
     */
    suspend fun createGroup(
        name: String,
        description: String,
        memberIds: List<String>,
        creatorId: String,
        imageData: ByteArray? = null
    ): Result<String> {
        if (!Validators.isValidGroupName(name)) {
            return Result.failure(Exception("Group name must be 3-100 characters"))
        }
        
        if (memberIds.isEmpty()) {
            return Result.failure(Exception("Group must have at least one member"))
        }
        
        _isLoading.value = true
        
        var photoUrl = ""
        
        // Upload group image if provided
        if (imageData != null) {
            val uploadResult = storageRepository.uploadWithProgress(
                path = "temp",
                data = imageData,
                fileName = "group_${System.currentTimeMillis()}.jpg"
            ) { progress ->
                _uploadProgress.value = progress
            }
            
            uploadResult.fold(
                onSuccess = { url -> photoUrl = url },
                onFailure = { 
                    _isLoading.value = false
                    return Result.failure(it)
                }
            )
        }
        
        val group = Group(
            name = name,
            description = description,
            photoUrl = photoUrl,
            createdBy = creatorId,
            members = memberIds + creatorId,
            admins = listOf(creatorId),
            settings = GroupSettings()
        )
        
        return chatRepository.createGroupChat(group, creatorId).also {
            _isLoading.value = false
            _uploadProgress.value = 0f
        }
    }
    
    /**
     * Update group info
     */
    suspend fun updateGroupInfo(
        groupId: String,
        name: String? = null,
        description: String? = null,
        imageData: ByteArray? = null
    ): Result<Unit> {
        if (name != null && !Validators.isValidGroupName(name)) {
            return Result.failure(Exception("Group name must be 3-100 characters"))
        }
        
        _isLoading.value = true
        
        var photoUrl: String? = null
        
        // Upload new group image if provided
        if (imageData != null) {
            val uploadResult = storageRepository.uploadWithProgress(
                path = "temp",
                data = imageData,
                fileName = "group_${groupId}_${System.currentTimeMillis()}.jpg"
            ) { progress ->
                _uploadProgress.value = progress
            }
            
            uploadResult.fold(
                onSuccess = { url -> photoUrl = url },
                onFailure = { 
                    _isLoading.value = false
                    return Result.failure(it)
                }
            )
        }
        
        return chatRepository.updateGroupInfo(groupId, name, description, photoUrl).also {
            _isLoading.value = false
            _uploadProgress.value = 0f
        }
    }
    
    /**
     * Add member to group
     */
    suspend fun addMember(groupId: String, userId: String): Result<Unit> {
        return chatRepository.addGroupMember(groupId, userId)
    }
    
    /**
     * Remove member from group
     */
    suspend fun removeMember(groupId: String, userId: String): Result<Unit> {
        return chatRepository.removeGroupMember(groupId, userId)
    }
    
    /**
     * Make user admin
     */
    suspend fun makeAdmin(groupId: String, userId: String): Result<Unit> {
        return chatRepository.makeAdmin(groupId, userId)
    }
    
    /**
     * Remove admin privileges
     */
    suspend fun removeAdmin(groupId: String, userId: String): Result<Unit> {
        return chatRepository.removeAdmin(groupId, userId)
    }
    
    /**
     * Leave group
     */
    suspend fun leaveGroup(groupId: String, userId: String): Result<Unit> {
        return chatRepository.leaveGroup(groupId, userId)
    }
    
    /**
     * Clear error
     */
    fun clearError() {
        _error.value = null
    }
}
