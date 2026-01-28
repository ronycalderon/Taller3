import java.util.Scanner;

public class Taller3Peliculas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Definir cantidad de películas
        System.out.print("Ingrese la cantidad de películas: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Arreglos 
        String[] titulos = new String[n];
        int[] a= new int[n];
        String[] generos = new String[n];

        // Ingreso de datos
        for (int i = 0; i < n; i++) {
            System.out.println("\nPelícula " + (i + 1));

            System.out.print("Título: ");
            titulos[i] = sc.nextLine();

            System.out.print("Año de lanzamiento: ");
            a[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Género: ");
            generos[i] = sc.nextLine();
        }

        // Definimos las variables i y j para que funcionen como "punteros" que recorren el arreglo
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {

                if (a[j] > a[j + 1]) {

                    int refA = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = refA;

                    String refTitulo = titulos[j];
                    titulos[j] = titulos[j + 1];
                    titulos[j + 1] = refTitulo;

                    String refGenero = generos[j];
                    generos[j] = generos[j + 1];
                    generos[j + 1] = refGenero;
                }
            }
        }

        // Mostrar resultados
        System.out.println("Películas ordenadas por año de lanzamiento:");
        for (int i = 0; i < n; i++) {
            System.out.println(a[i] + " - " + titulos[i] + " (" + generos[i] + ")");
        }

        sc.close();
    }
}
