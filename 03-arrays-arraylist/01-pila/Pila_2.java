/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author jarqu
 */
public class Pila_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer> pila = new ArrayList<>();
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
    
    public static void apilar(ArrayList<Integer> pila){
        
        Scanner scan = new Scanner(System.in);
        int num = 0;
        
        System.out.println("Introduce un numero:");
        num = scan.nextInt();
        if(pila.size() < 10){
            pila.add(num);
            System.out.println("El numero " + num + " se ha apilado:");
        }else {
            System.out.println("La pila esta llena!");
        }
        
        System.out.print("Pila: ");
        for(int j = 0; j < pila.size(); j++) {
            System.out.print(pila.get(j));
            if(j != (pila.size() - 1)){
                System.out.print(", ");
            }
        }
    }
    
    public static void despilar(ArrayList<Integer> pila){
        
        if(pila.isEmpty()){
            System.out.println("La pila esta vacia!");
        }else{
            pila.remove(pila.size() -1);
            System.out.println("Se elimino el ultimo elemento!");
        }
        
            
        System.out.print("Pila: ");
        for(int j = 0; j < pila.size(); j++) {
            System.out.print(pila.get(j));
            if(j != (pila.size() - 1)){
                System.out.print(", ");
            }
        }
    }
    
    public static void mostrarPrimero(ArrayList<Integer> pila){
        
        if(pila.isEmpty()){
            System.out.println("La pila esta vacia!");
        }else{
            System.out.println("El primer elemento es:  " + pila.get(pila.size()-1));
        }
    }
    
    public static void mostrarUltimo(ArrayList<Integer> pila){
        
       if(pila.isEmpty()){
            System.out.println("La pila esta vacia!");
        }else{
            System.out.println("El ultimo elemento es:  " + pila.get(0));
        }
    }
    
}
