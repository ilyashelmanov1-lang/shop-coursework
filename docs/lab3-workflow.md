# Описание workflow GitHub Actions

Файл: `.github/workflows/ci.yml`.

## Триггеры

```yaml
on:
  push:
    branches: [ "lab3" ]
  pull_request:
    branches: [ "lab3" ]
```

Workflow запускается при каждом push в ветку `lab3` и при создании
pull request в неё.

## Матрица сборки

```yaml
strategy:
  matrix:
    java: [ "11", "17", "21" ]
```

Проект собирается и тестируется на трёх версиях JDK. Это проверяет
совместимость кода, написанного на уровне языка Java 11.

## Шаги

1. `actions/checkout@v4` — получение кода репозитория.
2. `actions/setup-java@v4` — установка Temurin JDK выбранной версии.
3. `actions/cache@v4` — кэширование `~/.gradle/caches` и `~/.gradle/wrapper`;
   ключ зависит от ОС и хэша Gradle-файлов.
4. `chmod +x gradlew` — выдача прав на запуск wrapper (Linux).
5. `./gradlew clean build --no-daemon` — компиляция, тесты, JaCoCo-проверка
   покрытия (не ниже 80%).
6. `actions/upload-artifact@v4` — публикация JAR для JDK 21.

## Результат

Вкладка **Actions** показывает три параллельные сборки (JDK 11, 17, 21).
Зелёная галочка означает, что компиляция, тесты и проверка покрытия
пройдены. В артефактах доступен файл `sales-aggregator-1.0.0.jar`.
