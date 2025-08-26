package com.henry.henryserver.user

import org.springframework.stereotype.Repository

@Repository
class UserRepository {
    private val users = mutableMapOf<Long, User>()

    init {
        users[1L] = User(1, "Henry", "henry.choi@test.com")
        users[2L] = User(2, "Henry2", "henry.choi2@test.com")
    }

    fun findById(id: Long): User? {
        return users[id]
    }

}