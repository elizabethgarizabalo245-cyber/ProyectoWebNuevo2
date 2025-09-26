package com.prueba;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombre = "";
        boolean valido = false;

        while (!valido) {
            System.out.print("Por favor, ingresa tu nombre: ");
            nombre = scanner.nextLine();

            if (nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                valido = true;
            } else {
                System.out.println("Error: El nombre solo debe contener letras. Intenta de nuevo.");
            }
        }

        System.out.println("Hola " + nombre + "!");
        scanner.close();
    }
}
