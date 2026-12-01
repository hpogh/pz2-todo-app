# ПЗ2 — Организация проекта с системой контроля версий и CI/CD

Простой консольный Java-проект «Список задач» (Todo), оформленный строго по пунктам задания.

## Соответствие пунктам задания

1. **Инициализирован Git-репозиторий** — проект готов к публикации на GitHub.
2. **Настроено ветвление по GitHub Flow** — основная ветка `main`, изменения вносятся через feature-ветки и Pull Request.
3. **Реализовано консольное Java-приложение** — `TodoApp` (`add`, `remove`, `list`, `exit`).
4. **Реализованы тесты JUnit 5** — `TodoListTest`.
5. **Настроен CI** — workflow `.github/workflows/ci.yml` запускает сборку и тесты при каждом `push` в `main`.
6. **Настроен CD** — при успешных тестах workflow создаёт GitHub Release и прикрепляет JAR-артефакт.

Дополнительно: `.github/workflows/publish-package.yml` публикует JAR в GitHub Packages как Maven-артефакт после успешного CI.

## Структура проекта

```text
pz2-todo-app/
├── .github/workflows/
│   ├── ci.yml
│   └── publish-package.yml
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── src/
│   ├── main/java/org/example/
│   │   ├── TodoApp.java
│   │   └── TodoList.java
│   └── test/java/org/example/
│       └── TodoListTest.java
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
└── settings.gradle
```

## Локальный запуск

Требования: JDK 17+.

```bash
# Запуск тестов
./gradlew test

# Сборка (включая fat JAR)
./gradlew clean build

# Запуск приложения
./gradlew run
# или
java -jar build/libs/todo-app-1.0.0.jar
```

Для Windows используйте `gradlew.bat` вместо `./gradlew`.

## GitHub Flow (пункт 2)

1. `main` — стабильная ветка.
2. Для каждой задачи создаётся ветка от `main`, например: `feat/todo-app`.
3. Изменения коммитятся и отправляются в GitHub.
4. Открывается Pull Request в `main`.
5. После проверки и merge в `main` автоматически запускается CI/CD.

## Публикация на GitHub (пункты 1, 5, 6)

1. Создайте пустой репозиторий на GitHub.
2. Подключите remote и отправьте `main`:

```bash
git remote add origin https://github.com/<USERNAME>/<REPO>.git
git branch -M main
git push -u origin main
```

3. После push в `main` откроется вкладка **Actions** — workflow выполнит сборку и тесты.
4. При успехе во вкладке **Releases** появится релиз с JAR.
5. Во вкладке **Packages** появится Maven-артефакт (после workflow Publish to GitHub Packages).

## Что приложить в отчёт

- Ссылку на GitHub-репозиторий.
- Ссылки/скриншоты GitHub Actions.
- Ссылки/скриншоты GitHub Releases.
- Скриншот вкладки Packages.
