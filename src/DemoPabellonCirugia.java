import java.util.Scanner;

public class DemoPabellonCirugia {

    private PabellonCirugia[] lista;

    public DemoPabellonCirugia() {
        lista = new PabellonCirugia[6];
    }

    public void procesa() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido");
        for (int i = 0; i < lista.length; i++) {

            System.out.println("Pabellon " + (i + 1));
            System.out.println("ingrese los datos");

            System.out.print("Numero identificador del pabellon: ");
            int numero = sc.nextInt();
            sc.nextLine();

            System.out.print("Especialidad: ");
            String especialidad = sc.nextLine();

            lista[i] = new PabellonCirugia(numero, especialidad);
        }


        for (int i = 0; i < lista.length; i++) {
            if (i % 2 == 0) {
                lista[i].setEstado(Estado.OCUPADO);
            }
        }


        System.out.println("\nListado:");
        for (int i = 0; i < lista.length; i++) {
            System.out.println("Posicion " + i + ": " + lista[i]);
        }


        System.out.println("\nPabellones iguales:");
        boolean hay = false;

        for (int i = 0; i < lista.length; i++) {
            for (int j = i + 1; j < lista.length; j++) {

                if (lista[i].equals(lista[j])) {
                    System.out.println("Iguales en posiciones: " + i + " y " + j);
                    hay = true;
                }
            }
        }

        if (!hay) {
            System.out.println("No hay iguales.");
        }
    }

    public static void main(String[] args) {
        new DemoPabellonCirugia().procesa();
    }
}