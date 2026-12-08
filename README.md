# ПЗ2 — Организация проекта с системой контроля версий и CI/CD

Консольное Java-приложение «Список задач» (Todo), выполненное по методическим указаниям
ПЗ2: Git + GitHub Flow, JUnit 5, GitHub Actions, GitHub Releases и GitHub Packages.

> Важно: в методичке ПЗ2 требуется именно **Java + Gradle + JUnit 5 + JAR/Maven-артефакт**.
> Версия на C# не сможет выполнить критерии про JAR, JUnit и GitHub Packages (Maven).

## Что реализовано

1. **Git-репозиторий** — проект инициализирован, история оформлена через feature-ветки.
2. **GitHub Flow** — стабильная ветка `main`, задачи в ветках `feat/...`, слияние через Pull Request.
3. **Консольное приложение** — `TodoApp`:
   - `add <task>` — добавить задачу;
   - `remove <index>` — удалить задачу по индексу;
   - `done <index>` — отметить задачу выполненной;
   - `search <text>` — поиск по подстроке без учёта регистра;
   - `list` — показать все задачи;
   - `clear` — очистить список;
   - `exit` — выход.
4. **Тесты JUnit 5** — `TodoListTest`, включая тесты на новые команды.
5. **CI** — `.github/workflows/ci.yml`: на push в `main` выполняет сборку и тесты.
6. **CD** — при успешных тестах создаёт GitHub Release и прикрепляет fat-JAR.
7. **GitHub Packages** — `.github/workflows/publish-package.yml` публикует JAR как Maven-артефакт.
8. **Ночная сборка** — `.github/workflows/nightly.yml`: сборка и тесты по расписанию, без релиза.

## Структура проекта

```text
pz2-todo-app/
├── .github/workflows/
│   ├── ci.yml                 # CI + GitHub Release с JAR
│   ├── publish-package.yml    # публикация в GitHub Packages (Maven)
│   └── nightly.yml            # ночная сборка и тесты
├── gradle/wrapper/
├── src/
│   ├── main/java/org/example/
│   │   ├── TodoApp.java       # консольный интерфейс
│   │   ├── TodoItem.java      # модель задачи
│   │   └── TodoList.java      # бизнес-логика
│   └── test/java/org/example/
│       └── TodoListTest.java  # тесты JUnit 5
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
└── settings.gradle
```

## Требования

- **JDK 17** (Temurin/OpenJDK). Подойдёт и JDK 21, но проект настроен на 17.
- Git 2.30+.
- Интернет для скачивания Gradle Wrapper и зависимостей.
- Аккаунт GitHub — для запуска CI/CD.

> На этом компьютере JDK 17 уже установлен:
> `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot`
>
> Если `java -version` в терминале не работает, пропиши `JAVA_HOME` (см. ниже).

## Локальный запуск (Windows)

**Сначала скопируй проект в путь без кириллицы и пробелов**, например:

```text
C:\Projects\pz2-todo-app
```

Gradle на Windows иногда не может загрузить тестовый класс из пути с кириллицей
(ошибка `ClassNotFoundException`). В CI на GitHub такой проблемы нет, потому что путь
там латинский.

Открой PowerShell в папке проекта:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

# Сборка и тесты
.\gradlew.bat clean build

# Запуск приложения
.\gradlew.bat run

# Или запуск готового JAR
java -jar build\libs\todo-app-1.0.1.jar
```

Через `cmd.exe`:

```bat
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%
gradlew.bat clean build
gradlew.bat run
```

## Пример работы приложения

```text
Simple Todo CLI.
Commands: add <task>, remove <index>, done <index>, search <text>, list, clear, exit
> add Купить молоко
Added.
> add Прочитать книгу
Added.
> done 0
Marked as done.
> list
0: [x] Купить молоко
1: [ ] Прочитать книгу
> search книг
[ ] Прочитать книгу
> clear
All tasks cleared.
> exit
Bye!
```

## Git и GitHub Flow

В локальном репозитории уже есть ветки вида `feat/...` и слияния в `main`.
Чтобы опубликовать проект:

1. Создай **пустой** репозиторий на GitHub (без README и без .gitignore).
2. Подключи remote и отправь все ветки:

```bash
git remote add origin https://github.com/<USERNAME>/<REPO>.git
git branch -M main
git push -u origin main
git push origin --all
```

3. Дальнейшая работа — по GitHub Flow:
   - от `main` создаётся ветка `feat/имя-задачи`;
   - изменения коммитятся и пушатся;
   - открывается Pull Request в `main`;
   - после merge запускается CI/CD.

## CI/CD

### CI + Release (`.github/workflows/ci.yml`)

Запускается на каждый `push` в `main`:

1. Клонирует репозиторий.
2. Ставит JDK 17.
3. Кэширует Gradle.
4. Читает версию из `gradle.properties`.
5. Выполняет `./gradlew clean build` — сборка и тесты.
6. Если тесты прошли — создаёт Release `v<версия>` и прикрепляет `todo-app-<версия>.jar`.

Если тесты упали, job завершается ошибкой и Release не создаётся.

### Публикация в GitHub Packages (`.github/workflows/publish-package.yml`)

Запускается после успешного завершения CI:

1. Клонирует репозиторий.
2. Ставит JDK 17.
3. Выполняет `./gradlew publish`.
4. Публикует Maven-артефакт `org.example:todo-app:<версия>` в GitHub Packages.

### Ночная сборка (`.github/workflows/nightly.yml`)

Запускается по расписанию (`cron: '0 2 * * *'`) и вручную через `workflow_dispatch`.
Выполняет сборку и тесты, но **не** создаёт Release.

## Как обновить версию

Перед релизом измени строку в `gradle.properties`:

```properties
version=1.0.1
```

Закоммить и запушь в `main` — CI создаст новый Release `v1.0.1` и опубликует новую
версию пакета.

## Что показать в отчёте

- Ссылку на GitHub-репозиторий.
- Скриншот вкладки **Actions** с зелёным workflow `CI / Build & Release`.
- Скриншот **Releases** с тегом `v1.0.1` и прикреплённым `.jar`.
- Скриншот вкладки **Packages** с Maven-артефактом `todo-app`.
- Скриншот **Pull Request** и графа коммитов (GitHub Flow).
- Скриншоты локального запуска: `gradlew build`, `gradlew run`, вывод команд.
- Скриншот ночного workflow `Nightly Build` (если запускал вручную).
