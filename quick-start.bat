@echo off
REM ============================================
REM 通用 Spring Boot 脚手架快速启动脚本 (Windows)
REM ============================================

echo ============================================
echo 通用 Spring Boot 脚手架 - 快速启动
echo ============================================
echo.

REM 检查 Maven
where mvn >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [错误] 未找到 Maven，请先安装 Maven 并配置环境变量
    pause
    exit /b 1
)

REM 检查 Java
where java >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [错误] 未找到 Java，请先安装 JDK 8+ 并配置环境变量
    pause
    exit /b 1
)

echo [1/3] 编译安装脚手架...
call mvn clean install -DskipTests
if %ERRORLEVEL% neq 0 (
    echo [错误] 编译失败
    pause
    exit /b 1
)

echo.
echo [2/3] 启动示例项目...
cd common-scaffold-samples
start "Scaffold Samples" cmd /k "mvn spring-boot:run"

echo.
echo [3/3] 等待启动完成...
echo.
echo ============================================
echo 启动完成后请访问：
echo   API 文档: http://localhost:8080/swagger-ui.html
echo   用户列表: http://localhost:8080/samples/user/listUsers
echo   H2 控制台: http://localhost:8080/h2-console
echo.
echo H2 控制台配置：
echo   JDBC URL: jdbc:h2:mem:scaffolddb
echo   用户名: sa
echo   密码: (留空)
echo ============================================
echo.
pause
