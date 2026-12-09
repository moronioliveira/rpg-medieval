package rpg;

import rpg.modelo.Heroi;

public class Main {
    public static void main(String[] args){
        Heroi arthur = new Heroi("Arthur");
        Heroi elsa = new Heroi("Elsa");

        while (elsa.estaVivo() && arthur.estaVivo()){
            arthur.atacar(elsa);
            arthur.curar(3);
            elsa.atacar(arthur);
            elsa.curar(2);
            System.out.println(arthur.getNome() + arthur.getVida());
            System.out.println(elsa.getNome() + elsa.getVida());
        }
    }
}
