import oop.Animal;
import oop.Dreptunghi;
import oop.JocVideo.Mag;
import oop.JocVideo.Personaj;
import oop.JocVideo.Razboinic;
import oop.JocVideo2.Masina;
import oop.JocVideo2.MasinaElectrica;
import oop.JocVideo2.MasinaSport;
import oop.Muzician.Muzician;
import oop.Muzician.TrupaRock;
import oop.Muzician.chitarist;
import oop.Muzician.tobosar;
import oop.NrComplex;
import oop.Patrat;

import static oop.NrComplex.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
void main() {
    /*Animal a1=new Animal("Cal");
    System.out.println(a1.nume);
    Animal a2=new Animal("Capra", 3, true, "ierbivor", "bee");
    System.out.println(a2.nume+" "+a2.nrMembre+" "+a2.hasBlana+" "+a2.tip);
    a2.scoateSunet();
    NrComplex r1=new NrComplex(5, 3);
    NrComplex r2=new NrComplex(4, 9);
    NrComplex r3=new NrComplex();
    Dreptunghi d1=new Dreptunghi("dreptunghi",4 , 5);
    Patrat p1=new Patrat("patrat", 4.4);
    System.out.println(d1.CalculeazaAria());
    d1.afiseaza();
    System.out.println(p1.CalculeazaAria());
    p1.afiseaza();
    r3.setReal(7);
    r3.setImaginar(4);
    System.out.println(Suma(r1, r2));
    System.out.println(Scadere(r1, r2));
    System.out.println(Inmultire(r1, r2));
    System.out.println(Impartire(r1, r2));
    System.out.println(Modul(r3));
    System.out.println(Conjugat(r3));
    Personaj gigi = new Personaj("Gigi Săteanul", 1, 50);
    Razboinic arthur = new Razboinic("Arthur", 5, 120, 30);
    Mag merlin = new Mag("Merlin", 5, 80, 10);

    arthur.ataca(gigi);
    System.out.println();

    merlin.ataca(arthur);
    System.out.println();

    arthur.ataca(gigi);
    System.out.println();

    gigi.vindeca(20);
    Masina gigi = new Masina("Ford", "kuga",40, 100 );
    MasinaSport ar= new MasinaSport("Porsche", "911", 50, 90, 2 );
    MasinaElectrica mer= new MasinaElectrica("Tesla", "T3", 30, 75);

    gigi.accelereaza(20);
    System.out.println();

    gigi.condu(30);
    System.out.println();


    ar.accelereaza(10);
    System.out.println();

    ar.condu(40);
    System.out.println();

    mer.accelereaza(10);
    System.out.println();

    mer.condu(50);
    System.out.println();*/
    Muzician alex = new Muzician("Alex", 25, 50, 20);
    chitarist slash = new chitarist("Slash", 30, 80, 40, 6);
    tobosar dave = new tobosar("Dave", 28, 90, 30, 70);

    Muzician[] membri = { alex, slash, dave };
    TrupaRock trupa = new TrupaRock("Rock Legends", membri, 50);

    System.out.println("=== Pasul 1: Primul concert ===");
    trupa.sustineConcert();

    System.out.println("=== Pasul 2: Al doilea concert ===");
    trupa.sustineConcert();

    System.out.println("=== Pasul 3: Odihna ===");
    trupa.odihnesteMembrii();

    System.out.println("=== Pasul 4: Cel mai popular membru ===");
    Muzician celMaiPopular = trupa.celMaiPopularMembru();
    System.out.println("Cel mai popular membru este: " + celMaiPopular.getNume());
    System.out.println("Reputatie: " + celMaiPopular.getReputatie());

    System.out.println("=== Pasul 5: Schimbare membru ===");
    chitarist jimmy = new chitarist("Jimmy", 26, 100, 60, 6);
    trupa.schimbaMuzician(0, jimmy);

    System.out.println("=== Pasul 6: Al treilea concert (cu Jimmy) ===");
    trupa.sustineConcert();
}

