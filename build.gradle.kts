import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.jvm.tasks.Jar

plugins {
    java
    application
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral() 
}

application {
    mainClass.set("gamebook.view.Main")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

dependencies {
    // Dépendances de test JUnit
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.0")

        // Ajout de Mockito pour les tests
    testImplementation("org.mockito:mockito-core:5.0.0")

    // Ajout de l'extension Mockito pour JUnit Jupiter
    testImplementation("org.mockito:mockito-junit-jupiter:5.0.0")
}


tasks.test {
    useJUnitPlatform()
}

tasks.named<Jar>("jar") {
    manifest {
        attributes["Main-Class"] = "gamebook.view.Main"
    }
}

tasks.register<Copy>("montefiore") {
    group = "build"
    dependsOn(tasks.jar)
    val jarFile = tasks.jar.get().archiveFile
    from(jarFile)
    into(rootDir)
    rename(jarFile.get().asFile.name, "GameBookEditor.jar")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}
