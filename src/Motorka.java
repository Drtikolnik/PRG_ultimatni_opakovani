import java.util.*;

public class Motorka extends Vozidlo{
    Scanner sc = new Scanner(System.in);

    private String typMotoru;

    public Motorka() {
        super();
        System.out.println("Typ motoru:");
        this.typMotoru = sc.nextLine();
    }

    public String toString(){
        return "SPZ: " +getSpz()+ ", Výrobce: " +getVyrobce()+ ", Model: " +getModel()+ ", Rok výroby: " +getRokVyroby()+ ", Typ Motoru: " +getTypMotoru();
    }














    public String getTypMotoru() {
        return typMotoru;
    }

    public void setTypMotoru(String typMotoru) {
        this.typMotoru = typMotoru;
    }
}
