package rpg.modelo;

public class Heroi  extends Personagem{

    private static final int LIMITE = 100;

    public Heroi(String nome){
        super(nome, 100, 12);
    }

    @Override
    public String grito(){
        return "Por Aldor!";
    }

    public void curar(int pontos){
        if (estaVivo() && pontos > 0){
            restaurar(pontos, LIMITE);
        }
    }

}
