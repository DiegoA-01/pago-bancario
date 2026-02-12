public class Transferencia extends Pago{
    public Transferencia(String nombre, int numeroCuenta) {
        super(nombre, numeroCuenta);
    }
    @Override
    public double metodoPago(double valor){
        return saldoActual + valor;
    }
}
