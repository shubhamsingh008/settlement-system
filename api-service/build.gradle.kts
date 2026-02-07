plugins {
	id("org.springframework.boot")
}

description = "Event Based Settlement Publisher - API Service"

dependencies {

	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.kafka:spring-kafka")
	implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

	implementation("com.fasterxml.jackson.core:jackson-databind")

	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.kafka:spring-kafka-test")

	implementation("org.projectlombok:lombok:1.18.42")
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")
	implementation("jakarta.validation:jakarta.validation-api:3.1.1")

	annotationProcessor("org.projectlombok:lombok")
}

