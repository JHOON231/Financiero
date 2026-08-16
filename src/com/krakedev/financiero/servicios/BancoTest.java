package com.krakedev.financiero.servicios;

import static org.junit.Assert.*;
import org.junit.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class BancoTest {

    @Test
    public void testCrearCuenta() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("0987654321", "Jhon", "Quintero");

        Cuenta c1 = banco.crearCuenta(cliente);
        Cuenta c2 = banco.crearCuenta(cliente);

        assertEquals("1000", c1.getId());
        assertEquals("1001", c2.getId());
        assertEquals("0987654321", c1.getPropietario().getCedula());
    }

    @Test
    public void testDepositar() {
        Banco banco = new Banco();
        Cuenta cuenta = new Cuenta("1000");

        boolean exito = banco.depositar(100.0, cuenta);
        assertTrue(exito);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.01);

        boolean fallo = banco.depositar(-50.0, cuenta);
        assertFalse(fallo);
        assertEquals(100.0, cuenta.getSaldoActual(), 0.01);
    }

    @Test
    public void testRetirar() {
        Banco banco = new Banco();
        Cuenta cuenta = new Cuenta("1000");
        banco.depositar(200.0, cuenta);

        boolean exito = banco.retirar(50.0, cuenta);
        assertTrue(exito);
        assertEquals(150.0, cuenta.getSaldoActual(), 0.01);

        boolean falloExceso = banco.retirar(300.0, cuenta);
        assertFalse(falloExceso);

        boolean falloNegativo = banco.retirar(-20.0, cuenta);
        assertFalse(falloNegativo);
    }

    @Test
    public void testTransferir() {
        Banco banco = new Banco();
        Cuenta origen = new Cuenta("1000");
        Cuenta destino = new Cuenta("1001");

        banco.depositar(300.0, origen);

        boolean exito = banco.transferir(origen, destino, 100.0);
        assertTrue(exito);
        assertEquals(200.0, origen.getSaldoActual(), 0.01);
        assertEquals(100.0, destino.getSaldoActual(), 0.01);

        boolean fallo = banco.transferir(origen, destino, 500.0);
        assertFalse(fallo);
    }
}
