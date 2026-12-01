// Общие параметры для всех модулей проекта
allprojects {
    repositories {
        mavenCentral()
    }
}

// Пользовательская задача (лабораторная работа №2)
tasks.register("my-task") {
    group = "custom"
    description = "Демонстрационная задача из лабораторной работы №2"
    doLast {
        println("This is my task")
    }
}

// Инкрементальная задача: объявлены вход и выход, поэтому при повторном запуске
// без изменений Gradle помечает задачу как UP-TO-DATE и не выполняет её
tasks.register("generateBuildInfo") {
    group = "custom"
    description = "Формирует build/generated/build-info.txt (демонстрация инкрементальности)"

    val buildVersion = "2.1"
    val projectName = project.name
    val outputDir = layout.buildDirectory.dir("generated")

    inputs.property("buildVersion", buildVersion)
    outputs.dir(outputDir)

    doLast {
        val file = outputDir.get().file("build-info.txt").asFile
        file.parentFile.mkdirs()
        file.writeText("project=$projectName\nversion=$buildVersion\n")
        println("Создан файл: ${file.absolutePath}")
    }
}
