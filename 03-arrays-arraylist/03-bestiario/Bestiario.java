/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author jarqu
 */
public class Bestiario {

    public static void main(String[] args) {

        final int MAX_BEASTS = 100;
        String bestiario[] = new String[MAX_BEASTS];
        Arrays.fill(bestiario, "");
        int opcion;
        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    fillBestiarioAuto(bestiario);
                    break;
                case 2:
                    Scanner scan = new Scanner(System.in);
                    System.out.println("Introduzca el nombre del nuevo registro:");
                    String bestia = scan.nextLine();
                    addBeast(bestiario, bestia);
                    break;
                case 3:
                    addBeastAtPosition(bestiario);
                    break;
                case 4:
                    deleteBeast(bestiario);
                    break;
                case 5:
                    deleteBeastAtPosition(bestiario);
                    break;
                case 6:
                    findBeast(bestiario);
                    break;
                case 7:
                    showAllBeast(bestiario);
                    break;
                case 8:
                    getBeastAtPosition(bestiario);
                    break;
                case 9:
                    countBeasts(bestiario);
                    break;
                case 10:
                    hackBestiario(bestiario);
                    break;
                case 11:
                    eraseBestiarioInfo(bestiario);
                    break;
                case 12:
                    System.out.println("Cerrando bestiario...");
                    break;
            }
        } while (opcion != 12);
    }

    public static int menu() {

        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("1. Rellenar bestiario.");
        System.out.println("2. Añadir bestia.");
        System.out.println("3. Añadir bestia en una posicion.");
        System.out.println("4. Eliminar bestia.");
        System.out.println("5. Eliminar bestia de una posicion.");
        System.out.println("6. Buscar bestia.");
        System.out.println("7. Mostrar todas las bestias.");
        System.out.println("8. Encontrar bestia de una posicion.");
        System.out.println("9. Contar bestias.");
        System.out.println("10. Hackear bestiario.");
        System.out.println("11. Vaciar informacion del bestiario.");
        System.out.println("12. Salir.");
        System.out.println("--------------------------------");
        System.out.println("Introduce una opcion (1-12): ");
        opcion = scan.nextInt();
        return opcion;
    }

    public static void fillBestiarioAuto(String bestiario[]) {
        
        String[] beast = new String[5];
        int contador = 0;
        beast[0] = "MAMUT";
        beast[1] = "GIGANTE";
        beast[2] = "DRAGON";
        beast[3] = "TROLL";
        beast[4] = "HUARGO";
        
        for(int i = 0; i < beast.length; i++){
            boolean añadida = addBeast(bestiario, beast[i]);
            if (añadida) {
                contador++;
            }
        }
        
        System.out.println("\nEl numero de registros añadidos es " + contador);
    }

    public static boolean addBeast(String bestiario[], String bestia) {

        boolean nuevoRegistro = false;
        boolean bestiaRepetida = false;
        for (int i = 0; i < bestiario.length; i++) {
            if(bestia.equalsIgnoreCase(bestiario[i])){
                bestiaRepetida = true;
            }
        }
        
        if(bestiaRepetida){
            System.out.println("La bestia ya estaba registrada!");
        }else {
            for (int j = 0; j < bestiario.length; j++) {
                if (bestiario[j].equalsIgnoreCase("")) {
                    bestiario[j] = bestia;
                    nuevoRegistro = true;
                    break;
                }
            }
             if (nuevoRegistro) {
                System.out.println("La bestia " + bestia + ", a sido registrada!");
            } else {
                System.out.println("El registro esta lleno!");
            }
        }
        
        return nuevoRegistro;
    }

    public static void addBeastAtPosition(String bestiario[]) {

        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        boolean registroVacio = true;
        boolean registroDuplicado = false;
        String beast = "";
        do {
            System.out.println("Seleccione la posicion para el nuevo registro:");
            position = scan.nextInt();
            scan.nextLine();
            if (position <= 0 || position > bestiario.length) {
                System.out.println("La posicion esta fuera del rango!");
                posicionCorrecta = false;
            } else if(!bestiario[position - 1].equalsIgnoreCase("")) {
                System.out.println("La posicion seleccionada esta ocupada!");
                registroVacio = false;
            }else{
                do{
                    registroDuplicado = false;
                    System.out.println("Introduzca el nuevo registro:");
                    beast = scan.nextLine();
                    for(int i = 0; i < bestiario.length; i++){
                        if(bestiario[i].equalsIgnoreCase(beast)){
                            registroDuplicado = true;
                        }
                    }
                    if(registroDuplicado){
                        System.out.println("La bestia ya estaba registrada!");
                    }else{
                        bestiario[position - 1] = beast;
                        System.out.println("Se a añadido el nuevo registro!");
                        registroDuplicado = false;
                    }
                }while(registroDuplicado);
                posicionCorrecta = true;
                registroVacio = true;
            }
        } while (!posicionCorrecta || !registroVacio);
    }

    public static void deleteBeast(String bestiario[]) {

        Scanner scan = new Scanner(System.in);
        String bestia = "";
        boolean encontrada = false;
        System.out.println("Introduzca el nombre de la bestia:");
        bestia = scan.nextLine();
        for (int i = 0; i < bestiario.length; i++) {
            if (bestiario[i].equalsIgnoreCase(bestia)) {
                bestiario[i] = "";
                encontrada = true;
            }
        }
        if (encontrada) {
            System.out.println("La bestia " + bestia + ", a sido eliminada del registro!");
        } else {
            System.out.println("Registro inexistente!");
        }
    }

    public static void deleteBeastAtPosition(String bestiario[]) {
        
        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        boolean registroVacio = true;
        do{
            System.out.println("Seleccione la posicion para eliminar registro:");
            position = scan.nextInt();
            scan.nextLine();
            if (position <= 0 || position > bestiario.length) {
                System.out.println("La posicion esta fuera del rango!");
                posicionCorrecta = false;
            }else if(bestiario[position - 1].equalsIgnoreCase("")) {
                System.out.println("La posicion seleccionada no tiene registro!");
                registroVacio = false;
            }else{
                bestiario[position -1] = "";
                System.out.println("El registro a sido eliminado!");
                posicionCorrecta = true;
                registroVacio = true;
            }
        }while(!posicionCorrecta || !registroVacio);
    }

    public static void findBeast(String bestiario[]) {

        Scanner scan = new Scanner(System.in);
        String bestia = "";
        int posicion = 0;
        boolean encontrada = false;
        System.out.println("Introduzca el nombre de la bestia:");
        bestia = scan.nextLine();
        for (int i = 0; i < bestiario.length; i++) {
            if (bestiario[i].equalsIgnoreCase(bestia)) {
                encontrada = true;
                posicion = i + 1;
                break;
            }
        }
        if (encontrada) {
            System.out.println("La bestia " + bestia + " esta en la posicion: " + posicion);
        } else {
            System.out.println("Registro inexistente!");
        }
    }

    public static void showAllBeast(String bestiario[]) {

        for (int i = 0; i < bestiario.length; i++) {
            if (bestiario[i].equalsIgnoreCase("")) {
                bestiario[i] = "no hay registro!";
            }
            System.out.println((i + 1) + " - " + bestiario[i]);
        }
    }

    public static void getBeastAtPosition(String bestiario[]) {
        
        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        boolean registroVacio = true;
        String beast = "";
         do {
            System.out.println("Seleccione la posicion para el nuevo registro:");
            position = scan.nextInt();
            scan.nextLine();
            if (position <= 0 || position > bestiario.length) {
                System.out.println("La posicion esta fuera del rango!");
                posicionCorrecta = false;
            } else if(bestiario[position - 1].equalsIgnoreCase("")) {
                System.out.println("La posicion seleccionada no tiene registro!");
                registroVacio = false;
            }else{
                beast = bestiario[position - 1];
                System.out.println("Bestia: " + beast);
                posicionCorrecta = true;
                registroVacio = true;
            }
        } while (!posicionCorrecta || !registroVacio);
    }

    public static void countBeasts(String bestiario[]) {

        int countBeasts = 0;

        for (int i = 0; i < bestiario.length; i++) {
            if(!bestiario[i].equalsIgnoreCase("")){
                countBeasts++;
            }
        }
        System.out.println("El numero de bestias registradas es: " + countBeasts);

    }

    public static void hackBestiario(String bestiario[]) {

        for (int i = 0; i < bestiario.length; i++) {
            bestiario[i] = "crashed!";
        }

    }

    public static void eraseBestiarioInfo(String bestiario[]) {

        for (int i = 0; i < bestiario.length; i++) {
            if (!bestiario[i].equalsIgnoreCase("")) {
                bestiario[i] = "";
            }
            System.out.println((i + 1) + " - " + bestiario[i]);
        }
        System.out.println("El bestiario a sido reseteado!");
    }

}
