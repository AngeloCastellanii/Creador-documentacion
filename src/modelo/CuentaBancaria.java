package modelo;

import anotaciones.DocAtributo;
import anotaciones.DocClase;
import anotaciones.DocMetodo;

@DocClase(
    nombre = "CuentaBancaria",
    descripcion = "Representa una cuenta bancaria simple con operaciones de deposito y retiro.",
    autor = "Angelo Castellani",
    version = "1.0",
    esSubclase = false
)
public class CuentaBancaria {

    @DocAtributo(
        tipo = "String",
        descripcion = "Nombre completo del titular de la cuenta.",
        modificadores = {"private"}
    )
    private String titular;

    @DocAtributo(
        tipo = "String",
        descripcion = "Identificador unico de la cuenta.",
        modificadores = {"private", "final"}
    )
    private final String numeroCuenta;

    @DocAtributo(
        tipo = "double",
        descripcion = "Saldo disponible en la cuenta.",
        modificadores = {"private"}
    )
    private double saldo;

    @DocMetodo(
        descripcion = "Crea una nueva cuenta con un saldo inicial.",
        parametros = {"String titular", "String numeroCuenta", "double saldoInicial"},
        modificadores = {"public"},
        esConstructor = true
    )
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    @DocMetodo(
        descripcion = "Aumenta el saldo de la cuenta con el monto indicado.",
        parametros = {"double monto"},
        tipoRetorno = "void",
        modificadores = {"public"}
    )
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser mayor que cero.");
        }
        saldo += monto;
    }

    @DocMetodo(
        descripcion = "Descuenta un monto del saldo si hay fondos suficientes.",
        parametros = {"double monto"},
        tipoRetorno = "void",
        modificadores = {"public"}
    )
    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser mayor que cero.");
        }
        if (monto > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes para completar el retiro.");
        }
        saldo -= monto;
    }

    @DocMetodo(
        descripcion = "Obtiene el saldo actual de la cuenta.",
        tipoRetorno = "double",
        modificadores = {"public"},
        esGetterOSetter = true
    )
    public double getSaldo() {
        return saldo;
    }

    @DocMetodo(
        descripcion = "Actualiza el nombre del titular de la cuenta.",
        parametros = {"String titular"},
        tipoRetorno = "void",
        modificadores = {"public"},
        esGetterOSetter = true
    )
    public void setTitular(String titular) {
        this.titular = titular;
    }

    @DocMetodo(
        descripcion = "Devuelve una representacion textual de la cuenta.",
        tipoRetorno = "String",
        modificadores = {"public"},
        esSobreescrito = true
    )
    @Override
    public String toString() {
        return "CuentaBancaria{" +
            "titular='" + titular + '\'' +
            ", numeroCuenta='" + numeroCuenta + '\'' +
            ", saldo=" + saldo +
            '}';
    }
}
