package no.nav.hjelpemidler.personhendelse

import no.nav.hjelpemidler.configuration.EnvironmentVariable

object Configuration {
    val HTTP_PORT by EnvironmentVariable(transform = String::toInt)
    val KAFKA_APPLICATION_ID by EnvironmentVariable
    val KAFKA_RAPID_TOPIC by EnvironmentVariable
    val LEESAH_TOPIC by EnvironmentVariable
    val SKJERMEDE_PERSONER_STATUS_TOPIC by EnvironmentVariable
}
