# sonar-bank-demo

Proyecto Java/Maven de un sistema bancario básico para análisis de calidad con SonarCloud y JUnit 5.

---

## Estructura

```
sonar-bank-demo/
├── src/
│   ├── main/java/com/demo/bank/
│   │   ├── BankService.java
│   │   ├── BankAccount.java
│   │   └── User.java
│   └── test/java/com/demo/bank/
│       └── BankServiceTest.java
├── .github/workflows/sonar.yml
└── pom.xml
```

---

## Requisitos

- Java 17+.
- Maven 3.8+
- Cuenta en SonarCloud (gratuita para repositorios públicos)
- Repositorio en GitHub

---

## Configuracion de SonarCloud

### 1. Crear el proyecto en SonarCloud

1. Ingresar a [sonarcloud.io](https://sonarcloud.io) con la cuenta de GitHub
2. Crear una organizacion vinculada a la cuenta
3. Crear un nuevo proyecto y seleccionar el repositorio
4. Anotar el **Organization Key** y el **Project Key**

### 2. Agregar secretos en GitHub

Ir a `Settings -> Secrets and variables -> Actions` y agregar:

| Secret               | Valor                              |
|----------------------|------------------------------------|
| `SONAR_TOKEN`        | Token generado en SonarCloud       |
| `SONAR_PROJECT_KEY`  | Project key del proyecto           |
| `SONAR_ORGANIZATION` | Organization key                   |

### 3. Actualizar pom.xml

Reemplazar los valores en las propiedades:

```xml
<sonar.organization>TU_ORG_KEY</sonar.organization>
<sonar.projectKey>TU_PROJECT_KEY</sonar.projectKey>
```

---

## Ejecucion local

```bash
# Compilar y ejecutar tests con reporte de cobertura
mvn verify

# Enviar analisis a SonarCloud
mvn sonar:sonar -Dsonar.token=TU_SONAR_TOKEN
```

El reporte de cobertura de JaCoCo queda disponible en `target/site/jacoco/index.html`.

---

## Metricas que analiza SonarCloud

- Deuda tecnica
- Cobertura de codigo
- Complejidad ciclomatica
- Complejidad cognitiva
- Code Smells
- Duplicaciones
- Bugs y vulnerabilidades potenciales 
