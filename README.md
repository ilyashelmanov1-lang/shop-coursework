# Агрегатор CSV-данных о продажах

Учебное Java-приложение по дисциплине «Инструменты поддержки промышленной
разработки программного обеспечения» (лабораторная работа №3, вариант 5).

## Описание

Приложение читает CSV-файл с транзакциями продаж и формирует отчёт:

1. **Агрегация** — общая сумма продаж в разрезе регионов (`Region`).
2. **Топ продаж** — N самых дорогих транзакций с выводом `TransactionID`.
3. **Фильтрация** — все транзакции выбранного товара (`ProductID`).

Технологии: Java 11+, Gradle (Kotlin DSL), JUnit 5, JaCoCo,
GitHub Actions.

## Формат входных данных

```csv
TransactionID,Date,ProductID,Amount,Region
1001,2025-10-10,P-123,150.00,North
1002,2025-10-10,P-456,20.50,South
1003,2025-10-11,P-123,150.00,West
```

Поддерживаются разделители `,` и `;`, значения в кавычках, BOM в начале
файла и пустые строки.

## Пример работы

Конфигурация `app.properties`:

```properties
csv.input.path=./data/sales.csv
filter.product.id=P-456
report.top.sales.count=10
csv.separator=,
report.output=STDOUT
```

Запуск:

```sh
./gradlew run --args="app.properties"
```

Вывод:

```text
--- Sales by Region ---
East: 585.25
North: 1665.75
South: 920.49
West: 170.50

--- Top 10 Sales (ID) ---
1007
1011
1009
1004
1001
1003
1006
1005
1012
1002

--- Filtered by Product P-456 ---
1002,2025-10-10,P-456,20.50,South
1005,2025-10-12,P-456,75.25,East
1008,2025-10-13,P-456,20.50,West
1012,2025-10-15,P-456,60.00,East
```

## Сборка

```sh
./gradlew clean build
```

В Windows используйте `gradlew.bat`:

```bat
gradlew.bat clean build
```

Готовый JAR-файл: `build/libs/sales-aggregator-1.0.0.jar`.

Запуск JAR:

```sh
java -jar build/libs/sales-aggregator-1.0.0.jar app.properties
```

## Конфигурация

Файл `app.properties` создаётся на основе `app.properties.example` и
**не попадает в Git** (добавлен в `.gitignore`).

| Параметр | Обязательный | Описание |
|---|---|---|
| `csv.input.path` | да | путь к входному CSV-файлу |
| `filter.product.id` | да | идентификатор товара для фильтрации |
| `report.top.sales.count` | да | количество записей в топе ( > 0 ) |
| `csv.separator` | да | разделитель CSV: `,` или `;` |
| `report.output` | да | `STDOUT` или `FILE` |
| `report.file.path` | для `FILE` | путь к файлу отчёта |

Путь к файлу конфигурации можно передать первым аргументом командной строки;
по умолчанию используется `app.properties` в текущем каталоге.

## Тесты и покрытие

```sh
./gradlew test
```

Отчёт о тестах: `build/reports/tests/test/index.html`.
Отчёт JaCoCo: `build/reports/jacoco/test/html/index.html`.

Сборка `./gradlew build` падает, если покрытие строк бизнес-логики
(`service`, `model`, `config`, `report`) ниже 80%.

## CI/CD

Workflow `.github/workflows/ci.yml` запускается при push в ветку `lab3`:

- матрица JDK 11, 17 и 21;
- кэширование `~/.gradle/caches` и `~/.gradle/wrapper`;
- `./gradlew clean build` (компиляция, тесты, JaCoCo-проверка);
- публикация JAR как артефакта сборки.

## Структура проекта

```text
src/main/java/by/gstu/sales/
├── App.java
├── config/        — загрузка app.properties
├── exception/     — исключения приложения
├── model/         — модель Sale
├── report/        — формирование и вывод отчёта
└── service/       — чтение CSV и аналитика
```

## Автор

Шельманов Илья Сергеевич
