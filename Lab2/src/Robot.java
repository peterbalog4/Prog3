public class Robot extends Jatekos {

    //Var
    static int id = 1;
    private int myid;


    Robot(){
        myid = id;
        id++;
    }

    //Func
    public void lep(){
        System.out.println("Robot |" + "Kor:" + asztal.GetKor());
    }
    public String toString(){
        return "Robot" + myid;
    }
}