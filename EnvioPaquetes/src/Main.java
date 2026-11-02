
public class Main {
    public static void main(String[] args) {
        System.out.println("EMPRESA DE MENSAJERIA");
        System.out.println();
        mostrarEtiqueta(1, "Londres", 15.30);
        System.out.println();
        mostrarEtiqueta(2, "Portugal", 33.12);
    }
    //ANGEL DAHIR HERNANDEZ ATILANO 1B-DSM
    static void mostrarEtiqueta(int guia, String CiudadDestino, double PesoPaquete){
        System.out.println("El numero de guia es: "+guia);
        System.out.println("La ciudad de destino es: "+CiudadDestino);
        System.out.println("El peso del paquete en kg es de: "+PesoPaquete);
    }
}