package org.example.evaldocker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EvalDockerApplication

fun main(args: Array<String>) {
    runApplication<EvalDockerApplication>(*args)
}
