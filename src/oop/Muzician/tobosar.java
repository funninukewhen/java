package oop.Muzician;

public class tobosar extends Muzician{
    private int ritm;
    public tobosar(String nume, int varsta, int energie, int reputatie, int ritm) {
        super(nume, varsta, energie, reputatie);
        this.ritm=ritm;
    }

    @Override
    public void canta() {
        super.canta();
        int energie;
        int reputatie;
        if(getEnergie()>=30&&ritm>=50){
            energie=getEnergie()-30;
            ritm=ritm-10;
            reputatie=getReputatie()+15;
            System.out.println(getNume()+" începe un DRUM SOLO! Energie: "+energie+" , " + "ritm: "+ritm+" ,Reputație: "+reputatie+'.');
        }
        else{
            System.out.println(getNume()+ "nu poate face un drum solo. Cântă normal.");
        }
    }
}
