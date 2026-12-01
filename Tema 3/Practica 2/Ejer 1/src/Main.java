import javax.print.attribute.standard.NumberUp;
import java.security.PublicKey;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static ArrayList<Double> NumerosReales;
    public static void main(String[] args) {

        NumerosReales = new ArrayList();
        String respuesta = "";
        Scanner sc = new Scanner(System.in);
        double numeroelegido;
        String opcion = "";


        do {
            System.out.println("Introduce un numero REAL");
            numeroelegido = sc.nextDouble();
            sc.nextLine();
            NumerosReales.add(numeroelegido);
            System.out.println("Quieres seguir metiendo datos? (S/N)");
            respuesta = sc.nextLine().toUpperCase();

        } while (!respuesta.equals("N") );

        do {

            System.out.println("ELIGE UNA OPCION: ");
            System.out.println("A) Visualizar el valor maximo y el mınimo");
            System.out.println("B) Solicita un numero.");
            System.out.println("C) Solicita un numero para borrarlo");
            System.out.println("D) Convertir ArrayList en Array");
            System.out.println("E) Mostrar elementos");
            System.out.println("F) Insertar elemento al final");
            System.out.println("G) Insertar elemento con tu posicion");
            System.out.println("H) Borrar Elemento con tu posicion");
            System.out.println("I) Calcular suma y la media aritmetica de los valores");
            System.out.println("J) FIN");
            opcion = sc.nextLine().toUpperCase();

            switch (opcion) {
                 case "A" -> VisualizarValores();
                 case "B" -> Solicitarnumero();
                 case "C" -> SolicitarBorrado();
                 case "D" -> ConvertirArrayList();
                 case "E" -> MostrarElementos();
                 case "F" -> NumerosReales.add(InsertarElemento());
                 case "G" -> NumerosReales.add(Posicion(), InsertarElemento());
                 case "H" -> NumerosReales.remove(PosicionE());
                 case "I" -> CalcularSumaymedia();
                 case "J"-> System.out.println("Finalizando programa.");
            }
        } while (!opcion.equals("J"));

    }

    public static void VisualizarValores() {

        System.out.println("==== MAXIMO ====");
        System.out.println(Collections.max(NumerosReales));
        System.out.println("==== MINIMO ====");
        System.out.println(Collections.min(NumerosReales));


    }

    public static void Solicitarnumero() {

        Scanner sc = new Scanner(System.in);
        Double numerosolicitado;
        System.out.println("Escribe el numero que quieres buscar: ");
        numerosolicitado = sc.nextDouble();

        if (NumerosReales.contains(numerosolicitado))
            System.out.println("El numero " + numerosolicitado + " se encuentra en la lista");
        else
            System.out.println("El numero " + numerosolicitado + "  NO se encuentra en la lista");
    }

    public static void SolicitarBorrado() {

        Scanner sc = new Scanner(System.in);
        Double numerosolicitado;
        System.out.println("Escribe el numero que quieres borrar: ");
        numerosolicitado = sc.nextDouble();

        if (NumerosReales.contains(numerosolicitado)) {
            NumerosReales.remove(numerosolicitado);
            System.out.println("El numero " + numerosolicitado + " se ha borrado de la lista");
        } else {
            System.out.println("El numero " + numerosolicitado + "  NO se encuentra en la lista");
        }

    }

    public static void ConvertirArrayList() {

        Double [] Arrayconvertido = NumerosReales.toArray(new Double[0]);

            System.out.println("== DATOS TRANSFERIDOS ==");
        for (Double numero: Arrayconvertido )
            System.out.println(numero);
    }

    public static void MostrarElementos() {

       if (NumerosReales.isEmpty()){
           System.out.println("La lista esta vacia");
       } else {
           System.out.println("== ELEMENTOS ==");
           for (Double lista: NumerosReales )
           System.out.println(lista);
       }
    }

    public static Double InsertarElemento() {

        Scanner sc = new Scanner(System.in);
        Double nuevo;

        System.out.println("Introduce un Nuevo numero REAl a la lista");
        nuevo = sc.nextDouble();
        sc.nextLine();

      return nuevo;
    }

    public static int Posicion() {
        Scanner sc = new Scanner(System.in);
        int posicionNum;


        System.out.println("Introduce la posicion donde quieres el elemento (0 - " + NumerosReales.size() + ")");
        posicionNum = sc.nextInt();

        return posicionNum;
    }

    public static int PosicionE() {
        Scanner sc = new Scanner(System.in);
        int posicionNum;


        System.out.println("Introduce la posicion donde quieres eliminar el  elemento (0 - " + NumerosReales.size() + ")");
        posicionNum = sc.nextInt();

        return posicionNum;
    }

    public static void CalcularSumaymedia() {

        double suma;
        double media;

        suma = NumerosReales.stream().mapToDouble(Double::doubleValue).sum();
        media = suma / NumerosReales.size();

        System.out.println("== SUMA ==");
        System.out.println(suma);
        System.out.println("== MEDIA ARITMETICA ==");
        System.out.println(media);
    }

}
