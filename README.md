# PruebaTecnica

📋 Escenario a Automatizar:
URL: [https://www.saucedemo.com/](https://www.saucedemo.com/)

Flujo E2E:

Iniciar sesión con el usuario standard_user y contraseña secret_sauce.

Agregar dos productos cualesquiera al carrito de compras (ej. Sauce Labs Backpack y Sauce Labs Bike Light).

Ir al carrito de compras y proceder al Checkout.

Diligenciar la información de envío (Nombre, Apellido, Código Postal).

Finalizar la compra y validar el mensaje de confirmación: "Thank you for your order!".

🛠️ Requisitos Técnicos del Repositorio:
Arquitectura: Estructura limpia basada en Screenplay Pattern (tasks, user_interface / targets, questions, stepdefinitions).

Gestionador de dependencias: Gradle (build.gradle) o Maven (pom.xml).

Reporte: Archivo serenity.conf configurado para ejecutar en Chrome (modo incógnito / maximizado).

README.md: Un archivo README.md profesional en la raíz del repositorio que incluya:

Descripción del proyecto.

Prerrequisitos (Java versión, Gradle/Maven).

Comando exacto para ejecutar las pruebas desde la consola (ej. gradle test o mvn clean verify).
