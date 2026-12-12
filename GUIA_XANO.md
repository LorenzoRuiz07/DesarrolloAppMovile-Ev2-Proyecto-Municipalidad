# Guía de Xano: tablas y endpoints

La app espera exactamente estos nombres. Si cambias uno, hay que cambiarlo también en
`model/SolicitudesApi.kt`, `model/RespuestaApi.kt` o `remote/MunicipalidadApi.kt`.

## 1. Ajustes a las tablas

**Tabla `requerimiento`**
- Borra la columna `codigo` (la app arma el código, por ejemplo `SJ-2026-0149`, con el año y el `id`).
- Cambia `fecha_millis` al tipo **timestamp** (guarda milisegundos y evita el límite de los enteros).

**Tabla `usuario`:** queda igual (`password` de tipo password: Xano guarda la clave con hash).

## 2. API group
Crea un API group llamado `municipalidad`. Al terminar, copia su **Base URL** y pégala en
`remote/RetrofitClient.kt`, reemplazando `REEMPLAZAR` (debe terminar con `/`).
Los endpoints quedan **públicos** (sin autenticación).

## 3. Endpoints

Para cada uno: *Add API Endpoint* → método, ruta e inputs; luego arma el *function stack*.
Todos devuelven JSON con los nombres de columna.

### POST `auth/registro`
- Inputs (text): `rut`, `nombre`, `correo`, `telefono`, `direccion`, `password`.
- Stack:
  1. *Query All Records* de `usuario` donde `rut = rut` **o** `correo = correo` → `existente`.
  2. *Precondition*: `existente` está vacío. Error: «Ya existe un usuario con ese RUT o correo.»
  3. *Add Record* en `usuario` con los 6 inputs y `tipo_perfil = "Residente"`.
- Response: el usuario creado, **sin** `password` (filtro `unset:"password"`; si no existe, déjalo, la app lo ignora).

### POST `auth/login`
- Inputs: `identificador` (text), `password` (text).
- Stack:
  1. *Query All Records* de `usuario` donde `correo = identificador` **o** `rut = identificador`, devolviendo un solo registro → `usuario`.
  2. *Precondition*: `usuario` existe. Error de acceso denegado: «Credenciales incorrectas.»
  3. *Precondition*: la contraseña coincide con la guardada. Lo más seguro es copiar este bloque del endpoint
     de login que genera Xano con su plantilla de autenticación sobre la tabla `usuario`. Mismo mensaje de error.
- Response: el usuario, sin `password`.

### GET `usuario/{rut}`
- Input: `rut` (text, parámetro de ruta).
- Stack: *Get Record* de `usuario` por `rut`; *Precondition* que exista («Usuario no encontrado.»).
- Response: el usuario sin `password`.

### PUT `usuario/{rut}`
- Inputs: `rut` (ruta), `nombre`, `correo`, `telefono`, `direccion`.
- Stack: buscar por `rut`, *Edit Record* con los 4 campos editables (no cambia `rut`, `password` ni `tipo_perfil`).
- Response: el usuario actualizado sin `password`.

### GET `requerimiento`
- Input opcional: `rut_usuario` (text, marcar como opcional).
- Stack: *Query All Records* de `requerimiento`, con filtro `rut_usuario = rut_usuario` solo si viene, ordenado por `id` descendente.
  Debe devolver una **lista** (sin paginación).
- Response: la lista.

### GET `requerimiento/{id}`
- Input: `id` (integer, ruta). Stack: *Get Record* por `id`; *Precondition* que exista.

### POST `requerimiento`
- Inputs: `categoria`, `tipo`, `lugar`, `descripcion`, `prioridad`, `rut_usuario`, `evidencia_nombre`,
  `evidencia_detalle`, `titulo`, `sector` (text); `fecha_millis` (timestamp); `latitud`, `longitud` (decimal, opcionales).
- Stack: *Add Record* en `requerimiento` con todos los inputs, `estado = "Recibido"` y `observacion_visible = false`.
- Response: el registro creado.

### PUT `requerimiento/{id}`
- Inputs: `id` (ruta), `estado`, `unidad`, `derivado_a`, `observacion` (text), `observacion_visible` (boolean).
- Stack: *Edit Record* por `id`. Response: el registro actualizado.

### DELETE `requerimiento/{id}`
- Input: `id` (ruta). Stack: *Delete Record* por `id`.

## 4. Usuarios de prueba
El registro siempre crea residentes. Crea los usuarios con la app (o con *Run & Debug* en `auth/registro`)
y luego, en la tabla `usuario`, cambia `tipo_perfil` a `Operador`, `Supervisor` o `Administrador`.
Usa la clave `123456`.

| RUT | Correo | Perfil |
|---|---|---|
| 12.345.678-5 | maria.perez@correo.cl | Residente |
| 11.111.111-1 | operador@sanjoaquin.cl | Operador |
| 22.222.222-2 | supervisor@sanjoaquin.cl | Supervisor |
| 33.333.333-3 | admin@sanjoaquin.cl | Administrador |

## 5. Probar antes de usar la app
En *Run & Debug* de cada endpoint comprueba la respuesta. Para `requerimiento`, la fecha debe volver como
número (milisegundos) y la lista debe ser un arreglo `[...]`, no un objeto con `items`.
