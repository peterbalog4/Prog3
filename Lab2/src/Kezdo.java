public class Kezdo extends Jatekos {

    //Var
    private String nev;

    //Func
    Kezdo(String nev){
        this.nev = nev;
    }

    public void lep(){
        System.out.println("Nevem:" + nev + "Kor:" + asztal.GetKor());
        if(asztal.GetKor()%2 == 1 ){
            System.out.println("passzolok");
        }
        else{
            asztal.emel(1);
        }
    }
    public String toString(){
        return nev;
    }
}
