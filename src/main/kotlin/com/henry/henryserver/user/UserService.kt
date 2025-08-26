package com.henry.henryserver.user

import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun getUserById(id: Long): User {
        return userRepository.findById(id)
            ?: throw NoSuchElementException("User not found with id: $id")
    }
}