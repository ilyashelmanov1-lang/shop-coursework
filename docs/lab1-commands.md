# История команд — лабораторная работа №1

## Настройка Git

```sh
git config --global user.name "Шельманов Илья Сергеевич"
git config --global user.email "47684367+Asayw@users.noreply.github.com"
git config --global init.defaultBranch main
```

## Создание репозитория

```sh
git init
git status
```

## Первый коммит

```sh
git add .gitignore README.md CHANGELOG.md run.cmd run.sh
git commit -m "v0.1: начальная структура проекта"
git tag -a v0.1 -m "Версия 0.1: структура репозитория"
```

## Ветки и слияние

```sh
git switch -c feature/models
git add src/main/java/by/gstu/shop/model
git commit -m "feat: модели предметной области"
git switch main
git merge --no-ff feature/models
git tag -a v0.2 -m "Версия 0.2: модели"
```

Аналогично создавались ветки `feature/service` и `feature/console-ui`.

## Конфликт слияния

```sh
git switch -c feature/conflict-demo
# изменение строки APP_TITLE
git commit -am "feat: заголовок в ветке"
git switch main
# изменение той же строки
git commit -am "feat: заголовок в main"
git merge feature/conflict-demo
# ручное разрешение конфликта в ConsoleUI.java
git add src/main/java/by/gstu/shop/ui/ConsoleUI.java
git commit -m "merge: разрешён конфликт заголовка"
git tag -a v1.1 -m "Версия 1.1: разрешение конфликта"
```

## История и откат

```sh
git log --oneline --graph --all --decorate
git checkout v0.2
git switch main
git revert <commit>
git reset --hard <commit>
```

## Удалённый репозиторий

```sh
git remote add origin https://github.com/ilyashelmanov1-lang/shop-coursework.git
git push -u origin main
git push origin --all
git push origin --tags
```

## Проверка .gitignore

```sh
git status --ignored
```
