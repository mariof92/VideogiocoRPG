package GiocoRPG;

import java.util.Random;

public class Combattimento {
    Random random = new Random();

    public int calcolaDanno(int attacco, int difesa, int probabilitaCritico) {
        int danno = attacco - difesa;
        danno += random.nextInt(10);
        if (danno < 1) {
            danno = 1;
        }
        if (random.nextInt(100) < probabilitaCritico) {
            danno = danno * 2;
            System.out.println("Colpo critico!");
        }
        return danno;
    }

    public void iniziaCombattimento(Personaggio p, Nemico n) {
        if (p.getVelocita() > n.getVelocita()) {
            System.out.println(p.getNome() + " attacca per primo");
        } else {
            System.out.println(n.getNome() + " attacca per primo");
        }
        do {
            if (p.getVelocita() > n.getVelocita()) {
                int turnoPersonaggio = calcolaDanno(p.getAttacco(), n.getDifesa(), p.getProbabilitaCritico());
                n.subisciDanno(turnoPersonaggio);
                if (n.isVivo() == false) {
                    System.out.println("Ha vinto " + p.getNome());
                } else {
                    int turnoNemico = calcolaDanno(n.getAttacco(), p.getDifesa(), n.getProbabilitaCritico());
                    p.subisciDanno(turnoNemico);
                }
            } else {
                int turnoNemico = calcolaDanno(n.getAttacco(), p.getDifesa(), n.getProbabilitaCritico());
                p.subisciDanno(turnoNemico);
                if (p.isVivo() == false) {
                    System.out.println("Ha vinto " + n.getNome());
                } else {
                    int turnoPersonaggio = calcolaDanno(p.getAttacco(), n.getDifesa(), p.getProbabilitaCritico());
                    n.subisciDanno(turnoPersonaggio);
                }
            }
        } while (p.getHp() > 0 && n.getHp() > 0);

        if (!n.isVivo()) {
            p.guadagnaEsperienza(n.getExpRicompensa());
            System.out.println(p.getNome() + " ha " + p.getEsperienza() + " punti esperienza");
        }
    }
}
