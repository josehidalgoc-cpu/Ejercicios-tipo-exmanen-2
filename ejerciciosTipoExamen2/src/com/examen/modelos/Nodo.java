package com.examen.modelos;

public class Nodo {
    public int valor;
    public Nodo izquierdo, derecho;

    public Nodo(int item) {
        valor = item;
        izquierdo = derecho = null;
    }
}