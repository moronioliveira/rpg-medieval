package rpg.modelo;

public class Heroi {
    String nome;
    int vida;
    int ataque;
    int mana;

    public Heroi(String nome){
        this.nome = nome;
        this.vida = 100;
        this.ataque = 12;
        this.mana = 30;
    }

    public String getNome(){
        return nome;
    }
    public int getVida(){
        return vida;
    }
    public int getAtaque(){
        return ataque;
    }
    public int getMana(){
        return mana;
    }
}
