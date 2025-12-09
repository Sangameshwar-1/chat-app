package com.chatapp.shared.viewmodels

import com.chatapp.shared.firebase.FirebaseUserRepository
import com.chatapp.shared.models.User
import com.chatapp.shared.services.PresenceService
import com.chatapp.shared.utils.Constants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for user operations
 */
class UsersViewModel(
    private val userRepository: FirebaseUserRepository,
    private val presenceService: PresenceService,
    private val scope: CoroutineScope
) {
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()
    
    private val _searchResults = MutableStateFlow<List<User>>(emptyList())
    val searchResults: StateFlow<List<User>> = _searchResults.asStateFlow()
    
    private val _selectedUser = MutableStateFlow<User?>(null)
    val selectedUser: StateFlow<User?> = _selectedUser.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    private val _userPresence = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val userPresence: StateFlow<Map<String, Boolean>> = _userPresence.asStateFlow()
    
    /**
     * Load all users
     */
    fun loadUsers() {
        scope.launch {
            _isLoading.value = true
            
            userRepository.getUsers(limit = Constants.USERS_PAGE_SIZE)
                .onSuccess { userList ->
                    _users.value = userList
                    observePresence(userList.map { it.uid })
                }
                .onFailure { error ->
                    _error.value = error.message
                }
            
            _isLoading.value = false
        }
    }
    
    /**
     * Search users
     */
    fun searchUsers(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }
        
        scope.launch {
            _isLoading.value = true
            
            userRepository.searchUsers(query, Constants.USERS_PAGE_SIZE)
                .onSuccess { results ->
                    _searchResults.value = results
                }
                .onFailure { error ->
                    _error.value = error.message
                }
            
            _isLoading.value = false
        }
    }
    
    /**
     * Get user by ID
     */
    fun getUserById(userId: String) {
        scope.launch {
            userRepository.getUserById(userId)
                .onSuccess { user ->
                    _selectedUser.value = user
                }
                .onFailure { error ->
                    _error.value = error.message
                }
        }
    }
    
    /**
     * Observe user
     */
    fun observeUser(userId: String) {
        scope.launch {
            userRepository.observeUser(userId).collect { user ->
                _selectedUser.value = user
            }
        }
    }
    
    /**
     * Observe presence for multiple users
     */
    private fun observePresence(userIds: List<String>) {
        scope.launch {
            presenceService.observeMultiplePresence(userIds).collect { presenceMap ->
                _userPresence.value = presenceMap
            }
        }
    }
    
    /**
     * Block user
     */
    suspend fun blockUser(currentUserId: String, userIdToBlock: String): Result<Unit> {
        return userRepository.blockUser(currentUserId, userIdToBlock)
    }
    
    /**
     * Unblock user
     */
    suspend fun unblockUser(currentUserId: String, userIdToUnblock: String): Result<Unit> {
        return userRepository.unblockUser(currentUserId, userIdToUnblock)
    }
    
    /**
     * Clear search results
     */
    fun clearSearchResults() {
        _searchResults.value = emptyList()
    }
    
    /**
     * Clear error
     */
    fun clearError() {
        _error.value = null
    }
}
