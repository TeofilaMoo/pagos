# 🏦 Proyecto Pagos - Spring Boot + MySQL + RabbitMQ

## 📌 Descripción
Este proyecto implementa un sistema de administración de pagos con las siguientes funcionalidades:
- Dar de alta un pago con atributos: concepto, cantidad, quién realiza el pago, a quién se le paga, monto y estatus.
- Consultar el estatus de un pago.
- Cambiar el estatus de un pago.
- Notificar el cambio de estatus a **RabbitMQ**.

---

## 🚀 Tecnologías utilizadas
- Java 21+
- Spring Boot
- MySQL
- RabbitMQ
- JUnit 5
- Docker & Docker Compose
- Swagger / OpenAPI

---
El ERD y flujo de trabajo se puede ver en 
src/main/resources/Documentacion

## ⚙️ Instalación y ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/TeofilaMoo/pagos.git
cd pagos


