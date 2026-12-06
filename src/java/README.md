# Java и PostgreSQL

## 1. Требования

Для сборки и запуска проекта необходимы:

- JDK 21;
- PostgreSQL 16;
- Apache Maven 3.10.1.

### Используемые зависимости

Зависимости подключаются через Maven и указаны в `pom.xml`.

| Зависимость | Версия | Назначение |
|---|---|---|
| Jackson Databind | 2.20.1 | Работа с JSON |
| PostgreSQL JDBC Driver | 42.7.8 | Подключение Java к PostgreSQL |
| Maven Compiler Plugin | 3.14.1 | Компиляция исходного кода |

## 2. Создание базы данных

Создать базу данных `docuflow_practice` в PostgreSQL:

```sql
CREATE DATABASE docuflow_practice;
```

После создания базы необходимо выполнить SQL-скрипты из каталога `db` в следующем порядке:

1. `db/schema.sql` — создание таблиц, связей, ограничений и индексов.
2. `db/seed.sql` — загрузка демонстрационных данных.

Скрипты можно выполнить через DBeaver, подключившись к базе `docuflow_practice`.

## 3. Настройка подключения к базе данных

Приложение использует JDBC для подключения к PostgreSQL.

Параметры подключения задаются через переменные окружения:

| Переменная | Значение по умолчанию |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/docuflow_practice` |
| `DB_USER` | `postgres` |
| `DB_PASSWORD` | Пароль пользователя PostgreSQL |

Для Windows PowerShell параметры можно задать следующим образом:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/docuflow_practice"
$env:DB_USER="postgres"
$env:DB_PASSWORD="ваш_пароль"
```

Пароль не хранится в исходном коде и не публикуется в репозитории. При необходимости параметры подключения можно изменить через переменные окружения.

## 4. Сборка проекта

Открыть терминал в директории `src/java` и выполнить:

```bash
mvn clean compile
```

При успешной компиляции Maven завершает сборку с результатом `BUILD SUCCESS`.

## 5. Запуск программы

Перед запуском необходимо убедиться, что PostgreSQL запущен, база данных создана, демонстрационные данные загружены и переменные подключения настроены.

Команда запуска:

```powershell
mvn exec:java "-Dexec.mainClass=docuflow.Main"
```

Программа получает сведения об обязательных и загруженных документах из PostgreSQL, определяет отсутствующие документы, сохраняет статус комплектности операции и выбирает бухгалтера с наименьшей нагрузкой.

Для проверки на демонстрационных данных используется операция с идентификатором `2`.

### Пример ожидаемого результата

```text
Operation ID: 2
Required documents: [INVOICE, ACT, PAYMENT_CONFIRMATION]
Uploaded documents: [INVOICE]
Missing documents: [ACT, PAYMENT_CONFIRMATION]
Completeness status saved: INCOMPLETE
Accountant with the smallest workload: Иван Петров
BUILD SUCCESS
```

## 6. Повторное выполнение тестов

Протокол тестирования находится в файле `tests/test_cases.md`.

Проверка выполняется вручную с использованием Java, JShell и SQL-запросов в DBeaver.

### Проверка алгоритма определения отсутствующих документов

Из директории `src/java` выполнить:

```powershell
@'
import docuflow.document.*;
import java.util.*;

var strategy = new SetBasedDocumentCompleteness();

var required = List.of("INVOICE", "ACT");
var uploaded = List.of("INVOICE", "ACT");
System.out.println("T-01: " + strategy.findMissingDocuments(required, uploaded));

uploaded = List.of("INVOICE");
System.out.println("T-02: " + strategy.findMissingDocuments(required, uploaded));

required = List.of();
uploaded = List.of();
System.out.println("T-03: " + strategy.findMissingDocuments(required, uploaded));

/exit
'@ | jshell --class-path target\classes
```

Ожидаемый результат:

```text
T-01: []
T-02: [ACT]
T-03: []
```

### Проверка обработки несуществующей операции

```powershell
mvn exec:java "-Dexec.mainClass=docuflow.Main" "-Dexec.args=999999"
```

Программа должна сообщить об отсутствии операции с указанным идентификатором. Изменения в базе данных при этом не выполняются.

### Интеграционная проверка

Запустить приложение:

```powershell
mvn exec:java "-Dexec.mainClass=docuflow.Main"
```

После завершения проверить результаты в PostgreSQL:

```sql
SELECT id, completeness_status
FROM operations
WHERE id = 2;

SELECT *
FROM audit_log
WHERE entity_type = 'OPERATION'
  AND entity_id = 2
ORDER BY created_at DESC;
```

В таблице `operations` должен сохраниться статус `INCOMPLETE`, а в `audit_log` должна появиться запись о выполнении операции.

Для проверки повторного запуска необходимо снова выполнить команду запуска и убедиться, что статус операции № 2 сохранился.

Результаты проверок и ожидаемые значения приведены в `tests/test_cases.md`.

## 7. Структура проекта

```text
src/java/
├── pom.xml
├── README.md
├── src/
│   └── main/
│       └── java/
│           └── docuflow/
│               ├── config/
│               ├── document/
│               ├── model/
│               ├── repository/
│               └── rules/
└── tests/
    └── test_cases.md
```
