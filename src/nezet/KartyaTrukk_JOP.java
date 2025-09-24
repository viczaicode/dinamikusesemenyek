package nezet;

import modell.Pakli;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class KartyaTrukk_JOP {
    private static final String SEP = System.lineSeparator();
    private Pakli pakli;
    private JTextArea textArea;

    public KartyaTrukk_JOP() {
        textArea = new JTextArea();
        pakli = new Pakli();
        indit();
    }
    
    private void indit(){
        for (int i = 0; i < 3; i++) {
            String o = oszlopok();
            String s = pakli.kirak();
            String kerdes = "Melyik oszlop (1-3): ";
            formaz(o+SEP+s+SEP+kerdes+SEP);
            String vo = felugrobanKerdez();
            pakli.kever(Integer.parseInt(vo));
        }
        String v = "A választott lap: ";
        String lap = pakli.ezVolt().getLeiras();
        felugrobaIr(v + lap + SEP);
    }

    private String oszlopok() {
        String s = "";
        for (int i = 1; i <= 3; i++) {
            s += String.format("%-7s",i+".");
        }
        return s + SEP;
    }
    
    private void formaz(String msg){
        textArea = new JTextArea(msg);
        textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        textArea.setEditable(false);  // Ne lehessen szerkeszteni
        textArea.setBackground(null); // Átlátszó háttér, mint a sima szövegnél
        textArea.setBorder(null);   // Ne legyen keret
    }
    
    private String felugrobanKerdez(){
        return JOptionPane.showInputDialog(null, textArea, "Válassz oszlopot!", JOptionPane.QUESTION_MESSAGE);
    }
    
    private void felugrobaIr(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Melyik oszlopban van?", JOptionPane.INFORMATION_MESSAGE);
    }
}
