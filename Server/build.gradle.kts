plugins {
    id("java")
    id("com.gradleup.shadow") version "9.6.1"
}

repositories {
    mavenCentral()
}


dependencies {
    implementation(project(":common"))

}


// ========================================
// Shadow JAR
// ========================================

tasks.named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>(
    "shadowJar"
) {
    archiveFileName.set(
        "TekitouWorldSimulator-Server-${project.version}.jar"
    )

    manifest {
        attributes["Main-Class"] =
            "com.mc1510ty.TekitouWorldSimulator.Server.Launcher"
    }
}

val shadowJarTask =
    tasks.named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>(
        "shadowJar"
    )

tasks.register<Exec>("run") {

    dependsOn(shadowJarTask)

    doFirst {

        val jarFile = shadowJarTask.get()
            .archiveFile.get().asFile.absolutePath

        if (System.getProperty("os.name")
                .lowercase().contains("windows")) {

            val command =
                "chcp 65001 > nul && java --enable-native-access=ALL-UNNAMED " +
                        "--sun-misc-unsafe-memory-access=allow " +
                        "-Xmx12G -Xms1G " +
                        "-XX:+UseZGC " +
                        "-jar \"$jarFile\" --memory-monitor && pause && exit"

            commandLine(
                "cmd",
                "/c",
                "start",
                "cmd",
                "/k",
                command
            )

        } else {

            commandLine(
                "java",
                "--enable-native-access=ALL-UNNAMED",
                "--sun-misc-unsafe-memory-access=allow",
                "-Xmx12G -Xmx1G",
                "-XX:+UseZGC",
                "-jar",
                jarFile,
                "--memory-monitor"
            )
        }
    }
}
