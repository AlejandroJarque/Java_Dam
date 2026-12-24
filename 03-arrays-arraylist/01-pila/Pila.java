/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author jarqu
 */
public class Pila {

    public static void main(String[] args) {
        
        int pila[] = new int[10];
        Arrays.fill(pila, -1);
        int opcion;
        do{
            opcion = menu();
            switch(opcion){
                case 1: apilar(pila); break;
                case 2: despilar(pila); break;
                case 3: mostrarPrimero(pila); break;
                case 4: mostrarUltimo(pila); break;
            }
        }while(opcion != 0);
    }
    
    public static int menu(){
        
        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("1. Apilar.");
        System.out.println("2. Desapilar.");
        System.out.println("3. Mostrar primero.");
        System.out.println("4. Mostrar ultimo.");
        System.out.println("0. Salir.");
        System.out.println("--------------------------------");
        System.out.println("Introduce una opcion (0-4): ");
        opcion = scan.nextInt();
        return opcion;
    }
    
    public static void apilar(int pila[]){
        
        Scanner scan = new Scanner(System.in);
        int num = 0;
        boolean seApila = false;
        
        System.out.println("Introduce un numero:");
        num = scan.nextInt();
        
        for(int i = 9; i >= 0; i--){
            if(pila[i] == -1) {
                pila[i] = num;
                seApila = true;
                break;
            }
        }
        
        if(seApila){
            System.out.println("El numero " + num + " se ha apilado:");
        }else{
            System.out.println("La pila esta llena");
        }
        
        
        System.out.print("Pila: ");
        for(int j = 0; j < pila.length; j++) {
            System.out.print(pila[j]);
            if(j != (10 - 1)){
                System.out.print(", ");
            }
        }
    }
    
    public static void despilar(int pila[]){
        
        for(int i = 0; i < pila.length; i++) {
            if(pila[i] != -1){
                pila[i] = -1;
                break;
            }
        }
        
        System.out.print("Pila: ");
        for(int j = 0; j < pila.length; j++) {
            System.out.print(pila[j]);
            if(j != (10 - 1)){
                System.out.print(", ");
            }
        }
    }
    
    public static void mostrarPrimero(int pila[]){
        
        int num = 0;
        boolean vacio = true;
        for(int i = 0; i < pila.length; i++ ){
            if(pila[i] != -1){
                num = pila[i];
                vacio = false;
                break;
            }else{
                vacio = true;
            }
        }
        if(!vacio){
                System.out.println( "El ultimo numero es: " + num);
            }else {
                System.out.println("La pila esta vacia!");
            }
    }
    
    public static void mostrarUltimo(int pila[]){
        
        if(pila[0] != -1){
            System.out.println( "El ultimo numero es: "+ pila[0]);
        }else{
            System.out.println("La pila esta vacia!");
        }
    }
}
