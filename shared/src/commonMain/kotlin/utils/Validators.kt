package com.chatapp.shared.utils

object Validators {
    /**
     * Validates email format
     */
    fun isValidEmail(email: String): Boolean {
        if (email.isBlank()) return false
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return emailRegex.matches(email)
    }
    
    /**
     * Validates password strength
     * At least 8 characters, contains letter and number
     */
    fun isValidPassword(password: String): Boolean {
        if (password.length < 8) return false
        val hasLetter = password.any { it.isLetter() }
        val hasDigit = password.any { it.isDigit() }
        return hasLetter && hasDigit
    }
    
    /**
     * Validates display name
     */
    fun isValidDisplayName(name: String): Boolean {
        return name.isNotBlank() && name.length in 2..50
    }
    
    /**
     * Validates phone number (basic validation)
     */
    fun isValidPhoneNumber(phone: String): Boolean {
        if (phone.isBlank()) return true // Optional field
        val phoneRegex = Regex("^\\+?[1-9]\\d{1,14}$")
        return phoneRegex.matches(phone)
    }
    
    /**
     * Validates group name
     */
    fun isValidGroupName(name: String): Boolean {
        return name.isNotBlank() && name.length in 3..100
    }
    
    /**
     * Validates message content
     */
    fun isValidMessageContent(content: String): Boolean {
        return content.isNotBlank() && content.length <= 5000
    }
    
    /**
     * Validates file size
     */
    fun isValidFileSize(sizeBytes: Long, maxSizeBytes: Long): Boolean {
        return sizeBytes > 0 && sizeBytes <= maxSizeBytes
    }
    
    /**
     * Validates image file extension
     */
    fun isValidImageFile(fileName: String): Boolean {
        val validExtensions = listOf("jpg", "jpeg", "png", "gif", "webp")
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in validExtensions
    }
    
    /**
     * Validates video file extension
     */
    fun isValidVideoFile(fileName: String): Boolean {
        val validExtensions = listOf("mp4", "mov", "avi", "mkv", "webm")
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in validExtensions
    }
    
    /**
     * Validates audio file extension
     */
    fun isValidAudioFile(fileName: String): Boolean {
        val validExtensions = listOf("mp3", "wav", "aac", "m4a", "ogg")
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in validExtensions
    }
    
    /**
     * Validates document file extension
     */
    fun isValidDocumentFile(fileName: String): Boolean {
        val validExtensions = listOf("pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "txt")
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in validExtensions
    }
    
    /**
     * Gets password strength level (0-3)
     */
    fun getPasswordStrength(password: String): Int {
        var strength = 0
        
        if (password.length >= 8) strength++
        if (password.any { it.isLowerCase() } && password.any { it.isUpperCase() }) strength++
        if (password.any { it.isDigit() }) strength++
        if (password.any { !it.isLetterOrDigit() }) strength++
        
        return minOf(strength, 3)
    }
    
    /**
     * Sanitizes user input to prevent XSS
     */
    fun sanitizeInput(input: String): String {
        return input.trim()
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#x27;")
            .replace("/", "&#x2F;")
    }
}
