package com.chatapp.android.ui.screens.users

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.chatapp.android.ui.theme.OnlineGreen
import com.chatapp.android.ui.theme.OfflineGray
import com.chatapp.shared.models.User
import com.chatapp.shared.viewmodels.AuthViewModel
import com.chatapp.shared.viewmodels.ChatViewModel
import com.chatapp.shared.viewmodels.UsersViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersScreen(
    onUserClick: (String) -> Unit,
    onBackClick: () -> Unit,
    usersViewModel: UsersViewModel = koinViewModel(),
    chatViewModel: ChatViewModel = koinViewModel(),
    authViewModel: AuthViewModel = koinViewModel()
) {
    val users by usersViewModel.users.collectAsState()
    val searchResults by usersViewModel.searchResults.collectAsState()
    val userPresence by usersViewModel.userPresence.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()
    
    var searchQuery by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        usersViewModel.loadUsers()
    }
    
    LaunchedEffect(searchQuery) {
        if (searchQuery.isNotEmpty()) {
            usersViewModel.searchUsers(searchQuery)
        } else {
            usersViewModel.clearSearchResults()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select User") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Search users...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true
            )
            
            val displayUsers = if (searchQuery.isEmpty()) users else searchResults
            
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(displayUsers.filter { it.uid != currentUser?.uid }) { user ->
                    UserListItem(
                        user = user,
                        isOnline = userPresence[user.uid] ?: false,
                        onClick = {
                            scope.launch {
                                chatViewModel.createPrivateChat(user.uid)
                                    .onSuccess { chatId ->
                                        onUserClick(chatId)
                                    }
                            }
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

@Composable
fun UserListItem(
    user: User,
    isOnline: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            AsyncImage(
                model = user.photoUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
            )
            
            // Online indicator
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .align(Alignment.BottomEnd)
            ) {
                Surface(color = if (isOnline) OnlineGreen else OfflineGray) {
                    Box(modifier = Modifier.fillMaxSize())
                }
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = user.displayName,
                style = MaterialTheme.typography.titleMedium
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = if (isOnline) "Online" else "Offline",
                style = MaterialTheme.typography.bodySmall,
                color = if (isOnline) OnlineGreen else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
