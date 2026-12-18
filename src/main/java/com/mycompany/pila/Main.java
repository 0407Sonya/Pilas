/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pila;


import java.util.EmptyStackException;

/**
 * Clase de prueba para validar el comportamiento LIFO de {@link Pila}.
 *
 * @author Sonia Garcia Hernandez
 */
public class Main {

    public static void main(String[] args) {
        Pila pila = new Pila();

        System.out.println("=== PRUEBAS DE PILA (LIFO) ===");
        System.out.println("¿Está vacía al inicio?: " + pila.estaVacia());

        // Caso borde: peek y pop en pila vacía
        try {
            pila.peek();
        } catch (EmptyStackException ex) {
            System.out.println("peek() en pila vacía controlado correctamente.");
        }

        try {
            pila.pop();
        } catch (EmptyStackException ex) {
            System.out.println("pop() en pila vacía controlado correctamente.");
        }

        // Apilar elementos (push)
        int[] valores = {10, 25, 40, 55};
        for (int valor : valores) {
            pila.push(valor);
            System.out.print("push(" + valor + ") -> ");
            pila.imprimir();
        }

        // Consultar cima (peek / cima)
        System.out.println("Cima actual (peek): " + pila.peek());
        System.out.println("Cima actual (cima): " + pila.cima());

        // Desapilar elementos (pop)
        while (!pila.estaVacia()) {
            int retirado = pila.pop();
            System.out.print("pop() = " + retirado + " -> ");
            pila.imprimir();
        }

        System.out.println("¿Está vacía al final?: " + pila.estaVacia());
    }
}
