package com.universidad.tienda.composite;

/**
 * Interfaz base para elementos que forman parte del catálogo.
 */
public interface ItemCatalogo {
    String getNombre();
    double getPrecioTotal();
    void mostrar(int nivel);
}