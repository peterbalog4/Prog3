//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private List<Beer> beers = new ArrayList<Beer>();



    protected void add(String[] cmd){
        double stre = Double.parseDouble(cmd[3]);
        Beer b = new Beer(cmd[1],cmd[2],stre);
        beers.add(b);
    }

    protected void list(String[] cmd){

        for(int i=0;i<beers.size();i++){
            System.out.println(beers.get(i).toString());
        }
    }

    protected void save(String[] cmd){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    }

    public static void main(String[] args) {
        Beer beer1 = new Beer("sor1", "lager", 2.4);
        Beer beer2 = new Beer("sor2", "buza", 5.23);
        System.out.println(beer1.toString());
        System.out.println(beer2.toString());

        Scanner scanner = new Scanner(System.in);

        while (true) {
            String line = scanner.nextLine();
            String[] cmd = line.split(" ");

            if (cmd[0].equals("exit")) {
                break;
            }

            System.out.println("Parancs: " + cmd[0]);
            System.out.println("Argumentumok száma: " + (cmd.length - 1));


        }

        scanner.close();
        System.out.println("Kilépés...");
    }
}

void main() {
}

