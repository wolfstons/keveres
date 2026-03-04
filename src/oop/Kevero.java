
package oop;

import java.util.Random;

public class Kevero {
    private Random RND;

    public Kevero() {
        RND=new Random();
        
    }
    
    public void kever(String[] tomb) {
        for(int i=tomb.length-1;i>0;i--){
            int j=(int)(Math.random()*i+1);
            String t= tomb[i];
            tomb[i]=tomb[j];
            tomb[j]=t;
    }
    
    
}
}
