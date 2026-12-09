package rpg;

import rpg.modelo.Heroi;

public class Main {
    public static void main(String[] args){
        Heroi arthur = new Heroi("Arthur");
        Heroi elsa = new Heroi("Elsa");

        System.out.println(arthur.getNome() + " " + arthur.getVida());
        System.out.println(elsa.getNome() +  " " + elsa.getVida());
    }
}
