import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Angel Dahir Hernandez Atilano 1B-DSM
        Scanner teclado=new Scanner(System.in);
        System.out.println("CENTRO DE PAQUETERIA");
        System.out.println();
        int peso=0;
        int tipoEnvio;
        int total;
        int conta=0;

        System.out.println("Dame el peso del paquete:");
        peso=teclado.nextInt();

        while (peso!=0){
            conta=conta+peso;

            System.out.print("Ingresa el tipo de envio: ");
            tipoEnvio= teclado.nextInt();
            System.out.println("1. Local");
            System.out.println("2. Nacional");
            System.out.println("3. Express");
            System.out.println("4. Salir");

            do {

                switch (tipoEnvio){
                    case 1:
                        total=50+8*peso;
                        if(peso>12){
                            System.out.println("El total a pagar con el envio Local es: "+total);
                        }else {
                            System.out.println("Paquete rechazado");
                        }

                        break;
                    case 2:
                        total=50+12*peso;
                        if(peso>20){
                            System.out.println("El total a pagar con el envio Local es: "+total);
                        }else {
                            System.out.println("Paquete rechazado");
                        }
                        break;
                    case 3:
                        total=80+20*peso;
                        if(peso>5){
                            System.out.println("El total a pagar con el envio Local es: "+total);
                        }else {
                            System.out.println("Paquete rechazado");
                        }
                        break;
                    default:
                        System.out.println("Salir del programa!");
                }
            }while (tipoEnvio!=0);
            System.out.print("Ingresa el peso del paquete en kg: ");
            peso= teclado.nextInt();
        }


        System.out.println("Resumen final:");
        System.out.println("Mostrar totales:"+total);
        System.out.println("El total de rechazados es: "+conta);

    }
}