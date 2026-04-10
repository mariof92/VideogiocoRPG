package GiocoRPG;

public class Personaggio {
    private String nome;
    private int hp;
    private int attacco;
    private int difesa;
    private int esperienza;
    private int velocita;
    private int probabilitaCritico;

    public Personaggio(String  nome, int hp, int attacco,
                       int difesa, int esperienza, int velocita, int probabilitaCritico) {
        this.nome = nome;
        this.hp = hp;
        this.attacco = attacco;
        this.difesa = difesa;
        this.esperienza = esperienza;
        this.velocita = velocita;
        this.probabilitaCritico = probabilitaCritico;
    }

    public boolean isVivo() {

        return hp > 0;
    }

    public void subisciDanno(int danno) {
        hp -= danno;
        System.out.println(nome + " ha subito " + danno + " danni");
        if (hp <= 0) {
            System.out.println(nome + " ha 0 hp");
        } else {
            System.out.println(nome + " ha " + hp + " hp");
        }
    }

    public int getEsperienza() {

        return esperienza;
    }

    public void setEsperienza(int esperienza) {

        this.esperienza = esperienza;
    }

    public void guadagnaEsperienza(int exp) {
        esperienza += exp;
        System.out.println(nome + " ha guadagnato " + exp + " di exp");
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }


    public int getHp() {

        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttacco() {
        return attacco;
    }

    public void setAttacco(int attacco) {
        this.attacco = attacco;
    }

    public int getDifesa() {
        return difesa;
    }

    public void setDifesa(int difesa) {
        this.difesa = difesa;
    }


    public int getVelocita() {
        return velocita;
    }

    public void setVelocita(int velocita) {
        this.velocita = velocita;
    }

    public int getProbabilitaCritico() {
        return probabilitaCritico;
    }

    public void setProbabilitaCritico(int probabilitaCritico) {
        this.probabilitaCritico = probabilitaCritico;
    }
}
