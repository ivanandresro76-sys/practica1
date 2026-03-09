import java.util.Scanner;
public class parcial{
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String Nlibro = "";
        String Nautor = "";
        int precio = 0;
        int n = 0;
        System.out.println("ingrese el tamaño del arreglo");
        n = sc.nextInt();
        constructor[][] libros = llenarmatriz(Nlibro, Nautor, precio, n);
    }
    public static constructor[][] llenarmatriz(String Nlibro, String Nautor, int precio, int n) {
        constructor[][] libros = new constructor[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
            System.out.println("ingrese el nombre del libro");
            Nlibro = sc.next();
            System.out.println("ingrese el nombre del autor");
            Nautor = sc.next();
            System.out.println("ingrese el precio del libro");
            precio = sc.nextInt();
            libros[i][j] = new constructor(Nlibro, Nautor, precio, 0);
        }
    }
        ordenar(libros, n);
        return libros;
    }public static void ordenar(constructor[][] libros, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (libros[j][i].getPrecio() < libros[j + 1][i].getPrecio()) {
                    constructor temp = libros[j][i];
                    libros[j][i] = libros[j + 1][i];
                    libros[j + 1][i] = temp;
                }
            }
        }
        imprimirmatriz(libros, n);

}
    public static void imprimirmatriz(constructor[][] libros, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (libros[i][j] != null) {
                    System.out.println("Libro: " + libros[i][j].getNlibro());
                    System.out.println("Autor: " + libros[i][j].getNautor());
                    System.out.println("Precio: " + libros[i][j].getPrecio());
                }
            }
        }
    }
}
