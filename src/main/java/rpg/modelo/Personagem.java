package rpg.modelo;

public abstract class Personagem {
    private String nome;
    private int vida;
    private int ataque;

    public Personagem(String nome, int vida, int ataque){
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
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

    public void atacar(Personagem alvo){
        alvo.receberDano(ataque);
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

    public abstract String grito();

    protected void restaurar(int pontos, int limite){
    this.vida += pontos;
    this.vida = Math.min(vida, limite);
    }
}

