public class Main {
    public static void main(String[] args){

        Automobil automobil = new Automobil("Mazda", "CX-5", 2015, "OS5698D", 20, true, 30, 10);


        automobil.upali();
        automobil.ubrzaj();
        automobil.upali();
        automobil.uspori();
        automobil.ugasi();
        automobil.ubrzaj();
        automobil.uspori();
    }
}
