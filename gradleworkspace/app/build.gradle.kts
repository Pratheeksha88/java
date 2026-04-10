plugins {
    java
    application
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.commons:commons-lang3:3.12.0")
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.0")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

application {
    mainClass.set("gradleworkspace.App") // adjust to your package + class
}

tasks.test {
    useJUnitPlatform() // must be applied for JUnit 5
}

tasks.register("hello") {
    doLast {
        println("Hello from Gradle task!")
    }
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "gradleworkspace.App"
    }
}

