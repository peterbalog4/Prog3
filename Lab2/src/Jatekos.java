public abstract class Jatekos {

    // Vars
    protected Asztal asztal;


    //Func
    public void lep(){
        System.out.println("Kor:" + asztal.GetKor() + "Tet:" + asztal.GetTet());
    }

    public void setAsztal(Asztal a){
        asztal=a;
    }
}
