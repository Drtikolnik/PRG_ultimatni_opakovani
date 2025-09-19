import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Vozidlo> vozidla = new ArrayList<>();

        for (boolean behZapisu=true;;behZapisu=true) {

            System.out.println("1 - zadat");
            System.out.println("2 - vypsat");
            System.out.println("3 - spz nejstaršího");
            System.out.println("4 - počty vozidel");
            System.out.println("5 - počet dveří celkem");
            System.out.println("6 - průměrné staří motorek a rok výroby té nejnovější");
            System.out.println("7 - vyhledání podle SPZ");
            System.out.println("8 - výpis výrobců");
            int vyber = sc.nextInt();
            sc.nextLine();

            switch (vyber) {
                case 1:
                    System.out.println("Jaké vozidlo?");
                    System.out.println("1 - auto");
                    System.out.println("2 - motorka");
                    int vyber2 = sc.nextInt();
                    sc.nextLine();
                    switch (vyber2) {
                        case 1:
                            vozidla.add(new Auto());
                            break;

                        case 2:
                            vozidla.add(new Motorka());
                            break;
                    }
                    break;


                case 2:
                    for (Vozidlo v : vozidla) {
                        System.out.println(v.toString()) ;
                        System.out.println();
                    }
                    break;


                case 3:
                    Vozidlo spzNejstarsiho = null;
                    for (Vozidlo v : vozidla) {
                        if (spzNejstarsiho == null || v.getRokVyroby() < spzNejstarsiho.getRokVyroby()) {
                            spzNejstarsiho = v;
                        }
                    }
                    System.out.println("SPZ nejstaršího vozidla je: " +spzNejstarsiho.getSpz());
                    break;


                case 4:
                    int pocetAut = 0;
                    int pocetMotorek = 0;
                    int pocetVozidel = 0;

                    for (Vozidlo v : vozidla) {
                        if(v instanceof Auto){
                            pocetAut++;
                        }
                    }
                    for (Vozidlo v : vozidla) {
                        if(v instanceof Motorka){
                            pocetMotorek++;
                        }
                    }
                    for (Vozidlo v : vozidla) {
                        if(v instanceof Auto || v instanceof Motorka){
                            pocetVozidel++;
                        }
                    }
                    System.out.println("Počet vozidel: " + pocetVozidel);
                    System.out.println("Počet aut: " + pocetAut);
                    System.out.println("Počet motorek: " + pocetMotorek);
                    break;


                case 5:
                    int pocetDveriCelkem = 0;
                    for (Vozidlo v : vozidla) {
                        if(v instanceof Auto){
                            pocetDveriCelkem = pocetDveriCelkem + ((Auto) v).getPocetDveri();
                        }
                    }
                    System.out.println("Celkový počet dveří: " + pocetDveriCelkem);
                    break;



                case 6:
                    Vozidlo rokVyrobyNejnovejsiMotorky = null;

                    int stariMotorek = 0;
                    double prumerneStariMotorek = 0;
                    int pocetMotorek2 = 0;
                    for (Vozidlo v : vozidla) {
                        if(v instanceof Motorka){
                            stariMotorek = stariMotorek + (2025 - v.getRokVyroby());
                            pocetMotorek2++;

                            if (rokVyrobyNejnovejsiMotorky == null || v.getRokVyroby() > rokVyrobyNejnovejsiMotorky.getRokVyroby()) {
                                rokVyrobyNejnovejsiMotorky = v;
                            }
                        }

                    }
                    prumerneStariMotorek = stariMotorek / pocetMotorek2;
                    System.out.println("Průměrné stáří motorek: " + prumerneStariMotorek);
                    System.out.println("Rok výroby nejnovější motorky: " + rokVyrobyNejnovejsiMotorky.getRokVyroby());
                    break;


                    case 7:
                        System.out.println("Zadej SPZ hledaného vozidla:");
                        String spzHledaneho = sc.nextLine();

                        for (Vozidlo v : vozidla) {
                            if(spzHledaneho.equals(v.getSpz())){
                                System.out.println(v.toString());
                            }
                        }
                        break;


                    case 8:

                        break;
            }



        }











    }
}