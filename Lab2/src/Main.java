//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    // 1. feladat
        /* Asztal a = new Asztal();
        Jatekos[] jatekosok;
        jatekosok = new Jatekos[3];
        for (int i = 0; i < jatekosok.length; i++) {
            a.addJatekos(jatekosok[i]);
        }
        for (int i = 0; i < 3; i++) {
            a.kor();
        } */

        // 2. feladat
        /*Asztal a = new Asztal();
        Kezdo[] kezdok;
        Robot robot = new Robot();
        kezdok = new Kezdo[2];
        for (int i = 0; i < kezdok.length; i++) {
            a.addJatekos(kezdok[i]);
        }
        a.addJatekos(robot);

        for (int i = 0; i < 3; i++){
            a.kor();
        }*/

        // 3. feladat
        Asztal a = new Asztal();
        try {
            a.kor();
        }
        catch(NincsJatekos n){
            System.out.println(n.getMessage());
        }


    }
}