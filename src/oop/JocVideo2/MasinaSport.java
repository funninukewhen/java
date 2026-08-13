package oop.JocVideo2;
/*
Creează clasa MasinaSport care extinde (moștenește) clasa Masina.
Atribut (private):
boost (de tip int) – numărul de utilizări disponibile pentru sistemul de boost.
Constructor:
Primește marca, model, viteza, combustibil și boost.
Folosește constructorul clasei părinte (super) pentru a inițializa atributele comune.
Metode – Suprascriere / Polimorfism:
Suprascrie metoda accelereaza(int valoare).
Dacă mai are cel puțin un boost disponibil:
boost scade cu 1;
viteza crește cu valoare * 2;
afișează:
"[Marca] [Model] folosește BOOST! Viteza crește cu [valoare * 2] km/h. Viteza curentă: [viteza] km/h."
Dacă nu mai are boost disponibil:
afișează:
"[Marca] [Model] nu mai are boost. Accelerează normal."
execută metoda de accelerare normală moștenită din clasa părinte, folosind super.
 */

public class MasinaSport extends Masina {
    private int boost;
    public MasinaSport(String marca, String model, int viteza, int combustibil, int boost) {
        super(marca, model, viteza, combustibil);
        this.boost=boost;
    }

    @Override
    public void accelereaza(int valoare) {
        super.accelereaza(valoare);
        int viteza=this.getViteza();
        if(boost>=1){
            boost=boost-1;
            viteza += valoare * 2;
            System.out.println(getMarca()+" "+getModel()+" folosește BOOST! Viteza crește cu "+valoare*2+" km/h. Viteza curentă: "+getViteza()+"km/h.");
        }
        else{
            System.out.println(getMarca()+" "+getModel()+" nu mai are boost. Accelerează normal");
        }
    }
}
