package co.edu.uniquindio.model;

public class Ahorro extends Cuenta {
    private static final double SALDO_MINIMO = 100000;
    private static final double TASA_ANUAL = 0.036;

    public Ahorro (String nroCuenta, String titularCuenta, double saldoActual, String apertura) {
        super(nroCuenta, titularCuenta, saldoActual, apertura);
    }
    @Override
    public void retirar (double cantidad) {
        if (saldoActual - cantidad < SALDO_MINIMO) {
            System.out.println ("Su retiro ha sido rechazado, se requiere que la cuenta tenga un saldo mínimo de $" + SALDO_MINIMO);
            return;
        }
        saldoActual -= cantidad;
    }
    public void aplicarTasaInteres () {
        saldoActual += saldoActual * (TASA_ANUAL /12);
    }
    @Override
    public double calcularComisionMensual() {
        return 0;
    }
}
