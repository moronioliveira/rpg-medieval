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

    public void receberDano(int dano){
        if (dano > 0){
            this.vida -= dano;
            this.vida = Math.max(0, vida);
        }
    }

    public boolean estaVivo(){
        return vida > 0;
    }

    public void atacar(Heroi alvo){
        alvo.receberDano(ataque);
    }

    public void curar(int pontos){
        if (vida > 0){
            this.vida += pontos;
            this.vida = Math.min(vida, 100);
        }
    }
}
