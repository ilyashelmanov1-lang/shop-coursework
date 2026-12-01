plugins {
    // Плагин application делает модуль исполняемым
    application
}

dependencies {
    implementation(project(":module-core"))
    implementation("org.fusesource.jansi:jansi:2.4.2")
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

// Передаём стандартный ввод в консольное приложение при запуске через gradle run
tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "by.gstu.shop.Main"
    }
}
