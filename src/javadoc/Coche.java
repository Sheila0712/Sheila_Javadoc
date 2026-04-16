package javadoc;

/**
 * Representa un coche o varios con su información básica omo marca, modelo,
 * tipo de combustible y kilometraje. Permite saber que conduce el coche y
 * mostrar sus datos.
 *
 * @author Sheila
 * @version 1.0
 * @since 2026
 */
public class Coche {
    private String marca;
    private String modelo;
    private int numRuedas;
    private String tipoCombustible;
    private int numPuertas;
    private int kmRecorridos;
    private int combustibleRestante;

    /**
     * Constructor por defecto. Inicializa el coche con los valores estándar que tiene
    */
    public Coche(){
        combustibleRestante = 100;
        tipoCombustible = "ninguno";
        numPuertas = 5;
        numRuedas = 4;
    }

    /**
     * Constructor que permite crear un coche con los valores personalizados.
     * @param marcaInicial Marca del coche
     * @param modeloInicial Modelo del coche
     * @param tipoCombustibleInicial Tipo de combustible
     * @param numPuertasInicial Número de puertas que tiene el coche
     */

    public Coche(String marcaInicial,
                 String modeloInicial,
                 String tipoCombustibleInicial,
                 int numPuertasInicial){
        marca = marcaInicial;
        modelo = modeloInicial;
        tipoCombustible = tipoCombustibleInicial;
        numPuertas = numPuertasInicial;
        combustibleRestante = 100;
        numRuedas = 4;
    }

    /**
     * Simula la acción de conducir el coche. Reduce el combustible
     * según el tipo de combustible y aumenta los kilómetros recorridos.
     */
    public void conducir(){
        System.out.println("BRUUUMMM");
        if(tipoCombustible.equalsIgnoreCase("diesel")){
            combustibleRestante--;
        }else if(tipoCombustible.equalsIgnoreCase("gasolina")) {
            combustibleRestante -= 5;
        }else{
            combustibleRestante -= 20;
        }
        kmRecorridos += 5;
    }

    /**
     * Muestra por pantalla toda la información del coche
     *
     * @deprecated Usa getInfo() en su lugar para que devuelva la información esencial
     */
    @Deprecated
    public void imprimirCoche(){

        System.out.println("*** DATOS DEL COCHE ***");
        System.out.println("\t Marca = " + marca);
        System.out.println("\t Modelo = " + modelo);
        System.out.println("\t Numero ruedas = " + numRuedas);
        System.out.println("\t Numero puertas = " + numPuertas);
        System.out.println("\t Combustible restante = " + combustibleRestante);
        System.out.println("\t Tipo de combustible = " + tipoCombustible);
        System.out.println("\t KM recorridos = " + kmRecorridos);

    }

    /**
     * Devuelve un texto con la información esencial del coche
     *
     * @return Información del coche en una línea
     */
    public String getInfo(){
        return "Marca: " + marca +
                " | Modelo: " + modelo +
                " | Combustible: " + combustibleRestante
                + " | Km recorridos: " + kmRecorridos;
    }

    /**
     * Obtiene el valor del atributo marca
     * @return Devuelve la marca
     */
    public String getMarca(){
        return marca;
    }

    /**
     * Asigna un nuevo valor a la marca
     * @param nuevaMarca El valor de marca que se va a asignar
     */
    public void setMarca(String nuevaMarca){
        marca = nuevaMarca;
    }

    /**
     * Obtiene el valor del atributo KmRecorridos
     * @return Devuelve los Km Recorridos que el coche haya hecho
     */
    public int getKmRecorridos(){
        return kmRecorridos;
    }

    /**
     * Obtiene el valor del atributo Modelo
     * @return Devuelve el modelo del coche
     */
    public String getModelo(){
        return modelo;
    }

    /**
     * Asigna un nuevo valor al modelo del coche
     * @param nuevoModelo El valor del modelo que se va a asignar
     */
    public void setModelo(String nuevoModelo){
        modelo = nuevoModelo;
    }

    /**
     * Obtiene el valor del atributo NumRuedas
     * @return Devuelve los números de Ruedas que tiene el coche
     */
    public int getNumRuedas(){
        return numRuedas;
    }

    /**
     * Obtiene el valor del atributo TipoCombustible
     * @return Devuelve el tipo de combustible que usa
     */
    public String getTipoCombustible(){
        return tipoCombustible;
    }

    /**
     * Obtiene el valor del atributo NumPuertas
     * @return Devuelve los numeros de las puertas
     */
    public int getNumPuertas(){
        return numPuertas;
    }

    /**
     * Obtiene el valor del atributo CombustibleRestante
     * @return Devuelve el combustible que le queda al coche
     */
    public int getCombustibleRestante(){
        return combustibleRestante;
    }
}
