# Conversor de monedas en Java 17

Aplicación de consola desarrollada en **Java 17** que permite convertir divisas utilizando la API pública de **ExchangeRate API**.

El programa consume un servicio REST para obtener los tipos de cambio actuales y realiza conversiones entre distintas monedas de América.

---

# Tecnologías utilizadas

- **Java 17**
- **Maven**
- **HttpClient (Java 11+)**
- **Gson**
- **API REST**

API utilizada:

https://v6.exchangerate-api.com

---

# Configuración

## 1. Obtener API Key

Registrarse en:

https://www.exchangerate-api.com

Copiar la **API Key** generada.

---

## 2. Configurar API Key

Editar el archivo: CurrencyService.java

Cambiar:

```java
private static final String API_KEY = "TU_API_KEY";
```

Por:
```java
private static final String API_KEY = "TU_API_KEY_REAL";
```

## 3. Ejemplo de ejecución

```java
Selecciona una opción: 1
Ingresa la cantidad a convertir: 2

Resultado:
2 USD = 72,612.5 ARS
```
