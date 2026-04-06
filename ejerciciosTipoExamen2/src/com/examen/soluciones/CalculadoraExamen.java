package com.examen.soluciones;

import com.examen.modelos.Nodo;
import java.util.*;

public class CalculadoraExamen {

    // Ejercicio 1: Crear Árbol Espejo
    public Nodo obtenerEspejo(Nodo raiz) {
        if (raiz == null) return null;

        Nodo nuevo = new Nodo(raiz.valor);
        nuevo.izquierdo = obtenerEspejo(raiz.derecho);
        nuevo.derecho = obtenerEspejo(raiz.izquierdo);

        return nuevo;
    }

    // Ejercicio 3: Comprobar si es Árbol de Búsqueda (BST)
    public boolean esBST(Nodo raiz, Integer min, Integer max) {
        if (raiz == null) return true;
        if ((min != null && raiz.valor <= min) || (max != null && raiz.valor >= max)) return false;

        return esBST(raiz.izquierdo, min, raiz.valor) && esBST(raiz.derecho, raiz.valor, max);
    }

    // Ejercicio 9: Construir BST Equilibrado desde Arreglo Ordenado
    public Nodo construirBSTEquilibrado(int[] datos, int inicio, int fin) {
        if (inicio > fin) return null;
        int medio = (inicio + fin) / 2;

        Nodo nodo = new Nodo(datos[medio]);
        nodo.izquierdo = construirBSTEquilibrado(datos, inicio, medio - 1);
        nodo.derecho = construirBSTEquilibrado(datos, medio + 1, fin);

        return nodo;
    }

    // Ejercicio 13: Verificar si el Grafo es Fuertemente Conexo
    public boolean esFuertementeConexo(int n, List<List<Integer>> adj) {
        
        boolean[] visitado = new boolean[n];
        dfs(0, adj, visitado);
        for (boolean v : visitado) if (!v) return false;

        
        List<List<Integer>> inv = new ArrayList<>();
        for (int i = 0; i < n; i++) inv.add(new ArrayList<>());
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) inv.get(v).add(u);
        }

        Arrays.fill(visitado, false);
        dfs(0, inv, visitado);
        for (boolean v : visitado) if (!v) return false;

        return true;
    }

    private void dfs(int u, List<List<Integer>> adj, boolean[] visitado) {
        visitado[u] = true;
        for (int v : adj.get(u)) if (!visitado[v]) dfs(v, adj, visitado);
    }
}