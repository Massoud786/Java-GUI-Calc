plugins {
    application
    java
}
repositories{
    mavenCentral()
}
dependencies {
    // JUnit 5 for testing
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
}
tasks.test {
    useJUnitPlatform()
}
application {
    mainClass.set("Main")
}
sourceSets {
    named("main") {
        java.setSrcDirs(listOf("calculator"))
    }
    named("test") {
        java.setSrcDirs(listOf("calculator", "test"))
    }
}