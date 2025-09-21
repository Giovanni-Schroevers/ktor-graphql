package com.example

import com.example.types.Greeting
import com.example.ui.GraphiQLPage
import com.expediagroup.graphql.server.ktor.*
import com.expediagroup.graphql.server.operations.Query
import io.ktor.http.ContentType
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.respondText
import io.ktor.server.routing.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

class HelloWorldQuery: Query {
    fun hello(): String = "Hello World!"
}


class GreetingQuery: Query {
    fun greet(name: String): Greeting = Greeting(greeting = "Hello, $name!", name = name)
}


fun Application.graphQLModule() {
    install(GraphQL) {
        schema {
            packages = listOf("com.example")
            queries = listOf(
                HelloWorldQuery(),
                GreetingQuery()
            )
        }
    }

    routing {
        graphQLPostRoute()
        graphQLGetRoute()
        graphQLSDLRoute()

        get("/playground") {
            call.respondText(GraphiQLPage.html(endpoint = "/graphql"), ContentType.Text.Html)
        }

    }

    install(StatusPages) {
        defaultGraphQLStatusPages()
    }
}