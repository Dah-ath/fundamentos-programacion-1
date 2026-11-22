import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in);
        //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("CALIFICACIONES DE ALUMNOS:");
        System.out.println();
        int[] calificaciones=capturarCalificaciones(teclado);
        mostrarCalificaciones(calificaciones);
        int alumnosAprobados=contaAprob(calificaciones);
        int alumnosReprobados=contaRepro(calificaciones);
        System.out.println();
        System.out.println("La cantidad de alumnos aprobados son de: "+alumnosAprobados);
        System.out.println("La cantidad de alumnos reprobados que cursaran recuperacion son de: "+alumnosReprobados);
    }
    static int[] capturarCalificaciones(Scanner teclado) {
        int[] calificaciones = new int[10];
        for (int i=0; i<10; i++) {
            System.out.print("Ingresa la calificacion del alumno "+(i+1)+": ");
            calificaciones[i]=teclado.nextInt();
            while (calificaciones[i] <0 || calificaciones[i]>100) {
                System.out.println("¡La calificacion es invalida!");
                System.out.print("Ingresa de forma correcta la calificacion del alumno "+(i+1)+": ");
                calificaciones[i]=teclado.nextInt();
            }
        }
        return calificaciones;
    }
    static void mostrarCalificaciones(int[] calificaciones) {
        System.out.println();
        System.out.println("Las calificaciones han sido subidas a SISA: ");
        for (int i=0; i<10; i++) {
            System.out.println("El alumno "+(i+1)+" tiene "+calificaciones[i]+" de calificacion.");
        }
    }
    static int contaAprob(int[] calificaciones) {
        int aprobados=0;
        for (int i=0; i<10; i++) {
            if (calificaciones[i] >=70) {
                aprobados++;
            }
        }
        return aprobados;
    }
    static int contaRepro(int[] calificaciones) {
        int reprobados=0;
        for (int i=0; i<10; i++) {
            if (calificaciones[i] < 70) {
                reprobados++;
            }
        }
        return reprobados;
    }
}