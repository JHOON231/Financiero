package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {
    private int ultimoCodigo;

    public Banco() {
        this.ultimoCodigo = 1000;
    }

    public int getUltimoCodigo() {
        return ultimoCodigo;
    }

    public void setUltimoCodigo(int ultimoCodigo) {
        this.ultimoCodigo = ultimoCodigo;
    }

    public Cuenta crearCuenta(Cliente cliente) {
        String codigoStr = ultimoCodigo + "";
        ultimoCodigo++;
        Cuenta nuevaCuenta = new Cuenta(codigoStr);
        nuevaCuenta.setPropietario(cliente);
        return nuevaCuenta;
    }

    public boolean depositar(double monto, Cuenta cuenta) {
        if (monto > 0) {
            double nuevoSaldo = cuenta.getSaldoActual() + monto;
            cuenta.setSaldoActual(nuevoSaldo);
            return true;
        }
        return false;
    }

    public boolean retirar(double monto, Cuenta cuenta) {
        if (monto > 0 && monto <= cuenta.getSaldoActual()) {
            double nuevoSaldo = cuenta.getSaldoActual() - monto;
            cuenta.setSaldoActual(nuevoSaldo);
            return true;
        }
        return false;
    }

    public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
        boolean exitoRetiro = retirar(monto, origen);
        if (exitoRetiro) {
            depositar(monto, destino);
            return true;
        }
        return false;
    }
}
