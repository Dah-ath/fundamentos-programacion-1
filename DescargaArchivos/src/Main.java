import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);
        //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("DESCARGAS DE ARCHIVOS");
        System.out.println();
        double tama;
        double velocidad;
        System.out.print("Ingresa el tamaño del archivo en MB: ");
        tama=teclado.nextDouble();
        if (tama>=0){
            System.out.print("Ingresa la velocidad de descarga en MB por segundo: ");
            velocidad=teclado.nextDouble();
            if (velocidad>0){
                double tiempo=calcularTiempo(tama, velocidad);
                System.out.println("El tiempo estimado de descarga en segundos es de: "+tiempo);
            }else {
                System.out.println("La velocidad debe ser mayor que 0!");
            }
        }else {
            System.out.println("El tamaño de descarga no puede ser negativo!");
        }
    }
    static double calcularTiempo (double tama, double velocidad){
        return tama/velocidad;
    }
}