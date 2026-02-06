# Horóscopo por Fecha (Jetpack Compose)

App Android hecha con **Jetpack Compose** que permite al usuario seleccionar su **fecha de nacimiento** con un **DatePicker de Material3** y consultar el horóscopo consumiendo un servicio REST.

El servicio recibe únicamente **día** y **mes**, pero la app puede mostrar también el **año** en pantalla (para el usuario).

---

## ✨ Funcionalidad

- Selección de fecha con **Material3 DatePickerDialog**
- Extrae **día** y **mes** a partir de la fecha seleccionada
- Consume el endpoint:
    - `GET https://loteriasvarias.onrender.com/horoscopo/fecha?dia=10&mes=1`
- Muestra el resultado en la misma pantalla
- Manejo básico de estados:
    - cargando
    - error de red / error HTTP
    - resultado

---

## 🧱 Tecnologías

- Kotlin
- Jetpack Compose + Material3
- ViewModel
- StateFlow
- Coroutines
- Retrofit
- Converter Scalars (respuesta como texto plano)

---

## 📁 Estructura sugerida de archivos

