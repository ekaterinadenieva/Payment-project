# Payment Project

## Требования
- Docker Desktop
- Свободные порты: 5432, 8080, 8081, 5173, 9090, 3000

## Запуск
1. Склонировать репозиторий
2. Дальше можно выбрать один из двух способов:

### Способ 1: Автоматический (Windows)
- Запустите файл `run.bat` (двойным кликом) - всё соберется и запустится автоматически

### Способ 2: Ручной (любая ОС)
Выполните в корне проекта:

cd payment-service
.\mvnw.cmd clean package -DskipTests  

cd ../payment-stub-service
.\mvnw.cmd clean package -DskipTests  

cd ..
docker-compose up --build  


## Доступные сервисы
Frontend	http://localhost:5173	Веб-интерфейс  

Payment API	http://localhost:8081	Основной сервис платежей  

Stub API	http://localhost:8080	Сервис-заглушка  

Swagger UI	http://localhost:8081/swagger-ui.html	Документация API  

Prometheus	http://localhost:9090	Сбор метрик  

Grafana	http://localhost:3000	Визуализация метрик (admin/admin)  


## API Endpoints
Метод	Эндпоинт	Описание  

POST	/payments/fetch	Запросить платеж из заглушки и сохранить в БД  

GET	/payments/latest	Получить последние 10 платежей  

## Примеры запросов
# Сохранить платеж
curl -X POST http://localhost:8081/payments/fetch
# Получить последние платежи
curl http://localhost:8081/payments/latest
# Проверить stub сервис
curl http://localhost:8080/stub/payment

## Нагрузочное тестирование (k6)
Запуск теста (через Docker, не требует установки)  

docker run --rm -i -v ${PWD}:/app -w /app grafana/k6 run load-test.js  


Успешный тест выглядит так:  

running (0m31.5s), 000/134 VUs, 11968 complete  

read  ✓ [ 100% ] 200.00 iters/s  

write ✓ [ 100% ] 200.00 iters/s  


Всего запросов: 11968  

Среднее время ответа: 114ms  

95-й перцентиль: 210ms  

Ошибки: 0%  

Метрики Prometheus  

Метрики доступны по адресу: http://localhost:8081/actuator/prometheus

## Полезные запросы для Grafana
Запрос	Что показывает  

- http_server_requests_seconds_count	Количество запросов по эндпоинтам
- rate(http_server_requests_seconds_count[1m])	RPS (запросов в секунду) 
- histogram_quantile(0.95, rate(http_server_requests_seconds_bucket[1m]))	95-й перцентиль времени ответа
- logback_events_total{level="error"}	Количество ошибок
- jvm_memory_used_bytes	Использование памяти
- r2dbc_pool_acquired_connections	Активные соединения с БД
- process_cpu_usage	Использование CPU

## Настройка Grafana
Войдите в Grafana: http://localhost:3000 (admin/admin)  

Connections → Data sources → Add data source → Prometheus  

URL: http://prometheus:9090  

Save & test



