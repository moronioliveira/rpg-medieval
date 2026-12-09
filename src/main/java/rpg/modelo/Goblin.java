package rpg.modelo;

public class Goblin extends Personagem{

    public Goblin(String nome){
        super(nome, 40, 6);
    }

    @Override
    public String grito(){
        return "HIHIHI";
    }
}
