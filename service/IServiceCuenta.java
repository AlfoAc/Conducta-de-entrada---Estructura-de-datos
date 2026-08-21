package service;

import java.util.List;
import model.Cuenta;

public interface IServiceCuenta {

    // Listar todas las cuentas
    List<Cuenta> listarCuentas();

    // Obtener Datos de la cuenta (recibe un numero de cuenta y retorna la cuenta)
    Cuenta obtenerDatosCuenta(String numeroCuenta);

    // Crear cuenta
    void crearCuenta(Cuenta cuenta);
}
