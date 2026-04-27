model - re´psotory - service---contr


🧪 EXAMEN PRÁCTICO – SISTEMA DE PEDIDOS (RESTAURANTE)

📦 ENTIDADES
1. Cliente
   id
   nombre
   activo (boolean)


2. Pedido
   id
   descripcion
   total
   estado (CREADO, PREPARANDO, ENTREGADO, CANCELADO)
   cliente (ManyToOne)



⚙️ SERVICIOS (TOTAL: 90 pts)
1. Servicio principal
   crearPedido(Long clienteId, String descripcion, double total) → ⭐ 30 pts
   Debe hacer:

✔️ Validar que el cliente esté activo
✔️ Validar que la descripción no esté vacía
✔️ Validar que el total sea mayor a 0
✔️ Crear pedido en estado CREADO


2. Servicio principal (flujo de negocio)
   avanzarEstadoPedido(Long pedidoId) → ⭐ 30 pts
   Debe:
   👉 Cambiar estado de forma secuencial:

CREADO → PREPARANDO
PREPARANDO → ENTREGADO
ENTREGADO → ❌ no cambia
CANCELADO → ❌ no cambia

👉 Validaciones:

No permitir avanzar si está CANCELADO
No permitir avanzar si ya está ENTREGADO

👉 Guardar cambios


3. Servicio secundario
   cancelarPedido(Long pedidoId) → ⭐ 15 pts
   ✔️ Solo se puede cancelar si está en CREADO
   ✔️ Cambiar estado a CANCELADO
   ✔️ Si no cumple, lanzar error


4. Servicio secundario
   desactivarCliente(Long clienteId clientDTO) → ⭐ 10 pts
   ✔️ Cambiar activo a false


5. Servicio simple
   obtenerPedidosCliente(Long clienteId) → ⭐ 5 pts
   ✔️ Listar pedidos del cliente



📌 REGLAS GENERALES
Penalización:

❌ -3 pts por validación faltante
❌ -5 pts por lógica incorrecta
❌ 0 pts si el servicio no funciona


⚠️ ADVERTENCIA IMPORTANTE
🚨 Errores de compilación (el proyecto no levanta, fallos graves de código, beans mal definidos, etc.) penalizan de -10 a -15 puntos automáticamente, dependiendo de la gravedad.


✔️ Requisitos técnicos
✔️ Uso de capas (Controller, Service, Repository)
✔️ Uso de DTO para entrada
✔️ Relación ManyToOne correcta
✔️ Proyecto funcional (debe ejecutar)
✔️ Endpoints probados



spring.datasource.url=jdbc:mysql://localhost:3306/demo?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=1234
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect   
spring.jpa.hibernate.ddl-auto=update