package GiocoRPG;

import java.util.Random;

public class GestioneGioco {
    Random valoriCasuali = new Random();
    Personaggio p1 = new Personaggio("Mario",
            valoriCasuali.nextInt(50) + 80,
            valoriCasuali.nextInt(20) + 10,
            valoriCasuali.nextInt(15) + 5,
            0,
            valoriCasuali.nextInt(10) + 1,
            valoriCasuali.nextInt(49) + 1);
    Nemico n1 = new Nemico("Bowser",
            valoriCasuali.nextInt(50) + 80,
            valoriCasuali.nextInt(20) + 10,
            valoriCasuali.nextInt(15) + 5,
            valoriCasuali.nextInt(10) + 90,
            valoriCasuali.nextInt(10) + 1,
            valoriCasuali.nextInt(49) + 1);
    public void avvia() {
        Combattimento c = new Combattimento();
        c.iniziaCombattimento(p1, n1);
    }

}
