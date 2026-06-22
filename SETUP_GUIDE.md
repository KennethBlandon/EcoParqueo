# 🛠️ Guía de Setup y Compilación - EcoParqueo

## Pre-requisitos

✅ Android Studio Hedgehog o superior
✅ JDK 11 o superior
✅ Android SDK 24-36
✅ Gradle 9.3+

## Pasos de Instalación

### 1️⃣ Abrir en Android Studio

```bash
- Abre Android Studio
- File → Open → C:\Users\Kenne\AndroidStudioProjects\EcoParqueo
```

### 2️⃣ Sincronizar Gradle

```
- Aparecerá un banner "Gradle Sync Now"
- Click en "Sync Now"
- Esperar a que descargue todas las dependencias
```

Si no aparece automáticamente:
```
- File → Sync Now
- O presiona Ctrl + Shift + Alt + S
```

### 3️⃣ Configurar API Base URL

**Archivo:** `app/src/main/java/uam/edu/ni/ecoparqueo/data/remote/RetrofitClient.kt`

Cambiar esta línea según tu configuración:
```kotlin
private const val BASE_URL = "http://192.168.1.100:8080/"
```

**Opciones comunes:**

| Entorno | URL |
|---------|-----|
| Local (PC) | `http://localhost:8080/` |
| Red local | `http://192.168.1.X:8080/` (tu IP local) |
| Emulador Android | `http://10.0.2.2:8080/` |
| Dispositivo físico | IP pública o local según red |

### 4️⃣ Compilar el Proyecto

**Opción A: Android Studio**
```
- Build → Make Project
- O presiona Ctrl + F9
```

**Opción B: Terminal**
```bash
cd C:\Users\Kenne\AndroidStudioProjects\EcoParqueo
./gradlew assembleDebug
```

### 5️⃣ Ejecutar en Emulador

**Crear/Seleccionar Emulador:**
```
- Tools → Device Manager
- Create Device (si no existe)
- Seleccionar API nivel 24+
- Presionar play para iniciar
```

**Run la app:**
```
- Run → Run 'app'
- O presionar Shift + F10
```

### 6️⃣ Verificar Conexión a API

Cuando inicia la app, intenta hacer login. Si falla conexión:

**Opción 1: Emulador + Local**
```bash
adb reverse tcp:8080 tcp:8080
```

**Opción 2: Emulador + Red**
- Usar IP local de tu computadora (ej: 192.168.1.5)
- BASE_URL: `http://192.168.1.5:8080/`

**Opción 3: Dispositivo Físico**
- Conectar a la misma red que la API
- Usar IP local de la computadora

---

## ✅ Checklist de Verificación

- [ ] Android Studio abre el proyecto sin errores
- [ ] Gradle sincroniza correctamente
- [ ] No hay errores rojos en el código
- [ ] Emulador inicia correctamente
- [ ] App compila sin errores (BUILD SUCCESSFUL)
- [ ] App inicia en el emulador
- [ ] Login funciona (conecta a API)

---

## 🔧 Solución de Problemas

### ❌ Error: "Android SDK not found"

```bash
- File → Settings → Appearance & Behavior → System Settings → Android SDK
- Instalar SDK nivel 24-36
```

### ❌ Error: "Gradle sync failed"

```bash
./gradlew clean
./gradlew build --refresh-dependencies
```

### ❌ Error: "Connection refused"

1. Verificar que la API está corriendo
2. Verificar URL en RetrofitClient.kt
3. Verificar firewall
4. Para emulador: `adb reverse tcp:8080 tcp:8080`

### ❌ Error: "Plugin not found"

```bash
./gradlew clean
Invalidate Caches and Restart en Android Studio
```

### ❌ App compila pero no inicia

```bash
- Limpiar app: adb shell pm clear uam.edu.ni.ecoparqueo
- Desinstalar: adb uninstall uam.edu.ni.ecoparqueo
- Recompilar: Build → Rebuild Project
```

---

## 📊 Estructura de Módulos

```
app/                           # Módulo principal
├── data/                       # Capa de datos
│   ├── model/                 # Modelos DTO
│   ├── remote/                # Retrofit APIs
│   ├── local/                 # DataStore
│   └── repository/            # Repositorios
├── ui/                        # Capa presentación
│   ├── theme/                 # Temas y colores
│   ├── components/            # Componentes reutilizables
│   ├── screens/               # Pantallas
│   ├── navigation/            # Rutas
│   └── viewmodel/             # ViewModels
└── di/                         # Inyección de dependencias
```

---

## 🧪 Credenciales de Prueba

### Admin
```
Código: ADMIN-001
Contraseña: admin123
```

### Seguridad
```
Código: SEC-001
Contraseña: seguridad123
```

### Estudiante
- Crear nuevo con signup
- Usar cualquier carnet/contraseña

---

## 📱 Pantallas Disponibles

1. **RoleSelectionScreen** - Seleccionar rol (entrada)
2. **LoginEstudiante** - Login estudiante
3. **SignupEstudiante** - Registro estudiante
4. **LoginSeguridad** - Login seguridad
5. **SignupSeguridad** - Registro seguridad
6. **LoginAdmin** - Login administrador
7. **SignupAdmin** - Registro administrador
8. **EstudianteDashboard** - Ver parqueos disponibles
9. **SeguridadDashboard** - Registrar entrada/salida
10. **AdminDashboard** - Gestionar parqueos

---

## 🚀 Comandos Útiles

### Gradle
```bash
./gradlew clean                 # Limpiar caché
./gradlew assembleDebug         # Compilar debug
./gradlew assembleRelease       # Compilar release
./gradlew test                  # Ejecutar tests
```

### ADB (Android Debug Bridge)
```bash
adb devices                     # Listar dispositivos
adb install app.apk            # Instalar APK
adb uninstall package.name     # Desinstalar app
adb logcat                      # Ver logs
adb reverse tcp:8080 tcp:8080   # Redireccionar puertos
```

---

## 📚 Recursos

- [Android Developers](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Hilt Documentation](https://dagger.dev/hilt/)
- [Retrofit](https://square.github.io/retrofit/)
- [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

---

**Última actualización**: 2026-06-22

