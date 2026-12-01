# История команд — лабораторная работа №2 (Maven)

## Создание проекта

```sh
mvn archetype:generate -DgroupId=by.gstu.shop -DartifactId=shop-app -Dpackage=by.gstu.shop -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
```

## Зависимости

```sh
mvn dependency:resolve
mvn dependency:tree
```

## Жизненный цикл

```sh
mvn compile
mvn test
mvn package
mvn install
mvn clean
mvn clean install -DskipTests
```

## Запуск fat-JAR (Shade)

```sh
java -jar target/shop-app-1.0-SNAPSHOT.jar
```

## Многомодульная сборка

```sh
mvn package
java -jar module-cli/target/module-cli-1.0-SNAPSHOT.jar
```

## Профиль prod (Assembly)

```sh
mvn package -Pprod
java -jar module-cli/target/module-cli-prod-jar-with-dependencies.jar
```

## Покрытие JaCoCo

```sh
mvn test
```

Отчёт: `module-core/target/site/jacoco/index.html`.
