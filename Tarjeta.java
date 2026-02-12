public class Tarjeta extends Pago{
    public Tarjeta(String nombre, int numeroCuenta) {
        super(nombre, numeroCuenta);
    }

    @Override
    public double metodoPago(double valor){
        return saldoActual + valor;
    }
}
