package com.chatapp.shared.viewmodels

import com.chatapp.shared.firebase.FirebaseAuthRepository
import com.chatapp.shared.firebase.FirebaseUserRepository
import com.chatapp.shared.models.User
import com.chatapp.shared.services.PresenceService
import com.chatapp.shared.utils.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for authentication operations
 */
class AuthViewModel(
    private val authRepository: FirebaseAuthRepository,
    private val userRepository: FirebaseUserRepository,
    private val presenceService: PresenceService
) {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    sealed class AuthState {
        object Initial : AuthState()
        object Loading : AuthState()
        data class Success(val user: User) : AuthState()
        data class Error(val message: String) : AuthState()
        object SignedOut : AuthState()
    }
    
    /**
     * Initialize auth state observer
     */
    suspend fun initializeAuthState() {
        authRepository.observeAuthState().collect { user ->
            _currentUser.value = user
            if (user != null) {
                presenceService.setOnline(user.uid)
                _authState.value = AuthState.Success(user)
            } else {
                _authState.value = AuthState.SignedOut
            }
        }
    }
    
    /**
     * Sign in with email and password
     */
    suspend fun signInWithEmail(email: String, password: String) {
        if (!Validators.isValidEmail(email)) {
            _authState.value = AuthState.Error("Invalid email format")
            return
        }
        
        if (!Validators.isValidPassword(password)) {
            _authState.value = AuthState.Error("Password must be at least 8 characters with letters and numbers")
            return
        }
        
        _authState.value = AuthState.Loading
        
        authRepository.signInWithEmail(email, password)
            .onSuccess { user ->
                presenceService.setOnline(user.uid)
                _authState.value = AuthState.Success(user)
            }
            .onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Sign in failed")
            }
    }
    
    /**
     * Sign up with email and password
     */
    suspend fun signUpWithEmail(email: String, password: String, displayName: String) {
        if (!Validators.isValidEmail(email)) {
            _authState.value = AuthState.Error("Invalid email format")
            return
        }
        
        if (!Validators.isValidPassword(password)) {
            _authState.value = AuthState.Error("Password must be at least 8 characters with letters and numbers")
            return
        }
        
        if (!Validators.isValidDisplayName(displayName)) {
            _authState.value = AuthState.Error("Display name must be 2-50 characters")
            return
        }
        
        _authState.value = AuthState.Loading
        
        authRepository.signUpWithEmail(email, password, displayName)
            .onSuccess { user ->
                userRepository.saveUser(user)
                presenceService.setOnline(user.uid)
                _authState.value = AuthState.Success(user)
            }
            .onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Sign up failed")
            }
    }
    
    /**
     * Sign in with Google
     */
    suspend fun signInWithGoogle() {
        _authState.value = AuthState.Loading
        
        authRepository.signInWithGoogle()
            .onSuccess { user ->
                userRepository.saveUser(user)
                presenceService.setOnline(user.uid)
                _authState.value = AuthState.Success(user)
            }
            .onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Google sign in failed")
            }
    }
    
    /**
     * Sign out
     */
    suspend fun signOut() {
        currentUser.value?.let { user ->
            presenceService.setOffline(user.uid)
        }
        
        authRepository.signOut()
            .onSuccess {
                _authState.value = AuthState.SignedOut
                _currentUser.value = null
            }
            .onFailure { error ->
                _authState.value = AuthState.Error(error.message ?: "Sign out failed")
            }
    }
    
    /**
     * Send password reset email
     */
    suspend fun sendPasswordResetEmail(email: String): Result<Unit> {
        if (!Validators.isValidEmail(email)) {
            return Result.failure(Exception("Invalid email format"))
        }
        return authRepository.sendPasswordResetEmail(email)
    }
    
    /**
     * Update user profile
     */
    suspend fun updateProfile(displayName: String?, photoUrl: String?): Result<Unit> {
        if (displayName != null && !Validators.isValidDisplayName(displayName)) {
            return Result.failure(Exception("Display name must be 2-50 characters"))
        }
        
        val result = authRepository.updateProfile(displayName, photoUrl)
        if (result.isSuccess) {
            currentUser.value?.let { user ->
                val updatedUser = user.copy(
                    displayName = displayName ?: user.displayName,
                    photoUrl = photoUrl ?: user.photoUrl
                )
                userRepository.saveUser(updatedUser)
                _currentUser.value = updatedUser
            }
        }
        return result
    }
    
    /**
     * Reset auth state
     */
    fun resetAuthState() {
        _authState.value = AuthState.Initial
    }
}
