package com.example;

public class FirstExample {

    public static void main(String[] args) {
        int unusedVariable = 42; // Variabile inutilizzata -> Issue Sonar

        int result = divide(10, 0); // Possibile divisione per zero -> Bug Sonar
        System.out.println("Risultato: " + result);
    }

    public static int divide(int a, int b) {
        return a / b; // Nessun controllo sul denominatore -> Vulnerabilità
    }
}
