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

//    @Value("\${next.instance.host:localhost}")
//    private lateinit var nextHost: String
//
//    @Value("\${next.instance.port:8081}")
//    private lateinit var nextPort: String
//    private val networkPort = listOf(8080, 8081, 8082, 8083)

    // Format : "host1:port1,host2:port2,..."
    @Value("\${all.instances:localhost:8080,localhost:8081,localhost:8082,localhost:8083}")
    private lateinit var allInstancesStr: String

    private val restClient = RestClient.create()

    fun processChain(url: String, instances: Int): String {
        println("=== Je suis l'instance sur le port $currentPort ===")
        println("Cible : $url | Sauts restants : $instances")

        // CAS 1 : C'est la fin de la chaîne
        if (instances <= 0) {
            println("-> Fin de chaîne, j'appelle : $url")
            return restClient.get()
                .uri(url)
                .retrieve()
                .body<String>() ?: ""
        }

        // CAS 2 : Il reste des sauts, on passe à l'instance suivante
        else {
//            val availableNextPorts = networkPort.filter { it.toString() != currentPort }
//            val nextPort = availableNextPorts.random()
//
//            val nextHop = instances - 1
//            // On construit l'URL exacte qui pointe vers la PROCHAINE API
//            val nextUrl = "http://$nextHost:$nextPort/api/tor?url=$url&instances=$nextHop"
//            println("-> Je passe le relais à $nextHost:$nextPort")

            // Parser la liste et exclure le nœud courant
            val available = allInstancesStr.split(",")
                .map { it.split(":").let { (h, p) -> Pair(h, p) } }
                .filter { (_, port) -> port != currentPort }

            val (nextHost, nextPort) = available.random()

            val nextUrl = "http://$nextHost:$nextPort/api/tor?url=$url&instances=${instances - 1}"
            println("-> Je passe le relais à $nextHost:$nextPort")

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