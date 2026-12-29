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
public class Reloj_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArrayList<Integer> reloj = new ArrayList<>();
        int opc;
        iniciarReloj(reloj);
        do{
            mostrarReloj(reloj);
            opc = menu();
            switch(opc){
                case 1: adelantarHora(reloj); break;
                case 2: retrasarHora(reloj); break;
                case 3: adelantarMinuto(reloj); break;
                case 4: retrasarMinuto(reloj); break;
            }
        }while(opc != 0);
    }
    
    public static void mostrarReloj(ArrayList<Integer> reloj){
        
        System.out.println("" + reloj.get(0) + reloj.get(1) + ":" + reloj.get(2) + reloj.get(3));
    }
    
    public static void iniciarReloj(ArrayList<Integer> reloj) {
        
        for(int i = 0; i < 4; i++){
            reloj.add(0);
        }
    }
    
    public static int menu(){
        
        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("1. Adelantar hora.");
        System.out.println("2. Retrasar hora.");
        System.out.println("3. Adelantar minuto.");
        System.out.println("4. Retrasar minuto.");
        System.out.println("0. Salir.");
        System.out.println("--------------------------------");
        System.out.println("Introduce una opcion (0-4): ");
        opcion = scan.nextInt();
        return opcion;
    }
    
    public static void adelantarHora(ArrayList<Integer> reloj){
        
        int horas = (reloj.get(0) * 10) + reloj.get(1);
        horas = (horas + 1) % 24;
        reloj.set(0,horas / 10);
        reloj.set(1, horas % 10);
        
    }
    
    public static void retrasarHora(ArrayList<Integer> reloj){
        
        int horas = (reloj.get(0) * 10) + reloj.get(1);
        horas = (horas - 1 + 24) % 24;
        reloj.set(0, horas / 10);
        reloj.set(1, horas % 10);
    }
    
    public static void adelantarMinuto(ArrayList<Integer> reloj){
        
        int minutos = (reloj.get(2) * 10) + reloj.get(3);
        minutos = (minutos + 1) % 60;
        if(minutos == 0){
            adelantarHora(reloj);
        }
        reloj.set(2, minutos / 10);
        reloj.set(3, minutos % 10);
  
    }
    
    public static void retrasarMinuto(ArrayList<Integer> reloj){
        
        int minutos = (reloj.get(2) * 10) + reloj.get(3);
        minutos = (minutos - 1 + 60) % 60;
        if(minutos == 59) {
            retrasarHora(reloj);
        }
        reloj.set(2, minutos / 10);
        reloj.set(3, minutos % 10);
    }
    
}
