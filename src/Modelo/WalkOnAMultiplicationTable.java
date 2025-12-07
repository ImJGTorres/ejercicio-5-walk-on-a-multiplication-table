/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 */
public class WalkOnAMultiplicationTable {

    public long metodoCandido(long n) {
        long minMoves = Long.MAX_VALUE;
        for(int i = 1; i<= n; i++){
            for(int j = 1; j<= n; j++){
                long producto = i*j;
                if(producto == n){
                    long moves = (i-1) + (j-1);
                    if(moves < minMoves){
                        minMoves = moves;
                    }
                }
            }
        }    
        return minMoves;
    }

    
    public long metodoOptimo(long n) {
        long mayor = 0;
        for(long i = 1; i*i <= n; i++){
            if(n%i==0){
                mayor = i;
            }
        }
        return mayor + ((n/mayor)-2);
    }

}
