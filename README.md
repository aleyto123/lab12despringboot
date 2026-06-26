# Laboratorio 12 - Comunicacion entre microservicios

Proyecto base para el laboratorio de Desarrollo de Aplicaciones Web Avanzado.
Incluye Eureka Server y cuatro microservicios registrados en Eureka.

## Modulos

- `eureka-server`: servidor Eureka en el puerto `8761`.
- `categoria-service`: CRUD de categorias en el puerto `8082`.
- `producto-service`: CRUD de productos en el puerto `8083`, consulta categorias con OpenFeign.
- `cliente-service`: CRUD de clientes en el puerto `8084`.
- `pedido-service`: registra pedidos en el puerto `8085`, consulta clientes y productos con OpenFeign.

## Bases de datos MySQL

Cada servicio usa su propia base:

- `bd_categoria_dev`
- `bd_producto_dev`
- `bd_cliente_dev`
- `bd_pedido_dev`

El usuario configurado es `root` sin password, como en la guia. Si tu MySQL tiene clave, cambia `password:` en el `application.yml` de cada servicio.

## Orden de ejecucion

1. Ejecutar `eureka-server`.
2. Ejecutar `categoria-service`.
3. Ejecutar `producto-service`.
4. Ejecutar `cliente-service`.
5. Ejecutar `pedido-service`.
6. Revisar Eureka en `http://localhost:8761`.

## Pruebas rapidas

### Categoria

POST `http://localhost:8082/api/categorias`

```json
{
  "nombre": "Tecnologia",
  "estado": "ACTIVO"
}
```

### Producto

POST `http://localhost:8083/api/productos`

```json
{
  "nombre": "Laptop",
  "precio": 2500,
  "stock": 10,
  "categoriaId": 1
}
```

### Cliente

POST `http://localhost:8084/api/clientes`

```json
{
  "nombre": "Carlos",
  "apellidos": "Ramirez",
  "direccion": "Lima",
  "estado": "ACTIVO",
  "nroDni": "12345678"
}
```

### Pedido

POST `http://localhost:8085/api/pedidos`

```json
{
  "clienteId": 1,
  "productoId": 1,
  "cantidad": 2
}
```

GET `http://localhost:8085/api/pedidos/1`

La respuesta incluye datos del pedido, cliente y producto usando OpenFeign.

## Conclusiones sugeridas

1. Eureka permite que los microservicios se registren y descubran entre si usando nombres logicos.
2. OpenFeign simplifica la comunicacion REST porque permite declarar clientes como interfaces.
3. Cada microservicio debe mantener su propia base de datos para evitar acoplamiento directo.
4. Los pedidos guardan solo identificadores de cliente y producto, y completan la informacion al consultar.
5. Las validaciones ayudan a proteger la integridad de los datos antes de guardar registros.
