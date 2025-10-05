package es.upm.recursividad;

public class PruebaSencillaRecursividad {

	
	 // Método recursivo para calcular el número total de células tras n divisiones mitóticas
    public static long contarCelulas(int divisiones) {
        // Caso base: sin divisiones, hay solo una célula
        if (divisiones == 0) {
            return 1;
        }
        // Caso recursivo: cada célula se divide en 2
        return 2 * contarCelulas(divisiones - 1);
    }

    public static void main(String[] args) {
        int divisiones = 6; // número de divisiones mitóticas
        long totalCelulas = contarCelulas(divisiones);

        System.out.println("Número total de células después de " + divisiones + " divisiones: " + totalCelulas);
    }
}
