# PisoChollo — Proyecto PMDM (2º DAM)

Aplicación Android desarrollada en **Kotlin** para la asignatura de **Programación Multimedia y Dispositivos Móviles**.

---

## Historial de versiones

### Versión 1.0 — Planificación, Login y Registro

* **Pantalla de inicio de sesión (`LoginActivity`):**
  * Diseño de colores claros (`bg_input.xml`).
  * Validación mediante los métodos `iniciarLogin()` y `estaLogeado()`.
  * Credenciales de prueba en memoria: usuario `admin` y contraseña `1234`.
  * Aviso mediante `Toast` en caso de credenciales incorrectas y navegación a `MainActivity` mediante `Intent` (pasando el nombre de usuario) cuando la sesion es correcta.
* **Registro básico:** Botón de registro que despliega un diálogo para introducir los datos del nuevo usuario e informa del resultado mediante un `Toast`.

### Versión 1.1 — Listados con RecyclerView, Fragmentos y POJOs

* **Arquitectura y capa de datos en memoria:**
  * Modelos POJO: `Piso` (barrio/ciudad, precio, m², planta e imagen) y `ZonaDestacada`.
  * `Repository` con 10 pisos iniciales y zonas destacadas.
  * `InterfaceDao` y `DaoPisos` implementados con el **patrón Singleton**.
* **Dos listados independientes en `MainActivity` (cada uno en su propio `Fragment`):**
  * **Listado Horizontal Superior (`ZonasHorizontalFragment`):** `RecyclerView` horizontal con su propio adaptador (`AdapterZona` y `ViewHZona`).
  * **Listado Vertical Inferior (`PisosFragment`):** `RecyclerView` vertical con CardViews, `AdapterPiso` y `ViewHPiso`.
* **Carga de imágenes y vistas:** Uso de **ViewBinding** en vistas y adaptadores, e integración de **Glide** para cargar las fotografías de los pisos.

### Versión 1.2 — CRUD Completo con DialogFragment y Controller

* **Gestión en `Controller`:** Toda la lógica de inserción, edición y borrado sobre la lista mutable se delega al controlador, comunicándose con el `Adapter` y el `ViewHolder` mediante **funciones lambda**.
* **Alta de pisos (`DialogNewPiso`):**
  * Lanzado desde el `FloatingActionButton` (`+`) dentro de `PisosFragment`.
  * Valida que los campos obligatorios no estén vacíos, añade automáticamente los símbolos `€` y `m²` si el usuario no los introduce, y asigna una imagen por defecto si se deja la URL en blanco.
  * Inserta el elemento, notifica con `notifyItemInserted()` y desplaza el scroll con `scrollToPositionWithOffset()`.
* **Edición de pisos (`DialogEditPiso`):**
  * Reutiliza el layout `dialog_piso.xml`.
  * Recibe los datos actuales del piso seleccionado mediante `Bundle` y las constantes del objeto `ArgumentsPiso`, los precarga en el formulario y actualiza la posición correspondiente al confirmar.
* **Borrado de pisos (`DialogDeletePiso`):**
  * Muestra un diálogo de confirmación antes de eliminar el elemento de la lista y notificar con `notifyItemRemoved()`.

---

## Estructura del proyecto

```text
com.example.login_proyecto
|── activities
|   ── LoginActivity.kt           #Pantalla de login y diálogo de registro
|   ── MainActivity.kt            #Contenedor principal con los dos FragmentContainerView
|── adapter
|   ── AdapterPiso.kt             #Adaptador del listado vertical
|   ── ViewHPiso.kt               #ViewHolder de cada piso
|   ── AdapterZona.kt             #Adaptador del listado horizontal superior
|   ── ViewHZona.kt               #ViewHolder de cada zona destacada
|── controller
|   ── Controller.kt              #Lógica MVC del CRUD y gestión de diálogos
|── dao
|   ── DaoPisos.kt                #Acceso a datos
|── dialogues
|   ── DialogNewPiso.kt           #DialogFragment para añadir un piso
|   ── DialogEditPiso.kt          #DialogFragment para editar un piso (con Bundle)
|   ── DialogDeletePiso.kt        #DialogFragment de confirmación de borrado
|── fragment
|   ── ZonasHorizontalFragment.kt #Fragmento superior
|   ── PisosFragment.kt           #Fragmento inferior
|── interfaces
|   ── InterfaceDao.kt            #Contrato de acceso a datos
|── models
|   ── Piso.kt                    #Clase POJO principal
|   ── ArgumentsPiso.kt           #Claves para paso de argumentos en Bundle
|   ── ZonaDestacada.kt           #Clase POJO del listado horizontal
|── objects_models
    ── Repository.kt              #Repositorio inicial en memoria
```
