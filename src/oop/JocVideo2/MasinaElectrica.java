package oop.JocVideo2;
/*
Cerința 3: Clasa derivată MasinaElectrica
Creează clasa MasinaElectrica care extinde (moștenește) clasa Masina.
Atribut (private):
baterie (de tip int) – nivelul bateriei, exprimat în procente.
Constructor:
Primește marca, model, viteza, combustibil și baterie.
Inițializează atributele comune folosind constructorul clasei părinte.
Metode – Suprascriere / Polimorfism:
Suprascrie metoda condu(int distanta).
Pentru fiecare 10 km parcurși, mașina electrică consumă 2% baterie.
Dacă are suficientă baterie:
scade bateria corespunzător;
afișează:
"[Marca] [Model] a parcurs [distanta] km folosind bateria. Baterie rămasă: [baterie]%."
Dacă nu are suficientă baterie:
afișează:
"[Marca] [Model] nu are suficientă baterie pentru această distanță. Folosește modul de rezervă!"
execută metoda condu moștenită din clasa părinte folosind super.
 */
public class MasinaElectrica extends Masina {
    private int baterie;
    public MasinaElectrica(String marca, String model, int viteza, int combustibil) {
        super(marca, model, viteza, combustibil);
        this.baterie= baterie;
    }

    @Override
    public void condu(int distanta) {
        super.condu(distanta);
        if(baterie>2){
        baterie=baterie-2*distanta%10;
        System.out.println(getMarca()+" "+getModel()+" a parcurs "+distanta+" km folosind bateria. Baterie rămasă: "+baterie+"%.");
        }
        else {
            System.out.println(getMarca()+" "+getModel()+" nu are suficientă baterie pentru această distanță. Folosește modul de rezervă!");
        }
    }
}
