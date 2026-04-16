package javadoc;

/**
 * Clase con el método principal (main) para probar la clase Coche
 * Crea varios coches y muestra la información básica
 *
 * @author Sheila
 * @version 1.0
 * @since 2026
 */
public class ProgramaCoches {

    /**
     * Método principal del programa
     * @param args Argumentos del main (no se usan.)
     */
    public static void main(String[] args) {

        //String[] palabras = new String[5];
        Coche[] coches = new Coche[5];

        Coche coche1 = new Coche("Seat", "Leon", "Diesel", 5);
        Coche coche2 = new Coche("Seat", "Ibiza", "Gasolina", 5);
        Coche coche3 = new Coche("Tesla", "V5", "Hibrido", 5);
        Coche coche4 = new Coche("Alfa Romeo", "Polaris", "Gasolina", 5);
        Coche coche5 = new Coche("Volkswagen", "Polo", "Diesel", 5);

        coches[0] = coche1;
        coches[1] = coche2;
        coches[2] = coche3;
        coches[3] = coche4;
        coches[4] = coche5;

        //Muestra todas las marcas de mi catálogo de coches y lo pone a conducir
        for (int cont = 0; cont < coches.length; cont++) {
            Coche unCoche = coches[cont];

            System.out.println("Marca: " +  unCoche.getMarca());
            unCoche.conducir();
        }

        //Te muestra las marcas de los coches y su información
        for (int cont = 0; cont < coches.length; cont++) {
            Coche unCoche = coches[cont];

            System.out.println("Marca: " +  unCoche.getMarca());
            unCoche.imprimirCoche();
        }
    }
}
