import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in);
        // ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("SIMULADOR DE CARGA DE BATERIA");
        System.out.println();
        int porcentaje;
        int continuar;
        do {
            System.out.print("Ingresa el porcentaje inicial de bateria: ");
            porcentaje=teclado.nextInt();
            if (porcentaje>=0 && porcentaje<=100) {
                int minutos=calcularMinutos(porcentaje);
                System.out.println("Los minutos necesarios para completar la carga de la bateria es: "+minutos);
            } else {
                System.out.println("El porcentaje debe estar entre 0 y 100!");
            }
            System.out.print("Deseas realizar otra simulacion? ");
            continuar=teclado.nextInt();
        } while (continuar==1);
        System.out.println("Carga completada!!");
    }
    static int calcularMinutos(int porcentaje) {
        int minutos=0;
        while (porcentaje<100) {
            porcentaje=porcentaje+8;
            if (porcentaje>100) {
                porcentaje=100;
            }
            minutos++;
        }
        return minutos;
    }
}