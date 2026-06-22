# 🏛️ Arquitectura y Diseño - EcoParqueo App Android

## Introducción

La aplicación EcoParqueo sigue principios de **Clean Architecture** y **MVVM**, asegurando un código mantenible, escalable y fácil de probar.

---

## 🏗️ Capas Arquitectónicas

### 1. **Data Layer (Capa de Datos)**

**Responsabilidad**: Manejar toda la comunicación con fuentes externas (API, BD).

#### Subcapas:

**a) Models** (`data/model/`)
```kotlin
// DTOs serializable con Gson
@Serializable
data class AuthResponse(...)
data class EstadoParqueoDTO(...)
data class RegistroResponseDTO(...)
```

**b) Remote** (`data/remote/`)
```kotlin
// EcoParqueoApi.kt - Interface Retrofit
interface EcoParqueoApi {
    @POST("api/auth/login/estudiantes")
    suspend fun loginEstudiante(@Body request: LoginEstudianteDTO): Response<AuthResponse>
    // ... más endpoints
}

// RetrofitClient.kt - Configuración
object RetrofitClient {
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(jsonConverterFactory)
        .build()
}
```

**c) Local** (`data/local/`)
```kotlin
// SessionManager.kt - Almacenamiento seguro
class SessionManager(context: Context) {
    suspend fun saveSession(token: String, userId: String, ...)
    fun getToken(): Flow<String?>
    suspend fun clearSession()
}
```

**d) Repository** (`data/repository/`)
```kotlin
/**
 * Patrón Repository
 * - Abstrae la lógica de acceso a datos
 * - Centraliza la comunicación API
 * - Retorna Result<T> para manejo de errores
 */
class AuthRepository(
    private val api: EcoParqueoApi,
    private val sessionManager: SessionManager
) {
    suspend fun loginEstudiante(carnet: String, password: String): Result<AuthResponse>
    suspend fun logout()
}
```

---

### 2. **Domain Layer (Capa de Dominio)**

*(En esta versión, la lógica es simple y está en los ViewModels)*

Concepto: Reglas de negocio puras independientes de frameworks.

---

### 3. **UI Layer (Capa de Presentación)**

**Responsabilidad**: Mostrar datos y recopilar input del usuario.

#### Subcapas:

**a) Theme** (`ui/theme/`)
```kotlin
// Color.kt - Paleta Material 3
val Primary = Color(0xFF004532)        // Emerald Green
val Secondary = Color(0xFF416656)      // Green Gray

// Type.kt - Tipografía Inter
val Typography = Typography(
    displayLarge = TextStyle(...),
    headlineLarge = TextStyle(...),
    bodyMedium = TextStyle(...)
)

// Theme.kt - Aplicar tema
@Composable
fun EcoParqueoTheme(...) {
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    )
}
```

**b) Components** (`ui/components/`)
```kotlin
/**
 * Componentes reutilizables diseñados
 * sólo a nivel de la app
 */

@Composable
fun EcoTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isPassword: Boolean = false
)

@Composable
fun EcoButton(
    text: String,
    onClick: () -> Unit,
    isLoading: Boolean = false
)

@Composable
fun EcoCard(modifier: Modifier, content: @Composable () -> Unit)
```

**c) Screens** (`ui/screens/`)
```kotlin
/**
 * Pantallas principales de navegación
 */

// 1. RoleSelectionScreen - Seleccionar rol
@Composable
fun RoleSelectionScreen(navController: NavController) { ... }

// 2. Auth Screens
@Composable
fun LoginEstudianteScreen(navController: NavController) { ... }

// 3. Dashboard Screens
@Composable
fun EstudianteDashboardScreen(navController: NavController) { ... }
```

**d) ViewModels** (`ui/viewmodel/`)
```kotlin
/**
 * Gestión de estado y lógica de presentación
 * - Persiste durante cambios de configuración
 * - Expone StateFlow para observar cambios
 * - Maneja corrutinas
 */

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    sealed class AuthUiState {
        object Idle : AuthUiState()
        object Loading : AuthUiState()
        data class Success(...) : AuthUiState()
        data class Error(val message: String) : AuthUiState()
    }

    fun loginEstudiante(carnet: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.loginEstudiante(carnet, password)
                .onSuccess { /* guardar sesión */ }
                .onFailure { /* mostrar error */ }
        }
    }
}
```

**e) Navigation** (`ui/navigation/`)
```kotlin
/**
 * Rutas de navegación centralizado
 */
object NavigationRoutes {
    const val ROLE_SELECTION = "role_selection"
    const val LOGIN_ESTUDIANTE = "login_estudiante"
    const val ESTUDIANTE_DASHBOARD = "estudiante_dashboard"
    // ... más rutas
}

@Composable
fun EcoParqueoNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.ROLE_SELECTION
    ) {
        composable(NavigationRoutes.ROLE_SELECTION) {
            RoleSelectionScreen(navController)
        }
        // ... más rutas
    }
}
```

---

### 4. **DI Layer (Inyección de Dependencias)**

**Herramienta**: Hilt

#### AppModule.kt
```kotlin
/**
 * Proporciona instancias singleton
 * de componentes principales
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager
    
    @Provides
    @Singleton
    fun provideEcoParqueoApi(): EcoParqueoApi
}
```

#### RepositoryModule.kt
```kotlin
/**
 * Proporciona las implementaciones
 * de repositorios
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideAuthRepository(
        api: EcoParqueoApi,
        sessionManager: SessionManager
    ): AuthRepository
}
```

#### EcoParqueoApplication.kt
```kotlin
/**
 * Application con @HiltAndroidApp
 * Hilt requiere esto para inicializar
 */
@HiltAndroidApp
class EcoParqueoApplication : Application()
```

---

## 🔄 Flujo de Datos

```
┌─────────────────────────────────────────────────────────────┐
│                       UI LAYER                              │
│  ┌──────────────────────────────────────────────────┐      │
│  │ Screen (Composable)                              │      │
│  │ - Render UI                                      │      │
│  │ - Recopilar input del usuario                   │      │
│  └────────────────────┬─────────────────────────────┘      │
│                       │                                     │
│  ┌────────────────────▼─────────────────────────────┐      │
│  │ ViewModel (Hilt-injected)                        │      │
│  │ - StateFlow<UiState>                             │      │
│  │ - Llama a Repository                             │      │
│  │ - Actualiza state según respuesta                │      │
│  └────────────────────┬─────────────────────────────┘      │
└────────────────────────────────────────────────────────────┘
                       │
┌──────────────────────▼────────────────────────────────────┐
│                    DATA LAYER                             │
│  ┌─────────────────────────────────────────────────┐     │
│  │ Repository                                      │     │
│  │ - Combina fuentes de datos (Remote + Local)    │     │
│  │ - Retorna Result<T>                             │     │
│  └────────────────────┬────────────────────────────┘     │
│                       │                                   │
│       ┌───────────────┴───────────────┐                  │
│       │                               │                  │
│  ┌────▼──────────────┐  ┌────────────▼────┐            │
│  │ Remote (API)      │  │ Local (DataStore)│            │
│  │ - Retrofit        │  │ - SessionManager │            │
│  │ - HTTP Requests   │  │ - Token Storage  │            │
│  └───────────────────┘  └──────────────────┘            │
└──────────────────────────────────────────────────────────┘
```

---

## 🔒 Manejo de Errores

```kotlin
// Result<T> Wrapping
suspend fun loginEstudiante(...): Result<AuthResponse> = runCatching {
    val response = api.loginEstudiante(...)
    if (!response.isSuccessful) {
        throw Exception("HTTP ${response.code()}")
    }
    response.body() ?: throw Exception("Empty response")
}

// En ViewModel
.onSuccess { auth ->
    _uiState.value = AuthUiState.Success(...)
}
.onFailure { error ->
    _uiState.value = AuthUiState.Error(error.message)
}
```

---

## 🧵 Corrutinas y Asincronía

```kotlin
// En ViewModel
viewModelScope.launch {  // Scope ligado al ViewModel
    _uiState.value = UiState.Loading
    
    try {
        val token = authRepository.getToken().firstOrNull()
        val result = repository.obtenerDatos(token)
        
        result
            .onSuccess { data ->
                _uiState.value = UiState.Success(data)
            }
            .onFailure { error ->
                _uiState.value = UiState.Error(error.message)
            }
    } catch (e: Exception) {
        _uiState.value = UiState.Error(e.message)
    }
}
```

---

## 📦 Inyección de Dependencias (Hilt)

```kotlin
// 1. Definir en Módulo
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideApi(): EcoParqueoApi = /* crear */
}

// 2. Inyectar en ViewModel
@HiltViewModel
class MyViewModel @Inject constructor(
    private val api: EcoParqueoApi,
    private val repo: MyRepository
) : ViewModel()

// 3. Usar en Screen
@Composable
fun MyScreen(viewModel: MyViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
}
```

---

## 🎯 Patrones Utilizados

| Patrón | Ubicación | Propósito |
|--------|-----------|----------|
| **Repository** | `data/repository/` | Abstrae acceso a datos |
| **ViewModel** | `ui/viewmodel/` | Gestión de estado |
| **Factory** | Hilt DI | Crear instancias |
| **Singleton** | DI | Instancia única global |
| **Observer** | StateFlow | Observar cambios |
| **Sealed Class** | UiState | Estados tipados |

---

## ✅ Principios SOLID

- **S**ingle Responsibility: Cada clase tiene una responsabilidad
- **O**pen/Closed: Abierto a extensión, cerrado a modificación
- **L**iskov Substitution: Interfaces permiten sustitución
- **I**nterface Segregation: Interfaces específicas (Retrofit)
- **D**ependency Inversion: Depender de abstracciones (Repository)

---

## 🚀 Escalabilidad

Para agregar un nuevo endpoint:

1. **Agregar a API Interface**
```kotlin
@GET("api/nuevo-endpoint")
suspend fun nuevoEndpoint(...): Response<MiDTO>
```

2. **Crear Repository**
```kotlin
class MiRepository(private val api: EcoParqueoApi) {
    suspend fun llamar(): Result<MiDTO> = runCatching { ... }
}
```

3. **Crear ViewModel**
```kotlin
@HiltViewModel
class MiViewModel @Inject constructor(
    private val repository: MiRepository
) : ViewModel() { ... }
```

4. **Crear Screen**
```kotlin
@Composable
fun MiScreen(viewModel: MiViewModel = hiltViewModel()) { ... }
```

5. **Agregar a Navigation**
```kotlin
composable(NavigationRoutes.MI_RUTA) {
    MiScreen(navController)
}
```

---

## 📊 Dependencias Principales

| Librería | Versión | Propósito |
|----------|---------|----------|
| Retrofit | 2.10.0 | HTTP Client |
| OkHttp | 4.11.0 | Interceptores |
| Hilt | 2.51.1 | DI |
| Compose | 2024.09 | UI |
| NavCompose | 2.8.1 | Navegación |
| DataStore | 1.0.0 | Almacenamiento |
| Kotlin Serialization | 1.7.0 | JSON |

---

## 🔒 Seguridad

1. **JWT en DataStore** - Token encriptado localmente
2. **HTTPS ready** - Compatible con certificados SSL
3. **No hardcoded secrets** - Usar BuildConfig
4. **Validación input** - Antes de enviar a API

---

## 📱 Material Design 3

```kotlin
// Integración completa
@Composable
fun EcoParqueoTheme(...) {
    MaterialTheme(
        colorScheme = colorScheme,      // Colores personalizados
        typography = Typography,         // Tipografía Inter
        shapes = Shapes()                // Rounded corners
    ) {
        content()
    }
}
```

---

## 🧪 Testing (Futura Extensión)

```kotlin
// Unit Tests
@Test
fun testLoginSuccess() {
    // Mock repository
    // Assert state changes
}

// Integration Tests
@RunWith(AndroidJUnit4::class)
class AuthScreenTest {
    // Comprueba autenticación completa
}
```

---

**Resumen**: Una arquitectura moderna, escalable y modularizada que separa claramente responsabilidades y es fácil de mantener y extender.

