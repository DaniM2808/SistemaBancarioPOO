package co.edu.uniquindio.model;
import java.util.ArrayList;

public class Banco {

    private String nombreBanco;
    private String id;
    private ArrayList<Cuenta> cuentas;

    public Banco(String nombreBanco, String id) {
        this.nombreBanco = nombreBanco;
        this.id = id;
        this.cuentas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public void listarCuentas() {
        for (Cuenta c : cuentas) {
            c.mostrarInformacion();
            System.out.println("-----------");
        }
    }
}




