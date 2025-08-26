package com.henry.henryserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class HenryServerApplication

fun main(args: Array<String>) {
    runApplication<HenryServerApplication>(*args)
}
