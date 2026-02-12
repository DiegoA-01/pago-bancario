import java.util.Scanner;

public class Procesos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double valor = 120000;
        Pago pago = null;
        int opcion;

        do {
            System.out.println("Ingrese una opcion de regarga: \n 1.Tarjeta. \n 2.Paypal. \n 3.Transferencia. \n 4.Salir.");
            opcion = scanner.nextInt();
            if (opcion >= 1 && opcion <=3) {
                System.out.println("Ingrese el valor: ");
                valor = scanner.nextDouble();

                switch (opcion) {
                    case 1:
                         pago = new Tarjeta("Diego ", 1223444);
                         break;
                    case 2:
                         pago = new Paypal("Jorge ", 12345);
                         break;
                    case 3: 
                        pago = new Transferencia("Martin ", 1234444 );
                        break;
                }
                System.out.println("Nombre: " + pago.getNombre());
                System.out.println("Numero de cuenta: " + pago.getNumeroCuenta());
                double resultado = pago.metodoPago(valor);
                pago.mostrarResultado(resultado);
            }
        }while (opcion != 4);
    }
}
