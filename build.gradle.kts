plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.fusesource.jansi:jansi:2.4.2")

    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

application {
    mainClass = "by.gstu.shop.Main"
}

tasks.test {
    useJUnitPlatform()
}

// Пользовательская задача (лабораторная работа №2)
tasks.register("my-task") {
    doLast {
        println("This is my task")
    }
}
