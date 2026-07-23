public class Automobil {
    
    private String Marka;
    private  String Model;
    private int godinaProizvodnje;
    private String registracijskaOznaka;
    private int trenutnaBrzina;
    private boolean upaljen;
    private int ubrzanje;
    private int uspori1;





    public  Automobil(String Marka, String Model, int godinaProizvodnje, String registracijskaOznaka, int trenutnaBrzina, boolean upaljen, int ubrzanje, int uspori1){
        this.Marka = Marka;
        this.Model = Model;
        this.godinaProizvodnje = godinaProizvodnje;
        this.registracijskaOznaka = registracijskaOznaka;
        this.trenutnaBrzina = trenutnaBrzina;
        this.upaljen = false;
        this.ubrzanje = ubrzanje;
        this.uspori1 = uspori1;
    }
    public int getuspori1(){
        return uspori1;
    }
    public void setuspori1(int uspori1){
        this.uspori1 = uspori1;
    }
    public int getubrzanje(){
        return ubrzanje;
    }
    public void setubrzanje(int ubrzanje ){
        this.ubrzanje = ubrzanje;
    }
    public String getMarka(){
        return Marka;
    }
    public void setMarka(String Marka){
        this.Marka = Marka;
    }
    public String Model(){
        return Model;
    }
    public void setModel(String Model){
        this.Model = Model;
    }
    public int getgodinaProizvodnje(){
        return godinaProizvodnje;
    }
    public void setgodinaProizvodnje(int godinaProizvodnje){
        this.godinaProizvodnje = godinaProizvodnje;
    }
    public String getregistracijskaOznaka(){
        return  registracijskaOznaka;
    }
    public void setregistracijskaOznaka(String registracijskaOznaka){
        this.registracijskaOznaka = registracijskaOznaka;
    }
    public int gettrenutnaBrzina(){
        return trenutnaBrzina;
    }
    public void settrenutnaBrzina(int trenutnaBrzina){
        this.trenutnaBrzina = trenutnaBrzina;
    }
    public boolean isUpaljen(){
        return upaljen;
    }
    public void setUpaljen(boolean upaljen){
        this.upaljen = false;
    }
    public void upali(){
        if(upaljen){
            System.out.println("Automobil je vec upaljen.");
        }else {
            upaljen = true;
            System.out.println("Automobil se pali.");
        }
    }
    public void ugasi(){
        if (trenutnaBrzina > 0){
            System.out.println("Auto je u pokretu i ne moze se ugasiti dok brzina ne bude 0km/h.");
        }
        else if(!upaljen){
            System.out.println("Automobil se gasi.");
        }else {
            upaljen  = false;
            System.out.println("Automobil je vec ugasen.");
        }
    }

    public void ubrzaj( ){
        if(!upaljen){
            System.out.println("Automobil je ugasen i ne moze ubrzati.");
        }
        else {
            upaljen = true;
            trenutnaBrzina = trenutnaBrzina + ubrzanje;
            System.out.println("Automobil je ubrzao za " + ubrzanje + "km/h i sada je njegova brzina " + trenutnaBrzina+ "km/h.");
        }
        }
        public void uspori(){
        if(!upaljen){
            System.out.println("Automobil je ugasen i ne moze usporiti");
        }else{
            upaljen = false;

            trenutnaBrzina = trenutnaBrzina - uspori1;
            System.out.println("Automobil usporava za " + uspori1 + " i njegova brzina je " + trenutnaBrzina + "hm/h.");
        }
        }


        }

    
