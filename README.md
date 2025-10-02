# Laboratorio 5

Una aplicación Android moderna desarrollada en **Kotlin** con **Jetpack Compose** que te permite explorar el mundo Pokémon de manera interactiva.  
La aplicación consume datos en tiempo real de la **PokeAPI** y muestra un catálogo de Pokémon con detalles completos, implementando un diseño moderno basado en **Material Design 3**.

---

## Características

### Funcionalidades Principales
- **Lista de Pokémon**: Visualiza los primeros 100 Pokémon con imágenes y nombres.  
- **Detalles Completos**: Accede a información detallada de cada Pokémon.  
- **Vistas Múltiples**: Observa cada Pokémon desde 4 ángulos diferentes:
  - Vista frontal normal  
  - Vista trasera normal  
  - Vista frontal shiny  
  - Vista trasera shiny  
- **Navegación Fluida**: Interfaz intuitiva con navegación entre pantallas.  
- **Diseño Moderno**: Implementado completamente con **Material Design 3**.  

---

## Tecnologías Utilizadas

| Tecnología             | Versión        | Propósito                        |
|------------------------|----------------|----------------------------------|
| **Kotlin**             | 1.9+           | Lenguaje de programación         |
| **Jetpack Compose**    | BOM 2023.10+   | UI declarativa                   |
| **Material Design 3**  | 1.1+           | Sistema de diseño                |
| **Retrofit2**          | 2.9.0          | Cliente HTTP                     |
| **Coil**               | 2.5.0          | Carga de imágenes                |
| **Navigation Compose** | 2.7+           | Navegación entre pantallas       |
| **Corrutinas**         | 1.7+           | Programación asíncrona           |

---

## Capturas de Pantalla

### Pantalla de Lista
- Muestra un **grid de Pokémon** con imágenes y nombres.  
- Incluye **indicador de carga** y **manejo de errores** con opción de reintento.  

<img width="300" alt="Lista Pokémon" src="https://github.com/user-attachments/assets/759dfc05-3d1e-4930-8116-cf1ffef14010" />

---

### Pantalla de Detalle
- Visualización de **4 vistas diferentes** del Pokémon seleccionado.  
- Información organizada en **tarjetas con Material Design 3**.  
- Botón para regresar fácilmente a la lista.  

<img width="300" alt="Detalle Pokémon" src="https://github.com/user-attachments/assets/32804ca4-a07f-4cf1-a4c0-e2fe96c2b5d7" />

---

## Instalación

### Prerrequisitos
- Android Studio **Arctic Fox** o superior  
- SDK Android 34 (API 34)  
- Gradle 8.0+  
- Dispositivo o emulador con Android 8.0+ (API 26+)  

### Pasos de Instalación
```bash
git clone https://github.com/PabloVS044/uvg-lab5-pokemon.git
