public class Main {
    public static void main(String[] args) {
        //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("LA CURVA, ACTUALIZACION DE CALIFICACIONES:");
        System.out.println();
        int[] calificaciones= {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};
        mostrarOriginal(calificaciones);
        aplicarCurva(calificaciones);
        mostrarModificado(calificaciones);
        int alumnosAprobados=contarAprobados(calificaciones);
        System.out.println("La cantidad de alumnos aprobados son: "+alumnosAprobados);
    }
    static void mostrarOriginal(int[] calificaciones) {
        System.out.println("CALIFICACIONES ORIGINALES SIN PUNTOS EXTRAS DADOS POR EL PROFESOR:");
        for (int i=0; i<10; i++) {
            System.out.println("Alumno "+(i+1)+": "+calificaciones[i]);
        }
    }
    static void aplicarCurva(int[] calificaciones) {
        for (int i=0; i<10; i++) {
            calificaciones[i]=calificaciones[i]+5;
            if (calificaciones[i]>100) {
                calificaciones[i]=100;
            }
        }
    }
    static void mostrarModificado(int[] calificaciones) {
        System.out.println();
        System.out.println("CALIFICACIONES ACTUALIZADAS Y CON LOS PUNTOS EXTRAS +5:");
        for (int i=0; i<10; i++) {
            System.out.println("Alumno "+(i+1)+": "+calificaciones[i]);
        }
    }
    static int contarAprobados(int[] calificaciones) {
        int aprobados=0;
        for (int i=0; i<10; i++) {
            if (calificaciones[i]>=70) {
                aprobados++;
            }
        }
        return aprobados;
    }
}