package com.chatapp.android.di

import com.chatapp.shared.firebase.FirebaseAuthRepository
import com.chatapp.shared.firebase.FirebaseChatRepository
import com.chatapp.shared.firebase.FirebaseStorageRepository
import com.chatapp.shared.firebase.FirebaseUserRepository
import com.chatapp.shared.services.NotificationService
import com.chatapp.shared.services.PresenceService
import com.chatapp.shared.viewmodels.AuthViewModel
import com.chatapp.shared.viewmodels.ChatViewModel
import com.chatapp.shared.viewmodels.GroupsViewModel
import com.chatapp.shared.viewmodels.UsersViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Repositories
    single { FirebaseAuthRepository() }
    single { FirebaseUserRepository() }
    single { FirebaseChatRepository() }
    single { FirebaseStorageRepository() }
    
    // Services
    single { NotificationService() }
    single { PresenceService() }
    
    // Coroutine Scope
    single { CoroutineScope(SupervisorJob() + Dispatchers.Main) }
    
    // ViewModels
    viewModel { AuthViewModel(get(), get(), get()) }
    viewModel { ChatViewModel(get(), get(), get(), get()) }
    viewModel { UsersViewModel(get(), get(), get()) }
    viewModel { GroupsViewModel(get(), get(), get()) }
}
