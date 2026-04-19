@echo off
echo ========================================
echo   Payment Project - Запуск
echo ========================================
echo.

echo [1/4] Сборка payment-service...
cd payment-service
call mvnw.cmd clean package -DskipTests
if errorlevel 1 (
    echo Ошибка сборки payment-service!
    pause
    exit /b %errorlevel%
)
cd ..

echo.
echo [2/4] Сборка payment-stub-service...
cd payment-stub-service
call mvnw.cmd clean package -DskipTests
if errorlevel 1 (
    echo Ошибка сборки payment-stub-service!
    pause
    exit /b %errorlevel%
)
cd ..

echo.
echo [3/4] Остановка старых контейнеров...
docker-compose down

echo.
echo [4/4] Запуск Docker Compose...
docker-compose up --build

pause