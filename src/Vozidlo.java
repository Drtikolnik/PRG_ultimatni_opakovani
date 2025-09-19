import java.util.*;

public class Vozidlo {
    Scanner sc = new Scanner(System.in);

    private String spz;
    private String vyrobce;
    private String model;
    private int rokVyroby;

    public Vozidlo() {
        System.out.println("SPZ:");
        this.spz = sc.nextLine();
        System.out.println("Výrobce:");
        this.vyrobce = sc.nextLine();
        System.out.println("Model:");
        this.model = sc.nextLine();
        System.out.println("Rok výroby:");
        this.rokVyroby = sc.nextInt();
        sc.nextLine();
    }

    public String toString(){
        return "SPZ: " +getSpz()+ ", Výrobce: " +getVyrobce()+ ", Model: " +getModel()+ ", Rok výroby: " +getRokVyroby();
    }




    public String getSpz() {
        return spz;
    }
    public String getVyrobce() {
        return vyrobce;
    }
    public String getModel() {
        return model;
    }
    public int getRokVyroby() {
        return rokVyroby;
    }

    public void setSpz(String spz) {
        this.spz = spz;
    }
    public void setVyrobce(String vyrobce) {
        this.vyrobce = vyrobce;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setRokVyroby(int rokVyroby) {
        this.rokVyroby = rokVyroby;
    }
}
