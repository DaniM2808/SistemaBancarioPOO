package co.edu.uniquindio.model;

public abstract class Cuenta {
    private final String NROCUENTA;
    private String titularCuenta;
    protected double saldoActual;
    private final String APERTURA;
    protected EstadoCuenta estado;

    public Cuenta(String nroCuenta, String titularCuenta, double saldoActual, String apertura) {
        this.NROCUENTA = nroCuenta;
        this.titularCuenta = titularCuenta;
        this.saldoActual = saldoActual;
        this.APERTURA = apertura;
        this.estado = EstadoCuenta.ACTIVA;
    }

    public void depositar (double cantidad) {
        if (estado != EstadoCuenta.ACTIVA) {
            System.out.println ("No se puede depositar porque la cuenta no está activa");
            return;
        }
        if (cantidad<=0) {
            System.out.println ("Cantidad inválida");
            return;
        }
        saldoActual += cantidad;
    }
    public double getSaldo() {
        return saldoActual;
    }
    public void bloquear() {
        estado = EstadoCuenta.BLOQUEADA;
    }
    public void desbloquear() {
        if (estado == EstadoCuenta.BLOQUEADA) {
            estado = EstadoCuenta.ACTIVA;
        }
    }
    public void mostrarInformacion() {
        System.out.println ("Cuenta:" + NROCUENTA);
        System.out.println ("Titular:" + titularCuenta);
        System.out.println ("Saldo: $" + saldoActual);
        System.out.println ("Fecha de apertura:" + APERTURA);
        System.out.println ("Estado de la cuenta:" + estado);
    }

    public abstract void retirar (double cantidad);

    public abstract double calcularComisionMensual();
}
