package org.latesoft.feedflow

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@SpringBootApplication
@EnableJpaAuditing
class FeedflowApplication

fun main(args: Array<String>) {
	runApplication<FeedflowApplication>(*args)
}
