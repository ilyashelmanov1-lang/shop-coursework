# Интернет-магазин — Maven-проект

Учебный проект по лабораторной работе №2. Исходный код перенесён из
лабораторной работы №1 и оформлен как Maven-проект.

## Требования

- JDK 17 или новее;
- Apache Maven 3.9+.

## Сборка и тесты

```sh
mvn clean test
mvn package
```

Исполняемый JAR собирается плагином Shade:

```sh
java -jar target/shop-app-1.0-SNAPSHOT.jar
```

## Полезные команды

```sh
mvn compile                 # компиляция
mvn test                    # тесты + отчёт JaCoCo
mvn package                 # сборка fat-JAR
mvn install                 # установка в локальный репозиторий
mvn dependency:tree         # дерево зависимостей
mvn clean                   # очистка
```

Отчёт о покрытии: `target/site/jacoco/index.html`.

## Зависимости и плагины

- JUnit 5 (`org.junit.jupiter:junit-jupiter:5.10.2`);
- JANSI 2.4.2;
- maven-compiler-plugin 3.13.0;
- maven-surefire-plugin 3.2.5;
- maven-shade-plugin 3.5.1;
- jacoco-maven-plugin 0.8.12.

## Ветки репозитория

- `main` — лабораторная работа №1;
- `maven` — этот проект;
- `gradle` — аналогичный проект на Gradle;
- `lab3` — лабораторная работа №3.

## Автор

Шельманов Илья Сергеевич
