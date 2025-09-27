import java.util.ArrayList;

public class Cavallo extends Thread{
    int distance;
    ArrayList<String> classifica;

    public Cavallo(String name, int distance, ArrayList<String> classifica){
        super(name);
        this.distance=distance;
        this.classifica=classifica;
    }

    public void run(){
        for(int i=0; i<distance; i++){
            System.out.println(getName() + " -> " + i);
        }
        
        synchronized (classifica){
            classifica.add(getName());
        }
    }
}
