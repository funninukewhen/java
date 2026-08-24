package oop.Muzician;
public class Muzician {
    private String nume;
    private int varsta;
    private int energie;
    private int reputatie;
    public Muzician(String nume, int varsta, int energie, int reputatie){
        this.nume= nume;
        this.varsta= varsta;
        this.energie= energie;
        this.reputatie= reputatie;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }

    public int getEnergie() {
        return energie;
    }

    public int getReputatie() {
        return reputatie;
    }

    public void canta(){
        if(energie>=10){
            System.out.println(nume+" cântă la concert. Energie rămasă: "+energie+'.');
        }
    }
    public void odihneste(){
        energie=energie+20;
        if(energie>100){
            energie=100;
        }
        System.out.println(nume+ " se odihnește. Energie curentă: "+energie+'.');
    }
    public void promoveaza(){
        reputatie=reputatie+5;
        System.out.println(nume+" și-a crescut reputația. Reputație: "+reputatie+'.');
    }
}
