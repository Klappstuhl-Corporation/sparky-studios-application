import io.papermc.paperweight.userdev.ReobfArtifactConfiguration

plugins {
    id("java")
    alias(libs.plugins.shadow) apply true
    kotlin("jvm") version "2.4.10" apply true
    alias(libs.plugins.paperweight) apply true
    alias(libs.plugins.runPaper) apply true
    kotlin("plugin.lombok") version "2.4.10"
}

val groupId: String by project
val projectVersion: String by project
val paperApiVersion: String by project

group = groupId
version = projectVersion

repositories {
    mavenCentral()
}

dependencies {
    paperweight.paperDevBundle(paperApiVersion)

    implementation(kotlin("stdlib"))
    testImplementation(kotlin("test"))
}

paperweight.reobfArtifactConfiguration = ReobfArtifactConfiguration.MOJANG_PRODUCTION

val localServerDir = "/mnt/externe_ssd/Development/projects/minecraft/sparky-studios-application/dev"
val serverPort = 25565

tasks {
    shadowJar {
        mergeServiceFiles()
        archiveClassifier.set("")
    }

    build {
        dependsOn(shadowJar)
    }
}

tasks {
    runServer {
        minecraftVersion("26.2")
        runDirectory.set(file(localServerDir))

        jvmArgs(
            "-Dcom.mojang.eula.agree=true", "-Dserver.port=$serverPort"
        )

        doFirst {
            val serverProperties = file("$localServerDir/server.properties")
            val bukkitYml = file("$localServerDir/bukkit.yml")

            listOf(serverProperties, bukkitYml).forEach { file ->
                file.parentFile.mkdirs()
            }
            serverProperties.writeText(
                """
                allow-nether=false
                enable-command-block=true
                gamemode=creative
                level-type=minecraft\:flat
                motd=A local Paper server
                """.trimIndent()
            )
            bukkitYml.writeText(
                """
                settings:
                  allow-end: false
                """.trimIndent()
            )
        }
    }

    test {
        useJUnitPlatform()
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}