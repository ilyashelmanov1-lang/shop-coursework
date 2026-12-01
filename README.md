# Интернет-магазин — Gradle-проект

Учебный проект по лабораторной работе №2 (Gradle). Исходный код перенесён из
лабораторной работы №1 и разделён на два модуля.

## Модули

- `module-core` — бизнес-логика: сущности `Product`, `Category`, `Customer`,
  сервис `ShopService`, демонстрационные данные.
- `module-cli` — консольный интерфейс `ConsoleUI` и точка входа `Main`.

## Требования

- JDK 17 или новее;
- Gradle 8.10+ (или wrapper `gradlew`).

## Сборка и запуск

```sh
gradle build
gradle :module-cli:run
```

В Windows:

```bat
gradlew.bat build
gradlew.bat :module-cli:run
```

Пользовательская задача:

```sh
gradle my-task
```

Список задач:

```sh
gradle tasks
```

## Многомодульная структура

```
shop-gradle/
├── build.gradle.kts          — общие репозитории
├── settings.gradle.kts       — подключение модулей
├── module-core/
│   ├── build.gradle.kts
│   └── src/main/java/by/gstu/shop/{model,service}
└── module-cli/
    ├── build.gradle.kts
    └── src/main/java/by/gstu/shop/{Main.java,ui}
```

## Инкрементальная сборка

Gradle выполняет только изменившиеся задачи. Повторный `gradle build` без
изменений завершается значительно быстрее и помечает задачи как `UP-TO-DATE`.

Задача `generateBuildInfo` объявляет вход (`inputs.property`) и выход
(`outputs.dir`), поэтому её результат кэшируется:

```sh
gradle generateBuildInfo   # выполняется, создаётся build/generated/build-info.txt
gradle generateBuildInfo   # generateBuildInfo UP-TO-DATE — файл не пересоздаётся
```

Если изменить значение `buildVersion` в `build.gradle.kts`, вход задачи
изменится, и она выполнится заново.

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
- `gradle` — этот проект.

## Автор

Шельманов Илья Сергеевич
