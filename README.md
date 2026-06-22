# EcoParqueo - Aplicación Android Modularizada

Una aplicación Android moderna construida con Jetpack Compose para la gestión de parqueos ecológicos. Implementada con arquitectura CLEAN + MVVM y completamente modularizada.

## 🎯 Características

### 3 Roles de Usuario
- **👨‍🎓 Estudiante**: Consultar disponibilidad de parqueos en tiempo real
- **👮 Seguridad**: Registrar entrada y salida de vehículos
- **🔐 Administrador**: Gestionar parqueos (crear, actualizar, eliminar)

## 🏗️ Estructura de Proyectos (Modularizada)

```
app/
├── src/main/
│   ├── java/uam/edu/ni/ecoparqueo/
│   │   ├── data/                          # Capa de datos
│   │   │   ├── model/                     # DTOs y modelos de datos
│   │   │   │   ├── AuthModels.kt
│   │   │   │   ├── AuthResponse.kt
│   │   │   │   ├── ParqueoModels.kt
│   │   │   │   └── RegistroModels.kt
│   │   │   ├── remote/                    # APIs REST
│   │   │   │   ├── EcoParqueoApi.kt
│   │   │   │   └── RetrofitClient.kt
│   │   │   ├── local/                     # DataStore para sesiones
│   │   │   │   └── SessionManager.kt
│   │   │   └── repository/                # Repositorios (capa intermedia)
│   │   │       ├── AuthRepository.kt
│   │   │       ├── ParqueoRepository.kt
│   │   │       └── FlujoRepository.kt
│   │   ├── ui/                            # Capa de presentación
│   │   │   ├── theme/                     # Tema Material 3 personalizado
│   │   │   │   ├── Color.kt              # Paleta EcoParqueo (verde Emerald)
│   │   │   │   ├── Type.kt               # Tipografía Inter
│   │   │   │   └── Theme.kt
│   │   │   ├── components/                # Componentes reutilizables
│   │   │   │   └── Components.kt
│   │   │   │       ├── EcoTextField
│   │   │   │       ├── EcoButton
│   │   │   │       └── EcoCard
│   │   │   ├── navigation/                # Navegación
│   │   │   │   ├── NavigationRoutes.kt
│   │   │   │   └── EcoParqueoNavHost.kt
│   │   │   ├── screens/                   # Pantallas
│   │   │   │   ├── RoleSelectionScreen.kt
│   │   │   │   ├── auth/
│   │   │   │   │   ├── LoginEstudianteScreen.kt
│   │   │   │   │   ├── SignupEstudianteScreen.kt
│   │   │   │   │   ├── SeguridadAuthScreens.kt
│   │   │   │   │   └── AdminAuthScreens.kt
│   │   │   │   └── dashboard/
│   │   │   │       ├── EstudianteDashboardScreen.kt
│   │   │   │       ├── SeguridadDashboardScreen.kt
│   │   │   │       └── AdminDashboardScreen.kt
│   │   │   └── viewmodel/                 # ViewModels
│   │   │       ├── AuthViewModel.kt
│   │   │       ├── ParqueoViewModel.kt
│   │   │       └── FlujoViewModel.kt
│   │   ├── di/                            # Inyección de dependencias (Hilt)
│   │   │   ├── AppModule.kt
│   │   │   └── RepositoryModule.kt
│   │   ├── MainActivity.kt
│   │   └── EcoParqueoApplication.kt
│   └── res/
│       ├── values/
│       │   ├── colors.xml
│       │   ├── strings.xml
│       │   └── themes.xml
│       └── drawable/
├── build.gradle.kts
└── AndroidManifest.xml
```

## 🎨 Diseño

### Paleta de Colores (Material 3)
- **Primary**: #004532 (Emerald Green)
- **Secondary**: #416656 (Green Gray)
- **Tertiary**: #004533 (Forest Green)
- **Surface**: #F8F9FA (Light Gray)
- **Error**: #BA1A1A (Red)

### Tipografía
- **Fuente**: Inter
- **Headlines**: Bold/SemiBold
- **Body**: Regular
- **Labels**: Medium con tracking

## 📚 Stack Tecnológico

### Arquitectura
- **MVVM** + **Repository Pattern**
- **Clean Architecture** (Separation of Concerns)
- **Jetpack Compose** para UI declarativa

### Librerías Principales
- **Retrofit 2.10.0** - API REST
- **OkHttp 4.11.0** - HTTP Client
- **Hilt 2.51.1** - Inyección de dependencias
- **DataStore 1.0.0** - Almacenamiento local (sesiones)
- **Coroutines 1.8.1** - Programación asíncrona
- **Navigation Compose 2.8.1** - Navegación
- **Serialization 1.7.0** - JSON parsing
- **Coil 2.6.0** - Carga de imágenes
- **Material 3** - Componentes UI

## 🚀 Configuración

### Requisitos
- Android Studio Arctic Fox o superior
- JDK 11+
- Android SDK 24+

### Instalación

1. **Clonar/Descargar el proyecto**
```bash
cd C:\Users\Kenne\AndroidStudioProjects\EcoParqueo
```

2. **Sincronizar dependencias**
   - Abrir en Android Studio
   - File → Sync Now

3. **Configurar la URL de la API**
   - Editar `app/src/main/java/uam/edu/ni/ecoparqueo/data/remote/RetrofitClient.kt`
   - Cambiar `BASE_URL` según tu entorno:
   ```kotlin
   private const val BASE_URL = "http://192.168.1.100:8080/"  // Cambiar IP/puerto
   ```

4. **Compilar**
```bash
./gradlew assembleDebug
```

## 📱 Flujo de la Aplicación

```
┌─────────────────────────────────────┐
│   Pantalla 1: Selección de Rol      │
└────────┬────────────────────────────┘
         │
    ┌────┴─────┬──────────┬─────────────┐
    ▼          ▼          ▼             ▼
┌───────────┐ ┌────────┐ ┌──────────┐ ┌──────────┐
│ Login EST │ │ Login│ │ Login ADM│ │ Signup   │
│           │ │ SEG │ │          │ └──────────┘
└────┬──────┘ └──┬──┘ └────┬─────┘
     │           │         │
     ▼           ▼         ▼
┌──────────────┐ ┌─────────────────┐ ┌───────────────────┐
│ ESTUDIANTE   │ │   SEGURIDAD     │ │    ADMIN          │
├──────────────┤ ├─────────────────┤ ├───────────────────┤
│ Ver Parqueos │ │ Registrar       │ │ Crear Parqueos    │
│ Disponibles  │ │ Entrada/Salida  │ │ Actualizar Cap.   │
│              │ │ Vehículos       │ │ Eliminar Parqueos │
└──────────────┘ └─────────────────┘ └───────────────────┘
```

## 🔑 Endpoints de la API

### Autenticación
- `POST /api/auth/login/estudiantes` - Login Estudiante
- `POST /api/auth/signup/estudiantes` - Registro Estudiante
- `POST /api/auth/login/seguridad` - Login Seguridad
- `POST /api/auth/signup/seguridad` - Registro Seguridad
- `POST /api/admin/auth/login` - Login Admin
- `POST /api/admin/auth/signup` - Registro Admin

### Consultas
- `GET /api/parqueos/disponibilidad` - Listar disponibilidad
- `GET /api/parqueos/{id}/estado` - Estado de parqueo específico

### Gestión de Parqueos (Admin)
- `POST /api/admin/parqueos` - Crear parqueo
- `PUT /api/admin/parqueos/{id}` - Actualizar capacidad
- `DELETE /api/admin/parqueos/{id}` - Eliminar parqueo

### Flujo de Vehículos (Seguridad)
- `POST /api/flujo/entrada` - Registrar entrada
- `PUT /api/flujo/salida` - Registrar salida

## 🔐 Autenticación

La app utiliza **JWT tokens** almacenados en **DataStore** (seguro).

```
1. Login/Signup → Obtener token
2. Token guardado en DataStore
3. Token enviado en header Authorization para requests protegidos
4. Logout → Token eliminado
```

## 📧 Tipos de Datos

### Login/Signup Estudiante
```kotlin
data class LoginEstudianteDTO(
    val carnet: String,
    val password: String
)

data class SignupEstudianteDTO(
    val nombre: String,
    val carnet: String,
    val carrera: String,
    val password: String
)
```

### Estado de Parqueo
```kotlin
data class EstadoParqueoDTO(
    val idParqueo: Long,
    val zona: String,
    val disponibles: Int,
    val lleno: Boolean
)
```

### Registro de Flujo
```kotlin
data class RegistroResponseDTO(
    val idRegistro: Long,
    val placaVehiculo: String,
    val idParqueo: Long,
    val zona: String,
    val idSeguridad: Long,
    val fechaEntrada: String,
    val fechaSalida: String?
)
```

## 🏃 Ejecución

### Opción 1: Android Studio
1. Abrir proyecto en Android Studio
2. Seleccionar dispositivo/emulador
3. Run → Run 'app'

### Opción 2: Terminal
```bash
./gradlew installDebug
adb shell am start -n uam.edu.ni.ecoparqueo/.MainActivity
```

## 🐛 Troubleshooting

### Error: "No internet connection"
- Verificar que el emulador/dispositivo tiene acceso a internet
- Cambiar BASE_URL a tu IP local correcta

### Error: "Failed to apply plugin"
- Limpiar caché: `./gradlew clean`
- Resincronizar: File → Sync Now en Android Studio

### Error: "Connection refused"
- Asegurar que el API está corriendo
- Verificar puerto (default: 8080)
- Usar `adb reverse` para emuladores:
  ```bash
  adb reverse tcp:8080 tcp:8080
  ```

## 📝 Testing con Datos Demo

**Admin:**
- Código: `ADMIN-001`
- Contraseña: `admin123`

**Seguridad:**
- Código: `SEC-001`
- Contraseña: `seguridad123`

## 🎓 Estructura de Directorio en AndroidStudio

```
EcoParqueo/
├── app/
│   ├── src/main/
│   │   ├── java/uam/edu/ni/ecoparqueo/
│   │   └── res/
│   └── build.gradle.kts
├── gradle/
│   └── libs.versions.toml        # Versiones de dependencias
├── build.gradle.kts              # Build raíz
└── settings.gradle.kts
```

## ✨ Características Destacadas

- ✅ **Modularización completa** - Separación clara de capas
- ✅ **Jetpack Compose** - UI moderna y declarativa
- ✅ **Material Design 3** - Diseño profesional
- ✅ **Inyección de dependencias** - Con Hilt
- ✅ **Gestión de estado** - ViewModels + StateFlow
- ✅ **Almacenamiento seguro** - DataStore para sesiones
- ✅ **Handling de errores** - Try-catch y Result types
- ✅ **Corrutinas** - Operaciones asincrónicas
- ✅ **3 Pantallas de Dashboard** - Según rol de usuario

## 📄 Licencia

Proyecto académico ADOO - Universidad Autónoma Metropolitana

## 👥 Autor

Desenvolvido para EcoParqueo - Sistema de gestión de parqueos ecológicos

---

**Versión**: 1.0  
**Última actualización**: 2026-06-22  
**Estado**: ✅ Estructurado y modularizado

