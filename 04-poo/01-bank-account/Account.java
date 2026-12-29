/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jarqu
 */
public class Account {
    
    private int number;
    private double balance;
    private String holder;
    
    public Account(int number, double balance, String holder){
        
        this.number = number;
        this.balance = balance;
        this.holder = holder;   
    }
    
    public int getNumber(){
        
        return number;
    }
    
    public double getBalance(){
        
        return balance;
    }
    
    public String getHolder(){
        
        return holder;
    }
    
    public void setBalance(double balance){
        
        this.balance = balance;
    }
    
    public void setHolder(String holder){
        
        this.holder = holder;
    }
}
