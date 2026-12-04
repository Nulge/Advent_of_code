plugins {
    kotlin("jvm") version "2.3.21"
    application
}

group = "aventofcode"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2") // (adaptez la version si besoin)
}

application {
    mainClass.set("aventofcode.MainKt")
}

tasks.test {
    useJUnitPlatform()
}