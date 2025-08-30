/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea2;

import java.util.Scanner;

/**
 *
 * @author Paul Granados
 */
public class Tarea2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int op;
        String pregunta;
        Scanner lector = new Scanner(System.in);

        do {
            System.out.println("+++++++++++++++ MENÚ PRINCIPAL +++++++++++++++");
            System.out.println("1. Calculadora");
            System.out.println("2. Meses del Año");
            System.out.println("3. Descuento de un Producto");
            System.out.println("4. Geometría");
            System.out.println("5. Salir");
            System.out.println("Elige una opción: ");
            op = lector.nextInt();

            switch (op) {
                case 1: {
                    Calculadora();
                    break;
                }
                case 2: {
                    Meses();
                    break;
                }
                case 3: {
                    Descuento();
                    break;
                }
                case 4: {
                    Geometria();
                    break;
                }
                case 5: {
                    System.out.println("Bye...");
                    break;
                }
                default: {
                    System.out.println("La opción no existe");
                }
            }
            System.out.print("¿Desea volver al menú principal? (si/no): ");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void Calculadora() {
        int op;
        String pregunta;
        Scanner lector = new Scanner(System.in);

        do {
            System.out.println("+++++++++++++++ CALCULADORA +++++++++++++++");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("6. Salir");
            op = lector.nextInt();

            switch (op) {
                case 1: Suma(); break;
                case 2: Resta(); break;
                case 3: Multiplicacion(); break;
                case 4: Division(); break;
                case 6: System.out.println("Saliendo de calculadora..."); break;
                default: System.out.println("Opción inválida.");
            }
            System.out.print("¿Desea continuar en Calculadora? (si/no): ");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void Suma() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese número 1: ");
        int num1 = lector.nextInt();
        System.out.print("Ingrese número 2: ");
        int num2 = lector.nextInt();
        System.out.println("La suma es " + (num1 + num2));
    }

    public static void Resta() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese número 1: ");
        int num1 = lector.nextInt();
        System.out.print("Ingrese número 2: ");
        int num2 = lector.nextInt();
        System.out.println("La resta es " + (num1 - num2));
    }

    public static void Multiplicacion() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese número 1: ");
        int num1 = lector.nextInt();
        System.out.print("Ingrese número 2: ");
        int num2 = lector.nextInt();
        System.out.println("La multiplicación es " + (num1 * num2));
    }

    public static void Division() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese número 1: ");
        int num1 = lector.nextInt();
        System.out.print("Ingrese número 2: ");
        int num2 = lector.nextInt();
        if (num2 != 0)
            System.out.println("La división es " + (num1 / num2));
        else
            System.out.println("No se puede dividir entre cero.");
    }
  
public static void Meses() {
    String pregunta;
    Scanner lector = new Scanner(System.in);

    do {
        System.out.print("Ingrese el número del mes (1-12): ");
        int mes = lector.nextInt();
        System.out.print("Ingrese el año: ");
        int anio = lector.nextInt();

        String nombreMes = "";
        int dias = 0;

        switch (mes) {
            case 1: nombreMes = "Enero"; dias = 31; break;
            case 2: nombreMes = "Febrero"; 
                    if (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) {
                        dias = 29;
                        System.out.println(anio + " es un año bisiesto");
                    } else {
                        dias = 28;
                        System.out.println(anio + " no es un año bisiesto");
                    }
                    break;
            case 3: nombreMes = "Marzo"; dias = 31; break;
            case 4: nombreMes = "Abril"; dias = 30; break;
            case 5: nombreMes = "Mayo"; dias = 31; break;
            case 6: nombreMes = "Junio"; dias = 30; break;
            case 7: nombreMes = "Julio"; dias = 31; break;
            case 8: nombreMes = "Agosto"; dias = 31; break;
            case 9: nombreMes = "Septiembre"; dias = 30; break;
            case 10: nombreMes = "Octubre"; dias = 31; break;
            case 11: nombreMes = "Noviembre"; dias = 30; break;
            case 12: nombreMes = "Diciembre"; dias = 31; break;
            default: nombreMes = "Mes inválido"; dias = 0;
        }

        if (dias > 0)
            System.out.println(nombreMes + " tiene " + dias + " días.");
        else
            System.out.println("Mes inválido.");

        System.out.print("¿Desea continuar en Meses? (si/no): ");
        pregunta = lector.next().toUpperCase();
    } while (pregunta.equals("SI"));
}

    public static void Descuento() {
        String pregunta;
        Scanner lector = new Scanner(System.in);

        do {
            System.out.print("Ingrese el monto de la compra: Q");
            double monto = lector.nextDouble();
            double descuento = 0;

            if (monto < 500) descuento = 0;
            else if (monto <= 1000) descuento = monto * 0.05;
            else if (monto <= 7000) descuento = monto * 0.11;
            else if (monto <= 15000) descuento = monto * 0.18;
            else descuento = monto * 0.25;

            double total = monto - descuento;
            System.out.println("Descuento: Q" + descuento);
            System.out.println("Total a pagar: Q" + total);

            System.out.print("¿Desea continuar en Descuento? (si/no): ");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }


    public static void Geometria() {
        String pregunta;
        Scanner lector = new Scanner(System.in);

        do {
            System.out.print("Ingrese figura (cuadrado/rectangulo/triangulo): ");
            String figura = lector.next().toLowerCase();

            switch (figura) {
                case "cuadrado":
                    System.out.print("Ingrese el lado: ");
                    double lado = lector.nextDouble();
                    System.out.println("Área: " + (lado * lado));
                    System.out.println("Perímetro: " + (4 * lado));
                    break;
                case "rectangulo":
                    System.out.print("Ingrese base: ");
                    double base = lector.nextDouble();
                    System.out.print("Ingrese altura: ");
                    double altura = lector.nextDouble();
                    System.out.println("Área: " + (base * altura));
                    System.out.println("Perímetro: " + (2 * (base + altura)));
                    break;
                case "triangulo":
                    System.out.print("Ingrese base: ");
                    double b = lector.nextDouble();
                    System.out.print("Ingrese altura: ");
                    double h = lector.nextDouble();
                    System.out.println("Área: " + ((b * h) / 2));
                    break;
                default:
                    System.out.println("Figura no válida.");
            }

            System.out.print("¿Desea continuar en Geometría? (si/no): ");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }
    }

