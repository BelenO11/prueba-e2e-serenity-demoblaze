# 🛒 Prueba E2E Automatizada - DemoBlaze | Serenity BDD

Automatización del flujo de compra en [DemoBlaze](https://www.demoblaze.com/) usando **Serenity BDD + Cucumber + JUnit**.

---

## 🧪 ¿Qué automatiza?

Flujo completo de compra E2E:
1. Agregar el producto **Samsung galaxy s6** al carrito
2. Agregar el producto **Nokia lumia 1520** al carrito
3. Navegar al carrito y verificar que contiene 2 productos
4. Completar el formulario de compra (nombre, país, ciudad, tarjeta, mes, año)
5. Confirmar la compra y validar el mensaje de éxito

---

## 🏗️ Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Java | 11+ |
| Maven | 3.8+ |
| Serenity BDD | 3.9.8 |
| Cucumber | 7.14.0 |
| JUnit | 5.10.0 |
| WebDriverManager | 5.6.3 |
| Chrome | Última versión |

---

## 📁 Estructura del proyecto

```
ejercicio1-serenity/
├── pom.xml
└── src/
    └── test/
        ├── java/co/prueba/
        │   ├── pages/
        │   │   ├── HomePage.java
        │   │   ├── ProductPage.java
        │   │   ├── CartPage.java
        │   │   └── CheckoutPage.java
        │   ├── steps/
        │   │   └── CompraSteps.java
        │   └── runners/
        │       └── TestRunner.java
        └── resources/
            ├── features/
            │   └── compra.feature
            └── serenity.properties
```

---

## ⚙️ Pre-requisitos

- [Java JDK 11+](https://adoptium.net/) instalado → verificar: `java -version`
- [Maven 3.8+](https://maven.apache.org/download.cgi) instalado → verificar: `mvn -version`
- [Google Chrome](https://www.google.com/chrome/) instalado (versión reciente)
- Conexión a Internet activa

> ✅ El ChromeDriver se descarga automáticamente con WebDriverManager. No necesitas instalarlo manualmente.

---

## 🚀 Instrucciones de ejecución

### 1. Clonar el repositorio
```bash
git clone <url-de-este-repositorio>
cd ejercicio1-serenity
```

### 2. Instalar dependencias
```bash
mvn clean install -DskipTests
```

### 3. Ejecutar las pruebas
```bash
mvn clean verify
```

### 4. Ver el reporte Serenity
Abrir en el navegador:
```
target/site/serenity/index.html
```

---

## 🖥️ Modo headless (sin abrir el navegador)

Editar `src/test/resources/serenity.properties`:
```properties
headless.mode=true
```
O ejecutar directamente:
```bash
mvn clean verify -Dheadless.mode=true
```

---

## 📊 Reporte

Serenity genera automáticamente un reporte HTML con:
- ✅ Estado de cada escenario
- 📸 Screenshots en cada paso
- 📋 Detalles de los steps ejecutados

Ubicación del reporte: `target/site/serenity/index.html`

---

## 🔍 Hallazgos y conclusiones

Ver el archivo [`conclusiones.txt`](./conclusiones.txt) para los hallazgos técnicos y decisiones de diseño.
