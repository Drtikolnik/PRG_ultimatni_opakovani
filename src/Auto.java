import java.util.*;

public class Auto extends Vozidlo{
    Scanner sc = new Scanner(System.in);

    private int pocetDveri;

    public Auto() {
        super();
        System.out.println("Počet dveří:");
        this.pocetDveri = sc.nextInt();
        sc.nextLine();
    }

    public String toString(){
        return "SPZ: " +getSpz()+ ", Výrobce: " +getVyrobce()+ ", Model: " +getModel()+ ", Rok výroby: " +getRokVyroby()+ ", Počet dveří: " +getPocetDveri();
    }














    public int getPocetDveri() {
        return pocetDveri;
    }

    public void setPocetDveri(int pocetDveri) {
        this.pocetDveri = pocetDveri;
    }
}
