package com.pucetec.demo.controllers

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DemoController {
    private val logger = LoggerFactory.getLogger(DemoController::class.java)
    @GetMapping("/api/hello")
    fun sayHello(): String {
        return "Hello World"
    }
    @GetMapping("/api/hello-object")
    fun sayHelloObject(): Response {
        return Response(
            message = "Hello World",
            from = "Spring"
        )
    }
    @GetMapping("/api/info")
    fun info(): Response {
        val message:String = "Este es un mensaje informativo"
        logger.warn(message)
        return Response(
            message = message,
            from = "Spring"
        )
    }
    @GetMapping("/api/error")
    fun error(): Response {
        val error:String = "Este es un mensaje de error"
        logger.error(error)
        return Response(
            message = error,
            from = "Spring"
        )
    }
}

data class Response(
    val message: String,
    val from:String
)