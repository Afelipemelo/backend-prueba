# 🚀 Solución de Microservicios: Gestión de Productos e Inventario

Este proyecto implementa la prueba técnica Full Stack (Backend) con una arquitectura de microservicios, utilizando **Spring Boot 3** y siguiendo el  estándar **JSON API** para la comunicación y el manejo de recursos.

## ⚙️ Arquitectura y Tecnologías

La solución se compone de dos microservicios independientes cada servicio con una arquitectura en capas **(entity, dto, exception, repository, controller, service)**, ademas cuenta con una capa de config y model orquestados mediante Docker Compose.

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 3
* **Base de Datos:** PostgreSQL (SQL)
* **Contenedores:** Docker y Docker Compose
* **Protocolo de API:** JSON API (application/vnd.api+json)
* **Seguridad Interna:** Autenticación síncrona mediante **API Key** (`X-API-KEY`).

---

## 📋 Requisitos y Configuración

Asegúrate de tener instalados:

* **JDK 21**
* **Docker Desktop** (para Docker y Docker Compose)

### 🛠️ Instalación y Levantamiento

Navega a la carpeta raíz del proyecto y ejecuta los siguientes comandos:

1.  **Construir las imágenes:**
    ```bash
    docker-compose build
    ```

2.  **Levantar todos los contenedores:**
    ```bash
    docker-compose up
    ```

> 💡 Los servicios se iniciarán en sus respectivos puertos y la base de datos PostgreSQL se inicializará automáticamente.

### Verificación de Endpoints

* **Productos:** `http://localhost:8081`
* **Inventario:** `http://localhost:8082`

---

## 🔒 Autenticación de Microservicios (API Key)

Todas las peticiones no **GET** de los micro-servicios (`products-service, inventroy-service`) están protegidas y requieren la clave de seguridad.

### Uso de Headers

Para cualquier petición, se requieren los siguientes *headers*:

| Key | Value |
| :--- | :--- |
| **`Content-Type`** | `application/vnd.api+json` |
| **`X-API-KEY`** | `SECRET_KEY_PROD` (Valor configurado en Docker Compose) |

---

## 💻 Microservicio 1: Productos (`products-service`)

Gestiona la creación, lectura y modificación de los recursos del producto.

**URL Base:** `http://localhost:8081/api/v1/products`

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **POST** | `/` | **Crear** un nuevo producto. |
| **GET** | `/` | **Listar** todos los productos con paginación. |
| **GET** | `/{id}` | **Obtener** un producto por su ID. |
| **PUT** | `/{id}` | **Actualizar** un producto por ID. |
| **DELETE** | `/{id}` | **Eliminar** un producto por ID. |

### Ejemplo de Petición `POST` (JSON API Body)
Categoria de productos (la peticion post tiene que ser con el valor exacto de la categoria) :

| Categoria             | valor             | 
|:----------------------|:------------------|
| **Salud y belleza**   | HEALTH_BEAUTY     |
| **moda y accesorios** | FASHION_ACCESSORIES                  |
| **tecnologia**        |  ELECTRONICS_TECHNOLOGY         | 
| **casa y deocracion** | HOME_DECORATION         | 
| **juguetes**          | TOYS_BAY       |
| **deporte**           | SPORTS       |


```json
{
    "data": {
        "type": "products",
        "attributes": {
            "productName": "nombre del producto",
            "productDescription": "descripcion del producto",
            "productPrice": 12.55,
            "productCategory": "ELECTRONICS_TECHNOLOGY", 
            "images": [
                "http://cdn.example.com/images/s24-front.jpg",
                "http://cdn.example.com/images/s24-detail.jpg"
            ]
        }
    }
}
```
### Ejemplo de Petición `PUT` (JSON API Body)

Actualiza un producto por el id  :

```json
{
  "data": {
    "type": "products",
    "attributes": {
      "productName": "Camiseta Algodón PERCHADA",
      "productDescription": "Camiseta básica de algodón",
      "productPrice": 25.5,
      "productCategory": "SPORTS",
      "productImages": [
        "url3.jpg"
      ]
    }
  }
}
```

## 💻 Microservicio 2: Inventario (`inventory-service`)

Gestiona el stock de los productos y realiza la comunicación con el microservicio de productos.

**URL Base:** `http://localhost:8082/api/v1/inventory`

| Método  | Endpoint       | Descripción |
|:--------|:---------------| :--- |
| **GET** | `/{productId}` | **Consultar**  la cantidad de stock disponible. |
| **PUT** | `/{productId}/stock`        | **Actualizar** la cantidad de stock tras una compra/reposición. |

>💡 Nota de Comunicación: El endpoint GET /{productId} en el servicio de Inventario llama al servicio de Productos por debajo (usando WebClient y la API Key) para verificar la existencia del producto antes de devolver el stock.

### Ejemplo de Petición `PATCH` (JSON API Body)

Actualiza el stock de un producto por el id


```json
{
  "data": {
      "type": "inventories",
      "attributes": {
        "stockChange": -75
    }
  }
}
```
