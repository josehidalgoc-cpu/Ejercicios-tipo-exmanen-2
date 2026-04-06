import com.examen.modelos.Nodo;
import com.examen.soluciones.CalculadoraExamen;
import java.util.*;

public class App {
    public static void main(String[] args) {
        CalculadoraExamen calc = new CalculadoraExamen();


        // EJERCICIO 9: Construir BST Equilibrado
        System.out.println("\n1. ÁRBOL BST EQUILIBRADO (Desde arreglo ordenado)");
        int[] datos = {1, 2, 4, 5, 6, 7, 8, 9};
        Nodo raizBST = calc.construirBSTEquilibrado(datos, 0, datos.length - 1);

        System.out.println("Estructura generada (Raíz al centro):");
        imprimirArbol(raizBST, "", true);



        // EJERCICIO 1: Árbol Espejo
        System.out.println("\n2. ÁRBOL ESPEJO (Inversión del anterior)");
        Nodo espejo = calc.obtenerEspejo(raizBST);

        System.out.println("Estructura invertida (Derecha <-> Izquierda):");
        imprimirArbol(espejo, "", true);



        // EJERCICIO 3: Validación de BST
        System.out.println("\n3. VALIDACIÓN DE REGLAS BST");
        boolean esValido = calc.esBST(raizBST, null, null);

        System.out.println(" > ¿El árbol equilibrado cumple el orden? " + (esValido ? "SÍ (Correcto)" : "NO"));
        
        Nodo invalido = new Nodo(10); 
        invalido.izquierdo = new Nodo(20);

        System.out.println(" > ¿Se detectó el error en el árbol inválido? " + (!calc.esBST(invalido, null, null) ? "SÍ (Detectado)" : "NO"));


        
        // EJERCICIO 13: Grafo Fuertemente Conexo
        System.out.println("\n4. ANÁLISIS DE GRAFOS DIRIGIDOS");
        List<List<Integer>> gConexo = Arrays.asList(Arrays.asList(1), Arrays.asList(2), Arrays.asList(0));

        System.out.println(" > Grafo Circular (0-1-2): " + (calc.esFuertementeConexo(3, gConexo) ? "FUERTEMENTE CONEXO" : "NO CONEXO"));
        
        List<List<Integer>> gNoConexo = Arrays.asList(Arrays.asList(1), new ArrayList<>());

        System.out.println(" > Grafo de una vía (0->1): " + (calc.esFuertementeConexo(2, gNoConexo) ? "FUERTEMENTE CONEXO" : "NO CONEXO"));

    }

    
    // Método para dibujar el árbol en consola
    
    public static void imprimirArbol(Nodo nodo, String prefijo, boolean esIzquierdo) {
        if (nodo != null) {
            System.out.println(prefijo + (esIzquierdo ? "├── " : "└── ") + nodo.valor);

            imprimirArbol(nodo.izquierdo, prefijo + (esIzquierdo ? "│   " : "    "), true);
            imprimirArbol(nodo.derecho, prefijo + (esIzquierdo ? "│   " : "    "), false);
        }
    }
}