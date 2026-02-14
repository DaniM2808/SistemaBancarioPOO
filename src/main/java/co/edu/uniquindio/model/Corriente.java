package co.edu.uniquindio.model;

public class Corriente extends Cuenta{
    private static final double LIMITE_SOBREGIRO = 500000;
    private static final double COMISION_MENSUAL = 15000;
    private static final double INTERES_SOBREGIRO = 0.02;

    public Corriente (String nroCuenta, String titularCuenta, double saldoActual, String apertura) {
        super(nroCuenta, titularCuenta, saldoActual, apertura);
    }
    @Override
    public void retirar(double cantidad) {
        if (saldoActual - cantidad < -LIMITE_SOBREGIRO) {
            System.out.println("Supera el límite de sobregiro.");
            return;
        }
        saldoActual -= cantidad;
    }

    @Override
    public double calcularComisionMensual() {
        double comision = COMISION_MENSUAL;
        if (saldoActual < 0) {
            comision += Math.abs(saldoActual) * INTERES_SOBREGIRO;
        }
        return comision;
    }

}
