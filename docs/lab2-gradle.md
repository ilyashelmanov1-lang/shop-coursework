# История команд — лабораторная работа №2 (Gradle)

## Создание проекта

```sh
gradle init --type application --dsl kotlin --project-name shop-gradle --package by.gstu.shop --java-version 21 --test-framework junit-jupiter --no-split-project --use-defaults
```

## Сборка и запуск

```sh
gradle build
gradle run
gradle :module-cli:run
gradle tasks
```

## Пользовательская задача

```sh
gradle my-task
```

## Многомодульная сборка

```sh
gradle build
gradle :module-cli:run
```

## Инкрементальная сборка

Обычные задачи Gradle инкрементальны: повторный `gradle build` без изменений
выполняется быстрее, а неизменившиеся задачи помечаются `UP-TO-DATE`.

Инкрементальность собственной задачи обеспечивается объявлением входа и выхода:

```kotlin
tasks.register("generateBuildInfo") {
    val buildVersion = "2.1"
    inputs.property("buildVersion", buildVersion)
    outputs.dir(layout.buildDirectory.dir("generated"))
    doLast { /* запись build/generated/build-info.txt */ }
}
```

Проверка:

```sh
gradle generateBuildInfo   # задача выполняется, файл создаётся
gradle generateBuildInfo   # generateBuildInfo UP-TO-DATE
```

Изменение `buildVersion` меняет вход задачи — она выполняется заново.

## Gradle Wrapper

```sh
./gradlew build
```

В Windows:

```bat
gradlew.bat build
```
