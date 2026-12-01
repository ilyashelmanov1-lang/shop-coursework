# Интернет-магазин — Maven-проект

Учебный проект по лабораторной работе №2 (Maven). Исходный код перенесён из
лабораторной работы №1 и разделён на два модуля.

## Модули

- `module-core` — бизнес-логика: сущности `Product`, `Category`, `Customer`,
  сервис `ShopService`, демонстрационные данные.
- `module-cli` — консольный интерфейс `ConsoleUI` и точка входа `Main`.

## Требования

- JDK 17 или новее;
- Apache Maven 3.9+.

## Сборка и тесты

```sh
mvn clean test
mvn package
```

Fat-JAR собирается плагином Shade:

```sh
java -jar module-cli/target/module-cli-1.0-SNAPSHOT.jar
```

Профиль `prod` собирает исполняемый архив через Assembly Plugin:

```sh
mvn package -Pprod
java -jar module-cli/target/module-cli-prod-jar-with-dependencies.jar
```

## Полезные команды

```sh
mvn compile                 # компиляция
mvn test                    # тесты + отчёт JaCoCo
mvn install                 # установка в локальный репозиторий
mvn dependency:tree         # дерево зависимостей
mvn clean install -DskipTests
```

Отчёт о покрытии: `module-core/target/site/jacoco/index.html`.

## Зависимости и плагины

- JUnit 5 (`org.junit.jupiter:junit-jupiter:5.10.2`);
- JANSI 2.4.2;
- maven-surefire-plugin 3.2.5;
- maven-shade-plugin 3.5.1;
- maven-assembly-plugin 3.7.1 (профиль `prod`);
- jacoco-maven-plugin 0.8.12.

## Ветки репозитория

- `main` — лабораторная работа №1;
- `maven` — этот проект;
- `gradle` — аналогичный проект на Gradle.

## Автор

Шельманов Илья Сергеевич
