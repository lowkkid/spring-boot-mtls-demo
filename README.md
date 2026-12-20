# mTLS между двумя сервисами на Spring Boot

Пример к статье.

## Подготовка

Понадобятся PEM-файлы, экспортированные из XCA по инструкции в статье. Проект использует Spring Boot 4.0.1, Java 21

| Файлы | Куда положить |
| --- | --- |
| `service-a-cert.crt`, `service-a-key.pem` | `service-a/src/main/resources/keystore/` |
| `service-b-cert.crt`, `service-b-key.pem` | `service-b/src/main/resources/keystore/` |
| `root-ca.crt` | `src/main/resources/truststore/` внутри **каждого** сервиса |

Оба сертификата должны быть выпущены этим CA. Для A укажите `clientAuth`. Для B укажите `serverAuth` и `DNS:service-b.example.test` в SAN. Каталоги с PEM-файлами исключены из Git. Собранные JAR включают локальные тестовые ключи.

При запуске обоих сервисов на одной машине добавьте строку в системный файл `hosts`.

```text
127.0.0.1 service-b.example.test
```

## Запуск

Из корня проекта соберите оба сервиса.

```bash
mvn clean package
```

Запустите B и A в отдельных терминалах.

```bash
java -jar service-b/target/service-b-0.0.1-SNAPSHOT.jar
```

```bash
java -jar service-a/target/service-a-0.0.1-SNAPSHOT.jar
```

## Проверка

```bash
curl --fail http://localhost:8080/hello
```

Ожидаемый ответ — `Hello from service B!`.