public class Paypal extends Pago {
     public Paypal(String nombre, int numeroCuenta) {
        super(nombre, numeroCuenta);
    }

     @Override
    public double metodoPago(double valor){
        return saldoActual + valor;
    }
}
