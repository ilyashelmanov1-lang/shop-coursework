# Интернет-магазин — Gradle-проект

Учебный проект по лабораторной работе №2 (Gradle). Исходный код перенесён из
лабораторной работы №1.

## Требования

- JDK 17 или новее;
- Gradle 8.10+ (или wrapper `gradlew`).

## Сборка и запуск

```sh
gradle build
gradle run
```

В Windows:

```bat
gradlew.bat build
gradlew.bat run
```

Пользовательская задача:

```sh
gradle my-task
```

Список задач:

```sh
gradle tasks
```

## Структура

```
shop-gradle/
├── build.gradle.kts   — плагины, зависимости, задача my-task
├── settings.gradle.kts
└── src/
    ├── main/java/by/gstu/shop/
    └── test/java/by/gstu/shop/
```

## Gradle Wrapper

Скрипты `gradlew` и `gradlew.bat` фиксируют версию Gradle из
`gradle/wrapper/gradle-wrapper.properties`, поэтому проект собирается
одинаково на любой машине:

```sh
./gradlew build
```

## Ветки репозитория

- `main` — лабораторная работа №1;
- `maven` — проект на Maven;
- `gradle` — этот проект;
- `lab3` — лабораторная работа №3.

## Автор

Шельманов Илья Сергеевич
