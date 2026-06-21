# Llanquihue Tour App - Gestión de Personal

## Descripción
Este proyecto es una aplicación desarrollada en Java para la agencia de turismo "Llanquihue Tour". El sistema lee datos de los colaboradores (Guías, Operadores y Proveedores) desde un archivo de texto externo (.txt) validando su integridad. Crea objetos a partir de esa información aplicando el principio de Composición, los almacena en una colección dinámica (ArrayList) y permite aplicar operaciones básicas de búsqueda interactiva por consola.

## Estructura de Carpetas
El proyecto está organizado bajo una estructura modular profesional:
- `src/model/`: Contiene las clases de dominio `Colaborador` y `Direccion` (relación de composición).
- `src/util/`: Contiene la clase `Validador` encargada de manejar el try-catch de los datos.
- `src/service/`: Contiene la clase `GestorPersonas` que lee y procesa el archivo .txt.
- `src/app/`: Contiene la clase `Main` para la ejecución del programa y la interacción con el usuario.
- `resources/`: Contiene el archivo `colaboradores.txt` con la información base.

## Instrucciones de Ejecución
Para probar el funcionamiento de la aplicación:
1. Clona este repositorio en tu máquina local.
2. Abre el proyecto en IntelliJ IDEA.
3. Dirígete a la ruta `src/app/`, haz clic derecho sobre el archivo `Main.java` y selecciona **"Run 'Main.main()'"**.
4. La consola imprimirá el registro completo del personal. Luego, te pedirá ingresar un "Rol" (por ejemplo: Guia, Operador o Proveedor) para realizar una búsqueda filtrada interactiva.