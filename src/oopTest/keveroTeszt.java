package oopTest;

import oop.Kevero;

public class keveroTeszt {

    public static void main(String[] args) {
        new keveroTeszt().tesztesetek();
    }

    public void tesztesetek() {
        //tesztAmikor3ElemetkeverAkkorNincsVesztes();
        teszt1000FutasElsoAHanyszor();
    }

    public void tesztAmikor3ElemetkeverAkkorNincsVesztes() {
        Kevero kevero = new Kevero();
        String[] ref = (new String[]{"A", "B", "C"});
        kevero.kever(ref);

        if (nincsbenne("a", ref)) {
            System.out.println("elveszett elem");
        }
        if (nincsbenne("b", ref)) {
            System.out.println("elveszett elem");
        }
        if (nincsbenne("c", ref)) {
            System.out.println("elveszett elem");
        }
    }

    private boolean nincsbenne(String elem, String[] tomb) {
        int i = 0;
        while (i < tomb.length && !(tomb[i] == elem)) {
            i++;

        }
        return i < tomb.length || i > tomb.length;
    }

    public void teszt1000FutasElsoAHanyszor() {
        Kevero kevero = new Kevero();
        int aElsoHelyen = 0;

        for (int j = 0; j < 10000; j++) {

            String[] ref = new String[]{"A", "B", "C"};
            kevero.kever(ref);

            if (ref[0].equals("A")) {
                aElsoHelyen++;
            }
        }

        System.out.println("Az 'A' ennyiszer volt az első helyen 1000 futásból: " + aElsoHelyen);
    }
}

