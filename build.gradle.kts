plugins {
    application
    id("com.gradleup.shadow") version "9.0.1"
    `maven-publish`
}

group = "org.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.0")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            groupId = "org.example"
            artifactId = "todo-app"
            version = "1.0.0"
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "GitHubPackages"
            // ВАЖНО: Замените ссылку на ваш реальный репозиторий!
            url = uri("https://maven.pkg.github.com/koldun737/todo-app")
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

application {
    mainClass.set("org.example.Main")
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    archiveBaseName.set("todo-app")
    archiveClassifier.set("all")
    archiveVersion.set("")
}