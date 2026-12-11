# Seguridad comunal – Municipalidad de San Joaquín

App Android (Kotlin, Jetpack Compose, MVVM) para reportar y dar seguimiento a requerimientos de seguridad comunal.
Todos los datos (usuarios, requerimientos y puntos de seguridad) se guardan en **Xano**, por lo que son los mismos
en cualquier computador o teléfono y no se pierden al cerrar la app.

## Integrantes
- Antonia Inostroza
- Millaray Peñaloza
- Lorenzo Ruiz
- Equipo AMSJ DSY1105

## Funcionalidades
- Inicio de sesión y registro de usuarios
- Crear, ver, seguir, editar y eliminar requerimientos (CRUD completo)
- Semáforo de prioridad (rojo, ámbar y verde): los casos más urgentes aparecen primero y se ven a simple vista
- Resumen de casos abiertos por prioridad en la pantalla de inicio
- Gestión de requerimientos por operador, supervisor y administrador
- Perfil de usuario con foto
- Puntos de seguridad (Carabineros, Bomberos, Salud) con ruta hacia el punto elegido
- Recursos nativos: cámara, galería y ubicación (GPS)

## Estructura del proyecto
```
app/src/main/java/com/duoc/aplicacionmunicipalidad/
├── model/       Clases de datos: Requerimiento, PerfilUsuario, solicitudes y respuestas de la API
├── remote/      Interfaces y clientes Retrofit (Xano)
├── repository/  Acceso a datos: conversan con remote y entregan el modelo a los ViewModel
├── viewmodel/   Estado de cada pantalla (StateFlow)
├── view/        Pantallas en Jetpack Compose
├── ui/theme/    Colores, tipografía y semáforo de prioridad
└── util/        Funciones de apoyo (ubicación)
```

## Endpoints (Xano)
**API group `municipalidad`** (usuarios y requerimientos):

| Método | Ruta | Uso |
|---|---|---|
| POST | `auth/login` | iniciar sesión con correo o RUT |
| POST | `auth/registro` | registrar un usuario |
| GET | `usuario/{rut}` | obtener el perfil |
| PUT | `usuario/{rut}` | actualizar el perfil |
| GET | `requerimiento` | listar (opcional `rut_usuario`) |
| GET | `requerimiento/{id}` | ver el detalle |
| POST | `requerimiento` | crear un requerimiento |
| PUT | `requerimiento/{id}` | gestionar (estado, unidad, observación) |
| DELETE | `requerimiento/{id}` | eliminar (administrador) |

**API group de puntos de seguridad:**
- GET `https://x8ki-letl-twmt.n7.xano.io/api:mvyYdc1k/puntos_seguridad`

La configuración de Xano (tablas y endpoints) está en [`GUIA_XANO.md`](GUIA_XANO.md).

## Cómo ejecutar
1. Abrir el proyecto en Android Studio y ejecutarlo en un emulador o teléfono con internet.
2. Usuarios de prueba (clave `123456`): `12.345.678-5` (residente), operador, supervisor y administrador.
3. APK firmado: `.\gradlew.bat assembleRelease` con `keystore/municipalidad.jks` (alias `municipalidad`).
4. Pruebas unitarias: `.\gradlew.bat testDebugUnitTest`.
