package rpg.modelo;

public class Orc extends Personagem {

    public Orc(String nome){
        super(nome, 200, 10);
    }

    @Override
    public String grito(){
        return "GRAAAH";
    }

    @Override
    public void atacar(Personagem alvo){
        alvo.receberDano( getAtaque() + getAtaque() / 2 );
    }
}
