# Login Automation — Selenium (JUnit 5)

> **Sitio de práctica:** https://www.saucedemo.com/  
> **Escenarios:** login válido/ inválido usando Page Object Model (POM).  
> **Ejecución headless** por defecto.

## Requisitos
- Java 17+
- Maven 3.9+

## Ejecutar
```bash
mvn -q -DskipTests=false test
# Reportes surefire: target/surefire-reports
```

## Estructura
- `src/test/java/qa/login/pages/LoginPage.java`
- `src/test/java/qa/login/LoginTest.java`
