plugins {
    kotlin("jvm") version "2.0.10"
}

group = "local.domain"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jooq:jooq:3.20.5")
    implementation("org.jooq:jooq-kotlin:3.20.5")
    implementation("com.h2database:h2:2.3.232")
    implementation("jakarta.xml.bind:jakarta.xml.bind-api:4.0.2")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}