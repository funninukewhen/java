package oop.JocVideo2;
/*
Cerința 1: Clasa de bază Masina

Creează o clasă concretă numită Masina, care va reprezenta baza pentru orice mașină din sistem.

Atribute (private):

marca (de tip String) – marca mașinii.
model (de tip String) – modelul mașinii.
viteza (de tip int) – viteza curentă a mașinii, în km/h.
combustibil (de tip int) – nivelul actual de combustibil, exprimat în procente.

Constructor:

Un constructor care primește și inițializează toate cele patru atribute.

Metode:

Metode de tip Getter pentru marca, model, viteza și combustibil.
accelereaza(int valoare):
Crește viteza mașinii cu valoarea primită și afișează mesajul:
"[Marca] [Model] accelerează cu [valoare] km/h. Viteza curentă: [viteza] km/h."
franeaza(int valoare):
Scade viteza mașinii cu valoarea primită. Viteza nu poate deveni mai mică de 0. Afișează:
"[Marca] [Model] frânează cu [valoare] km/h. Viteza curentă: [viteza] km/h."

condu(int distanta):
Reprezintă deplasarea normală a mașinii. Pentru fiecare 10 km parcurși, mașina consumă 1% combustibil.

Combustibilul nu poate deveni mai mic de 0.

Afișează mesajul:
"[Marca] [Model] a parcurs [distanta] km. Combustibil rămas: [combustibil]%."
*/
public class Masina {
    private String marca;
    private String model;
    private int viteza;
    private int combustibil;

    public Masina(String marca, String model, int viteza, int combustibil) {
        this.marca= marca;
        this.model= model;
        this.viteza= viteza;
        this.combustibil= combustibil;
    }

    public String getMarca() {
        return marca;
    }

    public String getModel() {
        return model;
    }

    public int getViteza() {
        return viteza;
    }

    public int getCombustibil() {
        return combustibil;
    }
    public void accelereaza(int valoare){
        viteza=viteza+valoare;
        System.out.println(marca+" "+model+" accelereaza cu "+valoare+" km/h"+" Viteza curentă: "+viteza+"km/h.");
    }
    public void franeaza(int valoare){
        viteza=viteza-valoare;
        if(viteza<0){
            viteza=0;
        }
        System.out.println(marca+" "+model+" frânează cu "+valoare+" km/h. Viteza curentă: "+viteza+"km/h.");
    }
    public void condu(int distanta){
        if(distanta%10==0){
            combustibil=combustibil-distanta%10;
        }
        if(combustibil<0){
            combustibil=0;
        }
        System.out.println(marca+" "+model+" a parcurs "+distanta+" km. Combustibil rămas: "+combustibil+"%.");
    }
}
