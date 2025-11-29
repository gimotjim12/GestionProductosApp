/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionproductosapp;

/**
 *
 * @author Huawei
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionProductosApp {

    private List<Producto> inventario = new ArrayList<>();

    // Inicializar lista de productos
    public void inicializarInventario() {
        inventario.add(new Producto("Laptop Huawei", "Electronica", 15000, 10));
        inventario.add(new Producto("Mouse inalambrico", "Electronica", 300, 40));
        inventario.add(new Producto("Mesa de madera", "Hogar", 2500, 5));
        inventario.add(new Producto("Cafetera", "Electronica", 1200, 12));
        inventario.add(new Producto("Silla de escritorio", "Oficina", 3500, 7));
    }

    // Función de orden superior
    public void ejecutarOperacion(String titulo, Runnable operacion) {
        System.out.println("\n=== " + titulo + " ===");
        operacion.run();
    }


    public static void main(String[] args) {

        GestionProductosApp app = new GestionProductosApp();
        app.inicializarInventario();

        Runnable mostrarCatalogo = () -> {
            app.inventario.forEach(System.out::println);
        };

        Runnable calcularEstadisticas = () -> {

            double promedio = app.inventario.stream()
                    .mapToDouble(Producto::getPrecio)
                    .average()
                    .orElse(0);

            int totalStock = app.inventario.stream()
                    .mapToInt(Producto::getStock)
                    .sum();

            Producto max = app.inventario.stream()
                    .max(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

            Producto min = app.inventario.stream()
                    .min(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

            System.out.println("Precio promedio: " + promedio);
            System.out.println("Total de productos en stock: " + totalStock);
            System.out.println("Producto mas caro: " + max);
            System.out.println("Producto mas barato: " + min);
        };

        Runnable aplicarDescuento = () -> {
            app.inventario.stream()
                    .filter(p -> p.getCategoria().equalsIgnoreCase("Electronica"))
                    .forEach(p -> {
                        double nuevoPrecio = p.getPrecio() * 0.90; // 10% descuento
                        System.out.println(p.getNombre() + " nuevo precio: " + nuevoPrecio);
                    });
        };

        app.ejecutarOperacion("Mostrar catalogo", mostrarCatalogo);
        app.ejecutarOperacion("Calcular estadisticas", calcularEstadisticas);
        app.ejecutarOperacion("Aplicar descuento 10% a Electronica", aplicarDescuento);
    }
}
