/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp2_s4_cristian_lopez.Modelos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author crist
 */
public class MenuPrincipal {
    private Inventario inventario;
    private Scanner sc;

    public MenuPrincipal() {
        inventario = new Inventario();
        sc = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ INVENTARIO ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Actualizar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Buscar producto por nombre");
            System.out.println("5. Buscar producto por descripción");
            System.out.println("6. Listar productos");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: agregar(); break;
                case 2: actualizar(); break;
                case 3: eliminar(); break;
                case 4: buscarNombre(); break;
                case 5: buscarDescripcion(); break;
                case 6: inventario.listarProductos(); break;
                case 7: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 7);
    }

    private void agregar() {
        System.out.println("\n--- Agregar Producto ---");
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Descripción: ");
        String desc = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        inventario.agregarProducto(new Producto(id, nombre, desc, precio, cantidad));
    }

    private void actualizar() {
        System.out.println("\n--- Actualizar Producto ---");
        System.out.print("Nombre del producto a actualizar: ");
        String nombre = sc.nextLine();
        System.out.print("Nuevo precio: ");
        double precio = sc.nextDouble();
        System.out.print("Nueva cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        inventario.actualizarProducto(nombre, precio, cantidad);
    }

    private void eliminar() {
        System.out.println("\n--- Eliminar Producto ---");
        System.out.print("Nombre del producto a eliminar: ");
        String nombre = sc.nextLine();
        inventario.eliminarProducto(nombre);
    }

    private void buscarNombre() {
        System.out.println("\n--- Buscar por Nombre ---");
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        Producto p = inventario.buscarPorNombre(nombre);
        if (p != null) {
            System.out.println("Producto encontrado: " + p);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void buscarDescripcion() {
        System.out.println("\n--- Buscar por Descripción ---");
        System.out.print("Texto a buscar: ");
        String texto = sc.nextLine();
        ArrayList<Producto> lista = inventario.buscarPorDescripcion(texto);
        if (lista.isEmpty()) {
            System.out.println("No se encontraron productos con esa descripción.");
        } else {
            System.out.println("Productos encontrados:");
            for (Producto p : lista) {
                System.out.println(p);
            }
        }
    }
}