description = "Event Based Settlement Processor"

plugins {
	id("org.springframework.boot")
}

dependencies {

	implementation("org.springframework.kafka:spring-kafka")
	implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.kafka:spring-kafka-test")

	implementation("org.projectlombok:lombok:1.18.42")
	annotationProcessor("org.projectlombok:lombok")
}
