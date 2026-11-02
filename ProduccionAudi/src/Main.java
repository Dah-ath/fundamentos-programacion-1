import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);
        //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("CENTRO DE PRODUCCION AUDIOVISUAL");
        System.out.println();
        double tarifaPorHr;
        int cantiHorasUso;
        System.out.print("Ingresa la tarifa de alquiler por hora: ");
        tarifaPorHr=teclado.nextDouble();
        if (tarifaPorHr>0){
            System.out.print("Ingresa la cantidad de horas de uso: ");
            cantiHorasUso=teclado.nextInt();
            if (cantiHorasUso>0){
                double total=calcularRenta(tarifaPorHr, cantiHorasUso);
                mostrarComprobante(total);
            }else {
                System.out.println("Las horas deben ser mayores que 0!");
            }
        }else {
            System.out.println("La tarifa debe ser mayor que 0!");
        }
    }

    static double calcularRenta (double tarifaPorHr, int cantiHorasUso){
        return tarifaPorHr*cantiHorasUso;
    }

    static void mostrarComprobante (double total){
        System.out.println("El total a pagar es: "+total);
    }
}