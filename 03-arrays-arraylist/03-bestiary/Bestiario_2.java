/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author jarqu
 */
public class Bestiario_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<String> bestiario = new ArrayList<>();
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

    public static void fillBestiarioAuto(ArrayList<String> bestiario) {
        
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

    public static boolean addBeast(ArrayList<String> bestiario, String bestia) {

        boolean nuevoRegistro = false;
        boolean bestiaRepetida = false;
        for (int i = 0; i < bestiario.size(); i++) {
            if(bestia.equalsIgnoreCase(bestiario.get(i))){
                bestiaRepetida = true;
            }
        }
        
        if(bestiaRepetida){
            System.out.println("La bestia ya estaba registrada!");
        }else {
            bestiario.add(bestia);
            nuevoRegistro = true;
            System.out.println("La bestia " + bestia + ", a sido registrada!");
        }
        
        return nuevoRegistro;
    }

    public static void addBeastAtPosition(ArrayList<String> bestiario) {

        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        boolean registroDuplicado = false;
        String beast = "";
        do {
            System.out.println("Seleccione la posicion para el nuevo registro:");
            position = scan.nextInt();
            scan.nextLine();
            if (position <= 0 || position > bestiario.size() + 1) {
                System.out.println("La posicion esta fuera del rango!");
                posicionCorrecta = false;
            }else{
                do{
                    registroDuplicado = false;
                    System.out.println("Introduzca el nuevo registro:");
                    beast = scan.nextLine();
                    for(int i = 0; i < bestiario.size(); i++){
                        if(bestiario.get(i).equalsIgnoreCase(beast)){
                            registroDuplicado = true;
                        }
                    }
                    if(registroDuplicado){
                        System.out.println("La bestia ya estaba registrada!");
                    }else{
                        bestiario.add(position - 1, beast);
                        System.out.println("Se ha añadido el nuevo registro!");
                        registroDuplicado = false;
                    }
                }while(registroDuplicado);
                posicionCorrecta = true;
            }
        } while (!posicionCorrecta);
    }

    public static void deleteBeast(ArrayList<String> bestiario) {

        Scanner scan = new Scanner(System.in);
        String bestia = "";
        boolean encontrada = false;
        System.out.println("Introduzca el nombre de la bestia:");
        bestia = scan.nextLine();
        for (int i = 0; i < bestiario.size(); i++) {
            if (bestiario.get(i).equalsIgnoreCase(bestia)) {
                bestiario.remove(i);
                encontrada = true;
                break;
            }
        }
        if (encontrada) {
            System.out.println("La bestia " + bestia + ", a sido eliminada del registro!");
        } else {
            System.out.println("Registro inexistente!");
        }
    }

    public static void deleteBeastAtPosition(ArrayList<String> bestiario) {
        
        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        if(bestiario.isEmpty()){
            System.out.println("No hay registros!");
        }else{
            do{
                System.out.println("Seleccione la posicion para eliminar registro:");
                position = scan.nextInt();
                scan.nextLine();
                if (position <= 0 || position > bestiario.size()) {
                    System.out.println("La posicion esta fuera del rango!");
                    posicionCorrecta = false;
                }else{
                    bestiario.remove((position -1));
                    System.out.println("El registro a sido eliminado!");
                    posicionCorrecta = true;
                }
            }while(!posicionCorrecta);
        }
    }

    public static void findBeast(ArrayList<String> bestiario) {

        Scanner scan = new Scanner(System.in);
        String bestia = "";
        int posicion = 0;
        boolean encontrada = false;
        System.out.println("Introduzca el nombre de la bestia:");
        bestia = scan.nextLine();
        for (int i = 0; i < bestiario.size(); i++) {
            if (bestiario.get(i).equalsIgnoreCase(bestia)) {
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

    public static void showAllBeast(ArrayList<String> bestiario) {

        for (int i = 0; i < bestiario.size(); i++) {
            System.out.println((i + 1) + " - " + bestiario.get(i));
        }
        if(bestiario.isEmpty()){
            System.out.println("La lista esta vacia!");
        }
    }

    public static void getBeastAtPosition(ArrayList<String> bestiario) {
       
        Scanner scan = new Scanner(System.in);
        int position = 0;
        boolean posicionCorrecta = true;
        String beast = "";
        if(bestiario.isEmpty()) {
            System.out.println("No hay registros!");
        }else{
            do {
                System.out.println("Seleccione la posicion del registro:");
                position = scan.nextInt();
                scan.nextLine();
                if (position <= 0 || position > bestiario.size()) {
                    System.out.println("La posicion esta fuera del rango!");
                    posicionCorrecta = false;
                }else{
                    beast = bestiario.get(position - 1);
                    System.out.println("La Bestia: " + beast + ", se encuentra en la posicion: " + position);
                    posicionCorrecta = true;
                }
            } while (!posicionCorrecta);
        }
    }

    public static void countBeasts(ArrayList<String> bestiario) {

        System.out.println("El numero de bestias registradas es: " + bestiario.size());
    }

    public static void hackBestiario(ArrayList<String> bestiario) {

        for (int i = 0; i < bestiario.size(); i++) {
            bestiario.set(i, "crashed!");
        }
        while(bestiario.size() < 100){
            bestiario.add("crashed!");
        }
    }

    public static void eraseBestiarioInfo(ArrayList<String> bestiario) {

        bestiario.clear();
        System.out.println("El bestiario a sido reseteado! " + bestiario.size());
    }
}
    
