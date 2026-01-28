import java.util.Scanner;

public class Taller3Nutrientes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double gramos;
        int tipo;
        double calorias;

        //  Ingreso de datos
        System.out.print("Ingrese la cantidad consumida en gramos: ");
        gramos = sc.nextDouble();

        System.out.println("Seleccione el grupo nutricional:");
        System.out.println("1. Caloría");
        System.out.println("2. Proteína");
        System.out.println("3. Grasa");
        System.out.println("4. Carbohidrato");
        System.out.print("Opción: ");
        tipo = sc.nextInt();

        // Definir calculo de calorias 
        if (tipo == 1) {
            calorias = gramos;
        } else if (tipo == 2) {
            calorias = gramos * 4;
        } else if (tipo == 3) {
            calorias = gramos * 9;
        } else if (tipo == 4) {
            calorias = gramos * 4;
        } else {
            System.out.println("Opción inválida.");
            sc.close();
            return;
        }

        // Mostrar resultado
        System.out.println("\nTotal de calorías consumidas: " + calorias + " kcal");

        // Evaluación nutricional
        if (calorias <= 700) {
            System.out.println("Valor nutricional ACEPTABLE.");
        } else {
            System.out.println("Valor nutricional NO ACEPTABLE.");
        }

        sc.close();
    }
}

