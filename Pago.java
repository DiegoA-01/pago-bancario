public abstract class Pago{
    protected String nombre;
    protected int numeroCuenta;

    public Pago(String nombre, int numeroCuenta){
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
    }

    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }



    protected double saldoActual = 1200000;
    public abstract double metodoPago(double valor);

    public void mostrarResultado(double resultado){
        System.out.println("Saldo final: " + resultado);
    }
}