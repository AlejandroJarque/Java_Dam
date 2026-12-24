/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


import java.util.Scanner;

/**
 *
 * @author jarqu
 */
public class Reloj {

    public static void main(String[] args) {
        
        int[] reloj = new int[4];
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
    
    public static void mostrarReloj(int[] reloj){
        
        System.out.println("" + reloj[0] + reloj[1] + ":" + reloj[2] + reloj[3]);
    }
    
    public static void iniciarReloj(int[] reloj) {
        
        reloj[0] = 0;
        reloj[1] = 0;
        reloj[2] = 0;
        reloj[3] = 0;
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
    
    public static void adelantarHora(int[] reloj){
        
        int horas = (reloj[0] * 10) + reloj[1];
        horas = (horas + 1) % 24;
        reloj[0] = horas / 10;
        reloj[1] = horas % 10;
        
    }
    
    public static void retrasarHora(int[] reloj){
        
        int horas = (reloj[0] * 10) + reloj[1];
        horas = (horas - 1 + 24) % 24;
        reloj[0] = horas / 10;
        reloj[1] = horas % 10;
    }
    
    public static void adelantarMinuto(int[] reloj){
        
        int minutos = (reloj[2] * 10) + reloj[3];
        minutos = (minutos + 1) % 60;
        if(minutos == 0){
            adelantarHora(reloj);
        }
        reloj[2] = minutos / 10;
        reloj[3] = minutos % 10;
  
    }
    
    public static void retrasarMinuto(int[] reloj){
        
        int minutos = (reloj[2] * 10) + reloj[3];
        minutos = (minutos - 1 + 60) % 60;
        if(minutos == 59) {
            retrasarHora(reloj);
        }
        reloj[2] = minutos / 10;
        reloj[3] = minutos % 10;
    }
}
