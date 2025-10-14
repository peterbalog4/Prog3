//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.zip.GZIPOutputStream;
import java.util.Comparator;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileInputStream;


public class Main {

    private static List<Beer> beers = new ArrayList<Beer>();



    protected static void add(String[] cmd){
        double stre = Double.parseDouble(cmd[3]);
        Beer b = new Beer(cmd[1],cmd[2],stre);
        beers.add(b);
    }

    protected static void list(String[] cmd){

        Comparator NameComparator = new Comparator<Beer>() {
            public int compare(Beer b1, Beer b2) {
                return b1.getName().compareTo(b2.getName());
            }
        };
        Comparator StyleComparator = new Comparator<Beer>() {
            public int compare(Beer b1, Beer b2) {
                return b1.getStyle().compareTo(b2.getStyle());
            }
        };
        Comparator StregthComparator = new Comparator<Beer>(){
            public int compare(Beer b1, Beer b2) {
                return Double.compare(b1.getStrength(), b2.getStrength());
            }
        };


        if(cmd.length < 2){
            for(int i=0;i<beers.size();i++){
                System.out.println(beers.get(i).toString());
            }
            return;
        }
        if(cmd[1].equals("name")){
            beers.sort(NameComparator);
            for(int i=0;i<beers.size();i++){
                System.out.println(beers.get(i).toString());
            }
        }
        if(cmd[1].equals("style")){
            beers.sort(StyleComparator);
            for(int i=0;i<beers.size();i++){
                System.out.println(beers.get(i).toString());
            }
        }
        if(cmd[1].equals("strength")){
            beers.sort(StregthComparator);
            for(int i=0;i<beers.size();i++){
                System.out.println(beers.get(i).toString());
            }
        }
    }


    protected static void save(String[] cmd){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(cmd[1]))) {
            oos.writeObject(beers);
        } catch (IOException e) {
            System.out.println("Sikertelen mentés: " + e.getMessage());
        }
    }
    protected static void load(String[] cmd) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(cmd[1]))) {
            beers = (ArrayList<Beer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Betöltés sikertelen: " + e.getMessage());
        }
    }

    protected static void search(String[] cmd){
        for(int i=0;i<beers.size();i++){
            if(beers.get(i).getName().equals(cmd[1])) {
                System.out.println(beers.get(i).toString());
            }
        }
    }

    protected static void find(String[] cmd){
        for(int i=0;i<beers.size();i++){
            if(beers.get(i).getName().contains(cmd[1])) {
                System.out.println(beers.get(i).toString());
            }
        }
    }

    protected static void delete(String[] cmd){
        for(int i=0;i<beers.size();i++){
            if(beers.get(i).getName().equals(cmd[1])) {
                beers.remove(beers.get(i));
            }
        }
    }



    public static void main(String[] args) {
        Beer beer1 = new Beer("sor1", "lager", 2.4);
        Beer beer2 = new Beer("sor2", "buza", 5.23);
        beers.add(beer1);
        beers.add(beer2);
        System.out.println(beer1.toString());
        System.out.println(beer2.toString());

        Scanner scanner = new Scanner(System.in);

        while (true) {
            String line = scanner.nextLine();
            String[] cmd = line.split(" ");

            if (cmd[0].equals("exit")) {
                break;
            }
            if (cmd[0].equals("add")) {
                add(cmd);
            }
            if (cmd[0].equals("list")) {
                list(cmd);
            }
            if (cmd[0].equals("load")) {
                load(cmd);
            }
            if (cmd[0].equals("save")) {
                save(cmd);
            }
            if (cmd[0].equals("find")) {
                find(cmd);
            }
            if (cmd[0].equals("search")) {
                search(cmd);
            }
            if (cmd[0].equals("delete")) {
                delete(cmd);
            }


            System.out.println("Parancs: " + cmd[0]);
            System.out.println("Argumentumok száma: " + (cmd.length - 1));


        }

        scanner.close();
        System.out.println("Kilépés...");
    }
}