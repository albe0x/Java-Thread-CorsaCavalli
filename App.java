import java.util.ArrayList;

public class App{
    public static void main(String[] args) {
        int distance = 20;
        int numeroCavalli = 4;

        ArrayList<Cavallo> cavalli = new ArrayList<>();
        ArrayList<String> classifica = new ArrayList<>();


        for(int i=0; i<numeroCavalli; i++){
            Cavallo c = new Cavallo("Cavallo" + i, distance, classifica);
            c.start();
            cavalli.add(c);
        }

        for(Cavallo c : cavalli){
            try{
                c.join();
            }catch(Exception e){}
        }

        System.out.println("\nClassifica finale:");
        for(String line : classifica){
            System.out.println(line);
        }


    
    }



}