package nezet;

import modell.Pakli;
import java.util.Scanner;

public class KartyaTrukk_CUI {
    private static Scanner sc = new Scanner(System.in);
    private static final String SEP = System.lineSeparator();
    private Pakli pakli;

    public KartyaTrukk_CUI() {
        pakli = new Pakli();
        indit();
    }
    
    private void indit(){
        for (int i = 0; i < 3; i++) {
            String s = pakli.kirak();
            oszlopok();
            konzolraIr(s+SEP);
            int oszlop = melyik();
            pakli.kever(oszlop);
        }
        konzolraIr("A választott lap: ");
        konzolraIr(pakli.ezVolt().getLeiras());
        konzolraIr(SEP);
    }

    private int melyik(){
        boolean jo;
        int oszlop;
        do {
            konzolraIr("Melyik oszlop (1-3): ");
            oszlop = sc.nextInt();
            jo = oszlop >= 1 && oszlop <= 3;
        } while (!jo);
        return oszlop;
    }

    private void oszlopok() {
        String s = "";
        for (int i = 1; i <= 3; i++) {
            s += String.format("%-7s",i+".");
        }
        konzolraIr(s + SEP);
    }
    
    private void konzolraIr(String msg) {
        System.out.print(msg);
    }
}
