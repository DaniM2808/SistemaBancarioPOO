package co.edu.uniquindio;

import co.edu.uniquindio.model.Ahorro;
import co.edu.uniquindio.model.Banco;
import co.edu.uniquindio.model.Corriente;
import co.edu.uniquindio.model.Nomina;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== CREANDO BANCO =====");
        Banco banco = new Banco("Banco Central", "BC01");

        System.out.println("\n===== CASO MARÍA (AHORROS) =====");

        Ahorro maria = new Ahorro(
                "1234567890",
                "María Gómez",
                500000,
                "2026-01-10"
        );

        banco.agregarCuenta(maria);

        maria.retirar(450000);
        maria.aplicarTasaInteres();

        maria.mostrarInformacion();

        System.out.println("\n===== CASO JUAN (CORRIENTE) =====");

        Corriente juan = new Corriente(
                "0987654321",
                "Juan Pérez",
                50000,
                "2026-02-15"
        );

        banco.agregarCuenta(juan);

        juan.retirar(400000);

        double comisionJuan = juan.calcularComisionMensual();
        System.out.println("Comisión mensual (2% del monto en sobregiro) Juan: $" + comisionJuan);

        juan.mostrarInformacion();

        System.out.println("\n===== CASO PEDRO (NOMINA) =====");

        Nomina pedro = new Nomina(
                "1122334455",
                "Pedro Ramírez",
                0,
                "2024-03-01"
        );

        banco.agregarCuenta(pedro);

        pedro.recibirSalario(1500000);
        pedro.mesSinSalario();
        pedro.mesSinSalario();
        pedro.mesSinSalario();

        double comisionPedro = pedro.calcularComisionMensual();
        System.out.println("Comisión mensual Pedro: $" + comisionPedro);
        pedro.mostrarInformacion();

        System.out.println("\n===== LISTADO GENERAL BANCO =====");
        banco.listarCuentas();
    }
}





