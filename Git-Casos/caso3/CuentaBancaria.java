import java.util.Scanner;
public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial >= 0 ? saldoInicial : 0.0;
    }
    public synchronized void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser mayor que 0.");
        }
        saldo += monto;
    }
    public synchronized boolean retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser mayor que 0.");
        }
        if (monto > saldo) {
            return false;
        }
        saldo -= monto;
        return true;
    }
    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\\' +
                ", numeroCuenta='" + numeroCuenta + '\\' +
                ", saldo=" + saldo + '}';
    }
}
