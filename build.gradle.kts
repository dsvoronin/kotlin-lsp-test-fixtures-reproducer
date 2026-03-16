plugins {
    kotlin("jvm") version "2.3.10"
    `java-test-fixtures`
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    testImplementation(testFixtures(project))
    testImplementation("org.junit.jupiter:junit-jupiter:5.13.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.13.2")
}

tasks.test {
    useJUnitPlatform()
}
