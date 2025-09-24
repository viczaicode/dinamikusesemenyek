package modell;

import java.util.Arrays;

public class Pakli {

    public static final int MERET = 22;
    private Lap[] lapok;

    public Pakli() {
        lapok = new Lap[MERET];
        feltolt();
    }

    private void feltolt() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};
        int db = 1;
        for (int i = 0; i < szinek.length - 1; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                Lap lap = new Lap(szinek[i] + "_" + ertekek[j]);
                lapok[db++] = lap;
            }
        }
        for (int i = 0; i < 3; i++) {
            Lap lap = new Lap(szinek[3] + "_" + ertekek[i]);
            lapok[db++] = lap;
        }
    }

    public String kirak() {
        String s = "";
        for (int i = 1; i < lapok.length; i++) {
            s += String.format("%-7s", lapok[i].getLeiras());
            if (i % 3 == 0) {
                s += System.lineSeparator();
            }
        }
        return s;
    }

    public Lap[] getLapok(){        
        return Arrays.copyOf(lapok, lapok.length);
    }
    
    public void kever(int oszlop) {
        //mindig középre kerüljön a választott oszlop
        Lap[] uj = new Lap[MERET];
        switch(oszlop){
            case 1:
                for (int i = 1; i <= 7; i++) {
                    uj[i] = lapok[20-(i-1)*3];
                    uj[i+7] = lapok[19-(i-1)*3];
                    uj[i+14] = lapok[21-(i-1)*3];
                }
                break;
            case 2:
                for (int i = 1; i <= 7; i++) {
                    uj[i] = lapok[19-(i-1)*3];
                    uj[i+7] = lapok[20-(i-1)*3];
                    uj[i+14] = lapok[21-(i-1)*3];
                }
                break;
            case 3:
                for (int i = 1; i <= 7; i++) {
                    uj[i] = lapok[19-(i-1)*3];
                    uj[i+7] = lapok[21-(i-1)*3];
                    uj[i+14] = lapok[20-(i-1)*3];
                }
                break;
        }
        lapok = uj;
    }

    public Lap ezVolt() {
        return lapok[11]; 
    }
}
