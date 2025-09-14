/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exp2_s4_cristian_lopez;

import com.mycompany.exp2_s4_cristian_lopez.Modelos.Inventario;
import com.mycompany.exp2_s4_cristian_lopez.Modelos.Producto;
import java.util.Scanner;

/**
 *
 * @author crist
 */
public class GestionInventarioJava {

   public static void main(String[] args) {
        Inventario inventario = new Inventario();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ INVENTARIO ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Actualizar producto");
            System.out.println("3. Buscar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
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
                    inventario.agregarProducto(new Producto(id, nombre, desc, precio, cantidad));
                    break;

                case 2:
                    System.out.print("Nombre del producto a actualizar: ");
                    String nombreActualizar = sc.nextLine();
                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = sc.nextDouble();
                    System.out.print("Nueva cantidad: ");
                    int nuevaCantidad = sc.nextInt();
                    inventario.actualizarProducto(nombreActualizar, nuevoPrecio, nuevaCantidad);
                    break;

                case 3:
                    System.out.print("Nombre del producto a buscar: ");
                    String nombreBuscar = sc.nextLine();
                    Producto encontrado = inventario.buscarPorNombre(nombreBuscar);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    inventario.listarProductos();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
