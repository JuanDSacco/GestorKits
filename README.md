# 🛠️ GestorKits

**Sistema de gestión de artículos y kits de repuestos automotores**

> Aplicación de escritorio en desarrollo, orientada a la organización de repuestos, la creación de kits y el cálculo automático de sus costos.

![Java](https://img.shields.io/badge/Lenguaje-Java-E76F00?style=flat-square)
![POO](https://img.shields.io/badge/Paradigma-POO-2563EB?style=flat-square)
![Eclipse](https://img.shields.io/badge/IDE-Eclipse-2C2255?style=flat-square)
![Estado](https://img.shields.io/badge/Estado-En_desarrollo-F59E0B?style=flat-square)

---

## 📋 Descripción del proyecto

**GestorKits** es un proyecto personal desarrollado en Java que busca facilitar la gestión de artículos y el armado de kits de repuestos automotores.

Su objetivo es permitir la organización de un catálogo de repuestos, la combinación de artículos en kits y la **actualización automática del costo total** de cada kit cuando cambia el costo de alguno de sus componentes.

---

## ⚙️ Funcionalidades

### Implementadas

- **Modelado de artículos:** código inmutable, descripción y costo.
- **Validación de códigos:** únicamente caracteres alfanuméricos, sin espacios ni caracteres especiales.
- **Validación de datos:** descripción no vacía y costo mayor a cero.
- **Modificación controlada:** actualización de la descripción y el costo.
- **Manejo de excepciones:** protección frente a datos inválidos.

### Planificadas

- Registro, búsqueda, modificación y eliminación de artículos en un catálogo.
- Control de códigos duplicados.
- Creación y administración de kits compuestos por varios artículos.
- Cálculo y actualización automática del costo de los kits.
- Menú de interacción con el usuario.
- Interfaz gráfica de escritorio y almacenamiento persistente.

---

## 💻 Tecnologías y herramientas

| Tecnología | Aplicación | Estado |
|:---|:---|:---|
| **Java** | Lenguaje principal | En uso |
| **POO** | Encapsulamiento y organización de clases | En uso |
| **Eclipse IDE** | Entorno de desarrollo | En uso |
| **Git y GitHub** | Control de versiones | Previsto para el proyecto |
| **HashMap / ArrayList** | Gestión de artículos y kits | Planificadas |
| **Swing** | Interfaz gráfica de escritorio | Planificada |
| **SQLite** | Persistencia de datos | Planificada |

---

## 🧩 Estructura del proyecto

| Clase | Responsabilidad | Estado |
|:---|:---|:---|
| `Articulo` | Representar un repuesto y validar sus datos. | ✅ Implementada |
| `Catalogo` | Almacenar y administrar los artículos. | 🔜 Próxima etapa |
| `Kit` | Agrupar artículos y calcular su costo total. | ⏳ Planificada |
| `MenuPrincipal` | Interactuar con el usuario y gestionar las excepciones. | ⏳ Planificada |

---


## 📍 Estado del desarrollo

- [x] Diseño e implementación de la clase `Articulo`.
- [ ] Implementación del catálogo de artículos.
- [ ] Gestión y cálculo de costos de kits.
- [ ] Menú principal e integración de funcionalidades.
- [ ] Interfaz gráfica de escritorio.
- [ ] Persistencia de datos.

---

## 👨‍💻 Autor

**Juan Sacco**  
Estudiante de Analista de Sistemas.

Proyecto personal orientado a aplicar conocimientos de **Java, Programación Orientada a Objetos, Estructuras de Datos y Desarrollo de Software** a una necesidad concreta del rubro de repuestos automotores.
