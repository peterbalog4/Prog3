public class Mester extends Jatekos{
    //Var
    private int mesterfok;

    //Func
    Mester(int mesterfok){
        this.mesterfok = mesterfok;
    }
    public void lep(){
        System.out.println("Mesterfokom:" + mesterfok + "Kor:" + asztal.GetKor());
        double emeles = asztal.GetTet()/100;
        asztal.emel(emeles*mesterfok);
    }
    public String toString(){
        return "Mester" + mesterfok;
    }
}
}
