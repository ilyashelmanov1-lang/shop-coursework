# История команд — лабораторная работа №3

## Сборка и тесты

```sh
gradle clean build
gradle test
```

## Запуск

```sh
cp app.properties.example app.properties
gradle run --args="app.properties"
```

Или через JAR:

```sh
java -jar build/libs/sales-aggregator-1.0.0.jar app.properties
```

## Покрытие JaCoCo

```sh
gradle test jacocoTestReport
gradle jacocoTestCoverageVerification
```

Отчёт: `build/reports/jacoco/test/html/index.html`.

## Проверка конфигурации

```sh
gradle run --args="app.properties"
```

При `report.output=FILE` отчёт записывается по пути `report.file.path`.

## CI/CD

```sh
git push origin lab3
gh run list --branch lab3
gh run watch
```

Workflow `.github/workflows/ci.yml`:

- запускается при push в `lab3`;
- матрица JDK 11, 17, 21;
- кэширование Gradle;
- `./gradlew clean build`;
- публикация JAR как артефакта.
