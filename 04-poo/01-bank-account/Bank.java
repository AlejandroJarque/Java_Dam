/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.util.Scanner;
/**
 *
 * @author jarqu
 */
public class Bank {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        Account[] cuentas = new Account[2];
        String titular = "";
        String nombreTitular = "";
        double saldo = 0;
        int opcion = 0;
        int posicion = 0;
        
        for(int i = 0; i < cuentas.length; i++){
            
            System.out.println("Nombre del titular de la cuenta:");
            titular = scan.nextLine();
            System.out.println("Saldo incial de la cuenta:");
            saldo = scan.nextDouble();
            scan.nextLine();
            
            cuentas[i] = new Account((i + 1), saldo, titular);
        }
        
        do{
            opcion = menu();
            switch(opcion){
                case 1:
                    nombreTitular = pedirNombreTitular();
                    posicion = buscarCuenta(cuentas, nombreTitular);
                    consultar(cuentas, posicion);
                    break;
                case 2:
                    nombreTitular = pedirNombreTitular();
                    posicion = buscarCuenta(cuentas, nombreTitular);
                    ingresar(cuentas, posicion);
                    break;
                case 3:
                    nombreTitular = pedirNombreTitular();
                    posicion = buscarCuenta(cuentas, nombreTitular);
                    sacar(cuentas, posicion);
                    break;
                case 4:
                    nombreTitular = pedirNombreTitular();
                    posicion = buscarCuenta(cuentas, nombreTitular);
                    transferencia(cuentas, posicion);
                    break;
                case 5:
                    System.out.println("Cerrando...");
                    break;
                default:
                    System.out.println("Opcion invalida (1-5)");
                    break;
            }
        }while(opcion != 5);
    }
    
    public static int menu(){

        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("1. Consultar saldo.");
        System.out.println("2. Ingresar dinero.");
        System.out.println("3. Sacar dinero.");
        System.out.println("4. Realizar transferencia.");
        System.out.println("5. Salir.");
        System.out.println("--------------------------------");
        System.out.println("Introduce una opcion (1-5): ");
        opcion = scan.nextInt();
        return opcion;
    }
    
    public static String pedirNombreTitular(){
        
        Scanner scan = new Scanner(System.in);
        String titular = "";
        System.out.println("Introduce el nombre del titular:");
        titular = scan.nextLine();
        
        return titular;
    }
    
    public static int buscarCuenta(Account[] cuentas, String nombreTitular){
        
        int pos = -1;
        
        for(int i = 0; i < cuentas.length; i++){
            if(nombreTitular.equalsIgnoreCase(cuentas[i].getHolder())){
                pos = i;
            }
        }
        
        return pos;
    }
    
    public static void consultar(Account[] cuentas, int posicion){
          
        if(posicion == -1){                        
            System.out.println("Error: no existe ninguna cuenta con ese titular.");
        } else {
            System.out.println("Saldo: " + cuentas[posicion].getBalance());   
        }
    }
    
    public static void ingresar(Account[] cuentas, int posicion){
        
        Scanner scan = new Scanner(System.in);
        double importe = 0;
        double importeFinal = 0;
        
        if(posicion == -1){                        
            System.out.println("Error: no existe ninguna cuenta con ese titular.");
        } else {
            System.out.println("Introduzca el importe que desea ingresar");
            importe = scan.nextDouble();
            
            importeFinal = cuentas[posicion].getBalance() + importe;
            cuentas[posicion].setBalance(importeFinal);
            System.out.println("El dinero a sido ingresado en la cuenta\n");
            System.out.println("Saldo actual " + importeFinal);
        }
    }
    
    public static void sacar(Account[] cuentas, int posicion){
        
        Scanner scan = new Scanner(System.in);
        double importe = 0;
        double importeFinal = 0;
        
        if(posicion == -1){                        
            System.out.println("Error: no existe ninguna cuenta con ese titular.");
        } else {
            System.out.println("Introduzca el importe que desea extraer");
            importe = scan.nextDouble();
            
            if(importe > cuentas[posicion].getBalance()){
                System.out.println("Error: Saldo insuficiente!");
            }else {
                importeFinal = cuentas[posicion].getBalance() - importe;
                cuentas[posicion].setBalance(importeFinal);
                System.out.println("El dinero a sido extraido de la cuenta\n");
                System.out.println("Saldo actual " + importeFinal);
            }
        }
    }
    
    public static void transferencia(Account[] cuentas, int posicion){
        
        Scanner scan = new Scanner(System.in);
        String titularDestino = pedirNombreTitular();
        int posDestino = buscarCuenta(cuentas, titularDestino); 
        double importe = 0;
        double importeFinal = 0;
        double importeRestado = 0;
        
        System.out.println("Introduce el importe que desea transferir:");
        importe = scan.nextDouble();
        
        if(posicion == -1){                        
            System.out.println("Error: no existe ninguna cuenta con ese titular de origen.");
        }else if(posDestino == -1){ 
            System.out.println("Error: no existe ninguna cuenta con ese titular de destino.");  
        } else {
            if(importe > cuentas[posicion].getBalance()){
                System.out.println("Error: Saldo insuficiente!");
            }else {
                importeRestado = cuentas[posicion].getBalance() - importe;
                cuentas[posicion].setBalance(importeRestado);
                System.out.println("El dinero a sido extraido de la cuenta\n");
                importeFinal = cuentas[posDestino].getBalance() + importe;
                cuentas[posDestino].setBalance(importeFinal);
                System.out.println("El dinero a sido ingresado en la cuenta\n");
                System.out.println("Saldo actual " + importeFinal);
            }
        }
    }
}
    

