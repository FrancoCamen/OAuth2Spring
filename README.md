# OAuth2 GitHub Authentication - Spring Boot

📚 **Mini proyecto para aprender OAuth2 con GitHub en Spring Boot**

Este es un proyecto educativo donde estoy aprendiendo cómo implementar autenticación OAuth2 usando GitHub como proveedor en una aplicación Spring Boot. El objetivo es entender el flujo completo de autenticación mediante OAuth2 y cómo integrarlo en una aplicación web.

## 🎯 Objetivo

Aprender y practicar:

- Cómo funciona OAuth2
- Integración con GitHub OAuth2
- Autenticación segura en Spring Boot
- Gestión de sesiones y usuarios
- Uso de Spring Security

## 📋 Requisitos

- Java 21
- Maven 3.6+
- Cuenta en GitHub
- IDE (Eclipse, IntelliJ IDEA, VS Code)

## 📦 Dependencias

- **Spring Boot**: 3.2.5 (última versión estable)
- **Spring Web**: Para crear REST APIs
- **Spring Data JPA**: Para acceso a datos
- **Spring Security**: Para seguridad
- **OAuth2 Client**: Para integración con OAuth2
- **Lombok**: Para reducir código boilerplate
- **H2 Database**: Base de datos en memoria para desarrollo

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/example/oauth2auth/
│   │       ├── config/
│   │       │   └── SecurityConfig.java          # Configuración de seguridad
│   │       ├── controller/
│   │       │   ├── AuthController.java          # Controlador de autenticación
│   │       │   └── HomeController.java          # Página de inicio
│   │       ├── model/
│   │       │   └── User.java                    # Entidad Usuario
│   │       ├── repository/
│   │       │   └── UserRepository.java          # Acceso a datos
│   │       └── OAuth2AuthApplication.java       # Clase principal
│   └── resources/
│       └── application.properties               # Configuración de la app
└── test/
```

## 🚀 Cómo Ejecutar

### 1. Compilar el proyecto

```bash
mvn clean compile
```

### 2. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## 🔑 Endpoints Disponibles

- `GET /` - Página de inicio
- `GET /api/auth/user` - Obtener usuario autenticado (requiere OAuth2)
- `GET /h2-console` - Consola H2 para ver la base de datos

## ⚙️ Configuración de GitHub OAuth2

Para autenticarse con GitHub, necesitas:

### Paso 1: Crear una GitHub OAuth App

1. Ve a [GitHub Settings → Developer settings → OAuth Apps](https://github.com/settings/developers)
2. Haz clic en "New OAuth App"
3. Rellena los datos:
   - **Application name**: Mi App OAuth2
   - **Homepage URL**: `http://localhost:8080`
   - **Authorization callback URL**: `http://localhost:8080/login/oauth2/code/github`
4. Copia el **Client ID** y **Client Secret**

### Paso 2: Configurar en application.properties

Agrega esto a `src/main/resources/application.properties`:

```properties
spring.security.oauth2.client.registration.github.client-id=YOUR_GITHUB_CLIENT_ID
spring.security.oauth2.client.registration.github.client-secret=YOUR_GITHUB_CLIENT_SECRET
spring.security.oauth2.client.registration.github.scope=user:email,read:user
```

## 💡 Notas Importantes

- La base de datos H2 está en memoria (se resetea al reiniciar)
- CSRF está deshabilitado (solo para desarrollo)
- Las contraseñas se encriptan con BCryptPasswordEncoder
- El flujo OAuth2 se maneja automáticamente con Spring Security

## 📚 Lo que estoy aprendiendo

- [x] Configuración básica de Spring Boot
- [x] Spring Security y autenticación
- [ ] Flujo completo de OAuth2 con GitHub
- [ ] Manejo de sesiones y usuarios
- [ ] JWT para autenticación stateless
- [ ] Refresh tokens

## 🔧 Próximos Pasos

- Implementar registro de usuarios con GitHub OAuth2
- Agregar formularios de login/logout
- Implementar JWT para seguridad stateless
- Agregar más proveedores OAuth2 (Google, etc.)
- Crear pruebas unitarias
- Desplegar a un servidor

## 📖 Recursos Útiles

- [Spring Security OAuth2 Documentation](https://spring.io/projects/spring-security)
- [GitHub OAuth Documentation](https://docs.github.com/en/developers/apps/building-oauth-apps)
- [Spring Boot 3.2 Guide](https://spring.io/projects/spring-boot)

## 👨‍💻 Autor

Proyecto personal para aprendizaje de OAuth2 con Spring Boot

## 📄 Licencia

MIT - Libre para usar con fines educativos
