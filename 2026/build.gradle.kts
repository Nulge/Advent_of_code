plugins {
    kotlin("jvm") version "2.3.21"
    application
}

group = "aventofcode"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("aventofcode.MainKt")
}

tasks.test {
    useJUnitPlatform()
}