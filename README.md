# 🧪 Automatización de pruebas con Selenium y JUnit 5 – SauceDemo

Este proyecto implementa una suite de pruebas automatizadas sobre la web de prueba **SauceDemo**, utilizando **Java**, **Selenium WebDriver** y **JUnit 5**, siguiendo el patrón de diseño **Page Object Model (POM)**.

## 🔗 Aplicación bajo prueba

* URL: https://www.saucedemo.com/

---

## 🎯 Objetivos del proyecto

Este proyecto tiene como finalidad:

* Automatizar el proceso de login
* Automatizar la selección de productos
* Automatizar la acción de añadir productos al carrito
* Verificar el comportamiento de la aplicación mediante aserciones
* Organizar el código utilizando Page Object Model

---

## 🧱 Estructura del proyecto

El proyecto está organizado en las siguientes clases principales:

### 📄 Pages (Page Object Model)

* **LoginPage**

  * Introducir nombre de usuario
  * Introducir contraseña
  * Pulsar botón de login
  * Método de login completo

* **InventoryPage**

  * Añadir productos al carrito
  * Obtener número de productos en el carrito
  * Verificar elementos en pantalla (texto/botones)

---

### 🧪 Tests

* **LoginTest**

  * `loginCorrecto`
  * `loginIncorrecto`

* **InventoryTest**

  * `anadirUnProductoAlCarrito`
  * `anadirDosProductosAlCarrito`
  * `botonCambiaTrasAnadirProducto`

---

## 🔐 Credenciales de prueba

Para ejecutar las pruebas:

* **Usuario:** `standard_user`
* **Contraseña:** `secret_sauce`

---

## ✅ Casos de prueba implementados

### 🔹 Login

1. **loginCorrecto**

   * Inicia sesión con credenciales válidas
   * Verifica que la URL contiene `inventory`

2. **loginIncorrecto**

   * Inicia sesión con contraseña incorrecta
   * Verifica que aparece un mensaje de error

---

### 🔹 Inventario

1. **anadirUnProductoAlCarrito**

   * Login correcto
   * Añade un producto
   * Verifica que el carrito muestra `1`

2. **anadirDosProductosAlCarrito**

   * Login correcto
   * Añade dos productos
   * Verifica que el carrito muestra `2`

3. **botonCambiaTrasAnadirProducto**

   * Login correcto
   * Añade un producto
   * Verifica que el botón cambia de `Add to cart` a `Remove`

---

## ⚙️ Tecnologías utilizadas

* Java
* Selenium WebDriver
* JUnit 5
* Page Object Model (POM)

---

## 🔄 Ciclo de vida de pruebas

Se utilizan anotaciones de JUnit para gestionar el ciclo de ejecución:

* `@BeforeEach`: inicializa el navegador antes de cada test
* `@AfterEach`: cierra el navegador tras cada test

---

## ✔️ Aserciones

Se emplean:

* `assertTrue`
* `assertEquals`

Para validar resultados esperados.

---

## ▶️ Ejecución del proyecto

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/mhs0018/PruebaSauceDemo.git
   ```

2. Abrir en tu IDE (IntelliJ, Eclipse, etc.)

3. Ejecutar las clases de test:

   * `LoginTest`
   * `InventoryTest`

---

## 📌 Capturas de pantalla

<img width="1879" height="1003" alt="Captura de pantalla 2026-04-29 235721" src="https://github.com/user-attachments/assets/61986963-964a-4853-aeca-949d972d880a" />

<img width="1919" height="997" alt="imagen" src="https://github.com/user-attachments/assets/071cf3a0-72fe-4898-9feb-738af33a150b" />


---

## 📚 Reflexión final

En esta actividad se han consolidado los conocimientos sobre la automatización de pruebas con Selenium trabajados en la actividad anterior (16.1). Aunque ambas prácticas son similares, esta supone un paso más, ya que requiere un mayor dominio de la lógica de programación en Java y del uso de las herramientas de desarrollador del navegador para referenciar correctamente los elementos y asegurar que las pruebas sean válidas.

Al principio puede resultar algo complejo, pero una vez que se comprende la lógica, muchos de los procedimientos siguen patrones similares, lo que hace que el proceso se vuelva más sencillo y fácil de entender.


---

Actividad realizada por: María Hernández Sosa, 1ºDAW.
