package oop.Muzician;

public class TrupaRock {
        private String nume;
        private Muzician[] membri;
        private int popularitate;

        public TrupaRock(String nume, Muzician[] membri, int popularitate) {
            this.nume = nume;
            this.membri = membri;
            this.popularitate = popularitate;
        }

        public void sustineConcert() {
            for (Muzician membru : membri) {
                membru.canta();
            }
            popularitate += 10;
            if (popularitate > 100) {
                popularitate = 100;
            }
            System.out.println("Concertul trupei " + nume + " s-a încheiat. Popularitate: " + popularitate + ".");
        }

        public void odihnesteMembrii() {
            for (Muzician membru : membri) {
                membru.odihneste();
            }
            System.out.println("Toți membrii trupei " + nume + " s-au odihnit.");
        }

        public Muzician celMaiPopularMembru() {
            Muzician cautat = membri[0];
            for (Muzician membru : membri) {
                if (membru.getReputatie() > cautat.getReputatie()) {
                    cautat = membru;
                }
            }
            return cautat;
        }

        public void schimbaMuzician(int i, Muzician muzicianNou) {
            if (i < 0 || i >= membri.length) {
                System.out.println("Index invalid. Muzicianul nu a fost schimbat.");
                return;
            }
            membri[i] = muzicianNou;
            System.out.println("Muzicianul de pe poziția " + i + " a fost schimbat.");
        }
    }
