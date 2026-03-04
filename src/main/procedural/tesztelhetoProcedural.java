
package main.procedural;

public class tesztelhetoProcedural {
    public static void main(String[] args) {
        String [] nevek={"anna","Kati","mari","feri"};
        keveres(nevek);
        kiir(nevek);
    }

    private static void kiir(String[] nevek) {
        for (String nev : nevek) {
            System.out.println(nev + " ");

        }
    }

    private static String[] keveres(String[] nevek) {
        for (int i = nevek.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * i + 1);
            String t = nevek[i];
            nevek[i] = nevek[j];
            nevek[j] = t;
            
        }
        return nevek;
    }
}