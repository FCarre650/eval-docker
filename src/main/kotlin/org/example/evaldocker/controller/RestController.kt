package org.example.evaldocker.controller

import org.example.evaldocker.service.TorService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class TorController(private val torService: TorService) {

    @GetMapping("/tor")
    fun tor(
        @RequestParam url: String, // ex: https://google.fr
        @RequestParam instances: Int    // Nombre d'instances restants
    ): String {
        return torService.processChain(url, instances)
    }
}