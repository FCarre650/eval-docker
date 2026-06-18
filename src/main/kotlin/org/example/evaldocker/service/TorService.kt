package org.example.evaldocker.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.body

@Service
class TorService {
    // On récupère le port actuel de l'instance. Par défaut 8080.
    @Value($$"${server.port:8080}")
    private lateinit var currentPort: String

    private val restClient = RestClient.create()

    fun processChain(url: String, instances: Int): String {
        println("=== Je suis l'instance sur le port $currentPort ===")
        println("Cible : $url | Sauts restants : $instances")

        // CAS 1 : C'est la fin de la chaîne
        if (instances <= 0) {
            return restClient.get()
                .uri(url)
                .retrieve()
                .body<String>() ?: ""
        }

        // CAS 2 : Il reste des sauts, on passe à l'instance suivante
        else {
            val nextPort = currentPort.toInt() + 1
            val nextInstances = instances - 1

            println("-> Je passe le relais à l'instance sur le port $nextPort...")

            // On construit l'URL exacte qui pointe vers la PROCHAINE API
            val nextUrl = "http://localhost:$nextPort/api/tor?url=$url&instances=$nextInstances"

            return restClient.get()
                .uri(nextUrl)
                .retrieve()
                .body<String>() ?: ""
        }
    }
}

//http://localhost:8080/api/tor?url=https://www.google.fr&instances=3
//http://localhost:8080/api/tor?url=https://www.youtube.com&instances=3
//http://localhost:8080/api/tor?url=https://www.wikipedia.org&instances=3
//http://localhost:8080/api/tor?url=https://example.com&instances=3