import java.util.Random;
import java.util.List;

public class Asztal {

    //Vars
    private Jatekos[] jatekosok;
    private double tet;
    private int kor;
    private double goal;
    private int JatekosCount;

    //Func
    public void ujJatek(){
        tet = 0;
        kor = 1;
        Random rand = new Random();
        goal = rand.nextDouble();
        jatekosok = new Jatekos[10];
        JatekosCount = 0;
    }
    public void addJatekos(Jatekos j){
        if(JatekosCount >= 10){
            System.out.println("Tele az asztal!");
        }
        else {
            jatekosok[JatekosCount] = j;
            j.setAsztal(this);
            JatekosCount++;
        }
    }
    public int GetKor(){
        return kor;
    }
    public void emel(double d){
        tet += d;
    }
    public void kor() throws NincsJatekos{
        if(JatekosCount == 0){
            throw new NincsJatekos("Nincs jatekos!");
        }
        for(int i = 0; i < JatekosCount; i++){
            jatekosok[i].lep();
        }
        kor++;
    }
    public double GetTet(){
        return tet;
    }
}
