public class Main {
    public static void main(String[] args) {
        //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
        System.out.println("AL REVES, INVERTIR EL ARREGLO:");
        System.out.println();
        int[] numeros={5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
        mostrarOriginal(numeros);
        inverArreglo(numeros);
        mostrarNuevo(numeros);
        int posicionVeinte=buscarPosiNum(numeros, 20);
        int posicionNoven=buscarPosiNum(numeros, 99);
        System.out.println();
        System.out.println();
        System.out.println("El numero 20 quedo en la posicion: "+posicionVeinte);
        System.out.println("El numero 99 no esta en el arreglo: "+posicionNoven);
    }
    static void mostrarOriginal(int[] numeros) {
        System.out.println("ARREGLO ORIGINAL SIN SU INVERSA:");
        for (int i=0; i<10; i++) {
            System.out.print(numeros[i]+"  ");
        }
    }
    static void inverArreglo(int[] numeros) {
        int numInver;
        for (int i=0; i<10/2; i++) {
            numInver=numeros[i];
            numeros[i]=numeros[9-i];
            numeros[9-i]=numInver;
        }
    }
    static void mostrarNuevo(int[] numeros) {
        System.out.println();
        System.out.println("EL ARREGLO HA SIDO INVERTIDO:");
        for (int i=0; i<10; i++) {
            System.out.print(numeros[i]+"  ");
        }
    }
    static int buscarPosiNum(int[] numeros, int numero) {
        for (int i=0; i<10; i++) {
            if (numeros[i] == numero) {
                return i+1;
            }
        }
        return -1;
    }
}