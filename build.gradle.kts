plugins {
    java
    application
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

application {
    mainClass.set("gamebook.view.Main")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.jar {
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
