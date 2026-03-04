/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.main;

import com.empresa.dao.EmpleadoDAO;
import com.empresa.modelo.Empleado;
import java.util.Scanner;

/**
 *
 * @author jacki
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmpleadoDAO dao = new EmpleadoDAO();
        int opcion;

        do {
            System.out.println(" ");
            System.out.println("----- SISTEMA EMPRESARIAL -----");
            System.out.println("1. Agregar empleado");
            System.out.println("2. Modificar salario");
            System.out.println("3. Eliminar empleado");
            System.out.println("4. Listar empleados");
            System.out.println("5. Salir");
            System.out.println(" ");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println(" ");
            switch (opcion) {

                case 1:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Apellido Paterno: ");
                    String ap = sc.nextLine();

                    System.out.print("Apellido Materno: ");
                    String am = sc.nextLine();

                    System.out.println("Departamento:");
                    System.out.println("1. Sistemas");
                    System.out.println("2. Calidad");
                    System.out.println("3. Recursos Humanos");
                    System.out.print("Seleccione el numero: ");
                    int depId = sc.nextInt();

                    System.out.print("Salario: ");
                    double salario = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Numero de Cuenta: ");
                    String cuenta = sc.nextLine();

                    Empleado emp = new Empleado(nombre, ap, am, depId, salario, cuenta);
                    dao.agregarEmpleado(emp);
                    break;

                case 2:

                    System.out.print("Numero de cuenta del empleado a modificar: ");
                    String cuentaBuscar = sc.nextLine();

                    if (!dao.existeNumeroCuenta(cuentaBuscar)) {
                        System.out.println("No existe un empleado con ese numero de cuenta.");
                        System.out.println("Regresando al menu principal...");
                        break; //Regresa al menú automáticamente en caso de que no exista el empleado
                    }

                    System.out.println("\nEmpleado encontrado. Ingrese los nuevos datos:");

                    System.out.print("Nombre: ");
                    String nombreNuevo = sc.nextLine();

                    System.out.print("Apellido Paterno: ");
                    String apNuevo = sc.nextLine();

                    System.out.print("Apellido Materno: ");
                    String amNuevo = sc.nextLine();

                    System.out.println("Departamento:");
                    System.out.println("1. Sistemas");
                    System.out.println("2. Calidad");
                    System.out.println("3. Recursos Humanos");
                    System.out.print("Seleccione el numero: ");
                    int depNuevo = sc.nextInt();

                    System.out.print("Salario: ");
                    double salarioNuevo = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Nuevo Numero de Cuenta: ");
                    String cuentaNueva = sc.nextLine();

                    Empleado empActualizado = new Empleado(
                            nombreNuevo,
                            apNuevo,
                            amNuevo,
                            depNuevo,
                            salarioNuevo,
                            cuentaNueva
                    );

                    dao.modificarEmpleado(cuentaBuscar, empActualizado);
                    break;

                case 3:

                    System.out.print("Numero de cuenta del empleado a eliminar: ");
                    String cuentaEliminar = sc.nextLine();

                    if (!dao.existeNumeroCuenta(cuentaEliminar)) {
                        System.out.println("No existe un empleado con ese numero de cuenta.");
                        System.out.println("Regresando al menu principal...");
                        break;
                    }

                    dao.eliminarEmpleado(cuentaEliminar);
                    break;

                case 4:
                    dao.listarEmpleados();
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);

        sc.close();
    }
}
