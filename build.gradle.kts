plugins {
    id("application")
    id("java")
}

group = "org.example"
version = "1.0"

repositories {
    mavenCentral()
}

val javafxVersion = "21.0.2"
val osName = System.getProperty("os.name").lowercase()

fun detectPlatform(os: String): String = when {
    os.contains("win") -> "win"
    os.contains("mac") -> "mac"
    else -> "linux"
}

dependencies {
    implementation("org.openjfx:javafx-controls:$javafxVersion:${detectPlatform(osName)}")
    implementation("org.openjfx:javafx-graphics:$javafxVersion:${detectPlatform(osName)}")
    implementation("org.openjfx:javafx-base:$javafxVersion:${detectPlatform(osName)}")
    implementation("org.openjfx:javafx-media:$javafxVersion:${detectPlatform(osName)}")

}

application {
    mainClass.set("org.example.app.Launcher")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
