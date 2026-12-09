package rpg;

import rpg.modelo.Goblin;
import rpg.modelo.Heroi;
import rpg.modelo.Orc;
import rpg.modelo.Personagem;

public class Main {
    public static void main(String[] args) {

        Personagem[] personagens = {
                new Heroi("Arthur"),
                new Orc("Zombod"),
                new Goblin("Fynt"),
        };

        Personagem heroi = personagens[0];
        heroi.atacar(personagens[1]);
        System.out.println(personagens[1].getVida());

        Personagem orc = personagens[1];
        orc.atacar(personagens[0]);
        System.out.println(personagens[0].getVida());

        for(Personagem p : personagens){
            System.out.println(p.grito());
        }
    }
}
