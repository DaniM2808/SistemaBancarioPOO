package co.edu.uniquindio.model;

public class Nomina extends Cuenta {

    private int contadorInactivo = 0;

    public Nomina(String nroCuenta, String titular, double saldoActual, String apertura) {
        super(nroCuenta, titular, saldoActual, apertura);
    }

    public void recibirSalario(double monto) {
        depositar(monto);
        contadorInactivo = 0;
    }

    public void mesSinSalario() {
        contadorInactivo++;
        if (contadorInactivo >= 3) {
            System.out.println("Cuenta nómina convertida a cuenta corriente.");
            estado = EstadoCuenta.CERRADA;
        }
    }

    @Override
    public void retirar(double cantidad) {
        saldoActual -= cantidad;
    }

    @Override
    public double calcularComisionMensual() {
        return contadorInactivo > 0 ? 8000 : 0;
    }
}


