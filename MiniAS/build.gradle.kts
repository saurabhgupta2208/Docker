plugins {
    java
    id("org.springframework.boot") version "4.0.0-M3" // Updated stable version
    id("io.spring.dependency-management") version "1.1.7"
}

allprojects {
    group = "com.miniAS"
    version = "1.0.0"

    repositories {
        // First check local Maven repo
        mavenLocal()
        // Fallback to your local folder for offline sharing
        maven {
            url = uri("/home/saurabh/gradle-repo")
        }
        // Finally, Maven Central if not found locally
        mavenCentral()
    }
}

extra["springCloudVersion"] = "2025.1.0-M3"

subprojects {
    apply(plugin = "java")
    apply(plugin = "io.spring.dependency-management")

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.release.set(21)
    }
}

// -------------------
// Task to sync all dependencies to /home/saurabh/gradle-repo
// -------------------
tasks.register<Copy>("syncDependenciesToLocalRepo") {
    group = "build"
    description = "Sync all resolved dependencies to /home/saurabh/gradle-repo"

    val outputDir = file("/home/saurabh/gradle-repo")

    val allDeps = configurations
        .filter { it.isCanBeResolved }
        .flatMap { it.resolvedConfiguration.resolvedArtifacts }

    allDeps.forEach { dep ->
        val module = dep.moduleVersion.id
        val groupPath = module.group.replace('.', '/')
        val artifact = module.name
        val version = module.version
        val destDir = file("$outputDir/$groupPath/$artifact/$version")

        copy {
            from(dep.file)
            into(destDir)
            rename { "${artifact}-${version}.jar" }
            duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        }
    }
}

// Automatically configure mainClass for bootJar if Spring Boot plugin applied
plugins.withId("org.springframework.boot") {
    tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
        // Convention: com.example.<moduleName>.<ModuleName>Application
        val moduleNameCapitalized = project.name.replaceFirstChar { it.uppercase() }
        mainClass.set("com.miniAS.${project.name}.${moduleNameCapitalized}Application")
    }
}