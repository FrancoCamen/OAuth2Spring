# Instrucciones del Proyecto OAuth2 Authentication

## Descripción

Mini proyecto para practicar autenticación con OAuth2 en Spring Boot con Java 21 y Maven.

## Configuración

- **Java**: 21
- **Maven**: 3.6+
- **Spring Boot**: 3.2.5
- **Base de datos**: H2 (desarrollo)

## Dependencias Instaladas

- ✅ Spring Web
- ✅ Spring Data JPA
- ✅ Spring Security
- ✅ OAuth2 Client
- ✅ Lombok
- ✅ H2 Database
- ✅ Spring Boot DevTools

## Estructura del Proyecto

```
.
├── src/
│   ├── main/
│   │   ├── java/com/example/oauth2auth/
│   │   │   ├── config/SecurityConfig.java
│   │   │   ├── controller/AuthController.java
│   │   │   ├── controller/HomeController.java
│   │   │   ├── model/User.java
│   │   │   ├── repository/UserRepository.java
│   │   │   └── OAuth2AuthApplication.java
│   │   └── resources/application.properties
│   └── test/
├── pom.xml
├── README.md
└── .gitignore
```

## Comandos Útiles

### Compilar

```bash
mvn clean compile
```

### Ejecutar

```bash
mvn spring-boot:run
```

### Empaquetamiento

```bash
mvn clean package
```

### Ejecutar tests

```bash
mvn test
```

## Endpoints Disponibles

- `GET /` - Página de inicio
- `GET /api/auth/user` - Usuario autenticado (requiere auth)
- `GET /h2-console` - Consola H2 (solo desarrollo)

## Próximos Pasos

1. Configurar proveedores OAuth2 (Google, GitHub, etc.)
2. Implementar registro de usuarios
3. Agregar JWT para seguridad stateless
4. Implementar refresh tokens
5. Agregar validaciones y manejo de errores
6. Crear vistas frontend
7. Agregar pruebas unitarias

## Acceso a H2 Console

URL: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: (dejar vacío)

## Estado del Proyecto

- ✅ Proyecto inicializado
- ✅ Dependencias configuradas
- ✅ Estructura básica creada
- ✅ Compilación exitosa
- ⏳ Próximo: Configurar OAuth2 con proveedores reales
