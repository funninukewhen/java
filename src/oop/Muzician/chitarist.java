package oop.Muzician;

public class chitarist extends Muzician {
    private int corzi;

    public chitarist(String nume, int varsta, int energie, int reputatie, int corzi) {
        super(nume, varsta, energie, reputatie);
        this.corzi = corzi;
    }

    @Override
    public void canta() {
        super.canta();
        int energie;
        int reputatie;
        if(getEnergie()>=20&&corzi>=6) {
            energie = getEnergie() - 20;
            reputatie = getReputatie() +10;
            System.out.println(getNume() + " face un SOLO DE CHITARĂ! Energie: "+energie+", Reputație: "+reputatie+'.');
        }
        else{
            System.out.println(getNume()+" nu poate face solo-ul. Cântă normal.");
        }
    }
}
