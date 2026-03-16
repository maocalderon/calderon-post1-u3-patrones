# Tienda Patrones Estructurales - UDES

Proyecto de simulacion de una tienda virtual en Spring Boot, implementando patrones de diseño estructurales para la asignatura de Patrones de Diseño de Software.

## 🛠️ Instrucciones de Ejecucion

1. Asegurese de tener Java 17 y Maven instalados.
2. Clone este repositorio.
3. Abra una terminal en la raiz del proyecto.
4. Para compilar y ejecutar las pruebas unitarias:
##  Patrones de Diseño Aplicados

### 1. Patron Adapter
* **Problema:** El sistema necesitaba integrarse con dos pasarelas de pago externas (PayPal y Stripe) que tienen firmas de metodos diferentes.
* **Solucion:** Se implemento una interfaz `PasarelaPago` (Target) y adaptadores especificos (`PayPalAdapter` y `StripeAdapter`) que traducen las peticiones del sistema a las APIs externas sin modificar su codigo original.

### 2. Patron Composite
* **Problema:** El catalogo requeria manejar productos individuales y categorias anidadas de forma uniforme.
* **Solucion:** Se creo la interfaz `ItemCatalogo` (Component). La clase `Producto` actua como Leaf (hoja) y la clase `Categoria` como Composite, permitiendo calcular recursivamente el precio total de cualquier rama del arbol de productos.

## 📸 Evidencia de Ejecucion
*(Agrega aqui tu captura de pantalla de la terminal mostrando el BUILD SUCCESS y el catalogo impreso)*
