package app;

import java.util.List;
import java.util.Scanner;

import model.Ahorro;
import model.Corriente;
import model.Cuenta;
import service.IServiceCuenta;
import service.ServiceCuenta;

public class App {

    private static Scanner sc = new Scanner(System.in);
    private static IServiceCuenta serviceCuenta = new ServiceCuenta();

    public static void main(String[] args) {

        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            String opcion = sc.nextLine().trim().toLowerCase();

            switch (opcion) {
                case "a":
                    listarCuentasAhorro();
                    break;
                case "b":
                    listarCuentasCorriente();
                    break;
                case "c":
                    crearCuentaAhorro();
                    break;
                case "d":
                    crearCuentaCorriente();
                    break;
                case "e":
                    obtenerInfoCuenta();
                    break;
                case "f":
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MENU CUENTAS =====");
        System.out.println("a. Listar todas las cuentas Ahorro");
        System.out.println("b. Listar todas las cuentas Corriente");
        System.out.println("c. Crear cuenta de Ahorro");
        System.out.println("d. Crear cuenta Corriente");
        System.out.println("e. Obtener la informacion de la cuenta por el numero de la cuenta");
        System.out.println("f. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void listarCuentasAhorro() {
        List<Cuenta> cuentas = serviceCuenta.listarCuentas();
        System.out.println("\n--- Cuentas de Ahorro ---");
        boolean encontro = false;
        for (Cuenta cuenta : cuentas) {
            if (cuenta instanceof Ahorro) {
                System.out.println(cuenta.toString());
                encontro = true;
            }
        }
        if (!encontro) {
            System.out.println("No hay cuentas de ahorro registradas.");
        }
    }

    private static void listarCuentasCorriente() {
        List<Cuenta> cuentas = serviceCuenta.listarCuentas();
        System.out.println("\n--- Cuentas Corriente ---");
        boolean encontro = false;
        for (Cuenta cuenta : cuentas) {
            if (cuenta instanceof Corriente) {
                System.out.println(cuenta.toString());
                encontro = true;
            }
        }
        if (!encontro) {
            System.out.println("No hay cuentas corrientes registradas.");
        }
    }

    private static void crearCuentaAhorro() {
        System.out.print("Numero de cuenta: ");
        String numeroCuenta = sc.nextLine();

        System.out.print("DNI del cliente: ");
        long dniCliente = Long.parseLong(sc.nextLine());

        System.out.print("Saldo actual: ");
        double saldoActual = Double.parseDouble(sc.nextLine());

        System.out.print("Fecha de creacion (dd/mm/aaaa): ");
        String fechaCreacion = sc.nextLine();

        Ahorro ahorro = new Ahorro(numeroCuenta, dniCliente, saldoActual, fechaCreacion);
        serviceCuenta.crearCuenta(ahorro);

        System.out.println("Cuenta de ahorro creada exitosamente.");
    }

    private static void crearCuentaCorriente() {
        System.out.print("Numero de cuenta: ");
        String numeroCuenta = sc.nextLine();

        System.out.print("DNI del cliente: ");
        long dniCliente = Long.parseLong(sc.nextLine());

        System.out.print("Saldo actual: ");
        double saldoActual = Double.parseDouble(sc.nextLine());

        System.out.print("Impuesto: ");
        double impuesto = Double.parseDouble(sc.nextLine());

        Corriente corriente = new Corriente(numeroCuenta, dniCliente, saldoActual, impuesto);
        serviceCuenta.crearCuenta(corriente);

        System.out.println("Cuenta corriente creada exitosamente.");
    }

    private static void obtenerInfoCuenta() {
        System.out.print("Ingrese el numero de cuenta a buscar: ");
        String numeroCuenta = sc.nextLine();

        Cuenta cuenta = serviceCuenta.obtenerDatosCuenta(numeroCuenta);

        if (cuenta != null) {
            System.out.println("Informacion de la cuenta:");
            System.out.println(cuenta.toString());
        } else {
            System.out.println("No se encontro ninguna cuenta con ese numero.");
        }
    }
}
