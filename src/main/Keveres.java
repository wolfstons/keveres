
package main;


public class Keveres {

    
    public static void main(String[] args) {
        String [] nevek={"anna","Kati","mari","feri"};
        for(int i=nevek.length-1;i>0;i--){
            int j=(int)(Math.random()*(i+1));
            String t= nevek[i];
            nevek[i]=nevek[j];
            nevek[j]=t;
        }

        for (String nev : nevek) {
            System.out.println(nev+" ");
            
        }
    }
    
}
