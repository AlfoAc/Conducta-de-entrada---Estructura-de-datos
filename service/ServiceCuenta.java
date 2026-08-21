package service;

import java.util.ArrayList;
import java.util.List;
import model.Cuenta;

public class ServiceCuenta implements IServiceCuenta {

    private List<Cuenta> cuentas = new ArrayList<>();

    @Override
    public List<Cuenta> listarCuentas() {
        return cuentas;
    }

    @Override
    public Cuenta obtenerDatosCuenta(String numeroCuenta) {
        for (Cuenta cuenta : cuentas) {
            if (cuenta.getNumeroCuenta().equalsIgnoreCase(numeroCuenta)) {
                return cuenta;
            }
        }
        return null;
    }

    @Override
    public void crearCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }
}
