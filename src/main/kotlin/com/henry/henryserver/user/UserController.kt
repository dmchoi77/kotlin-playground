package com.henry.henryserver.user

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(private val userService: UserService) {

    @GetMapping("/api/users/{id}")
    fun getUser(@PathVariable id: Long): User {
        return userService.getUserById(id)
    }
}