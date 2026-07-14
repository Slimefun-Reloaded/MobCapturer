plugins {
    id("java")
    id("maven-publish")
    id("io.freefair.lombok") version "9.5.0"
    id("com.gradleup.shadow") version "9.5.1"
    id("net.minecrell.plugin-yml.bukkit") version "0.6.0"
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://s01.oss.sonatype.org/content/groups/public/")
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://jitpack.io")
}

dependencies {
    compileOnly("dev.folia:folia-api:26.1.2.build.8-stable")
    compileOnly("com.github.Slimefun:Slimefun4:RC-37")
    implementation("org.bstats:bstats-bukkit:3.0.3")
    implementation("com.google.code.findbugs:jsr305:3.0.2")
    implementation("net.guizhanss:guizhanlib-all:2.5.0")
}

group = "io.github.thebusybiscuit"
version = "UNOFFICIAL"
description = "生物捕获器"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

publishing {
    publications.create<MavenPublication>("maven") {
        from(components["java"])
    }
}

tasks.compileJava {
    options.encoding = "UTF-8"
    options.release = 25
}

tasks.javadoc {
    options.encoding = "UTF-8"
}

tasks.shadowJar {
    fun doRelocate(from: String) {
        val last = from.split(".").last()
        relocate(from, "io.github.thebusybiscuit.mobcapturer.libs.$last")
    }
    doRelocate("org.bstats")
    doRelocate("javax.annotation")
    doRelocate("io.papermc.paperlib")
    minimize()
    archiveClassifier = ""
}

bukkit {
    main = "io.github.thebusybiscuit.mobcapturer.MobCapturer"
    apiVersion = "1.21"
    foliaSupported = true
    authors = listOf("TheBusyBiscuit", "ybw0014")
    description = "一个添加生物捕获工具的 Slimefun 附属插件"
    website = "https://github.com/Slimefun-Addon-Community/MobCapturer"
    depend = listOf("Slimefun")
}
