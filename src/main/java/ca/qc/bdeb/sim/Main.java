package ca.qc.bdeb.sim;

import javax.crypto.spec.PSource;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // pas uathorisé
        // Superhero s1 = new Superhero();

        Superman s1 = new Superman(25);
        Ironman i0 = new Ironman(12,"lol lol ");
        Hulk h0 = new Hulk(40);

        System.out.println();

        //****************************

        ArrayList<Superhero> superheroes = new ArrayList<>();
        superheroes.add(s1);
        superheroes.add(i0);
        superheroes.add(new Hulk(50));

        ArrayList<Vilain> vilains = new ArrayList<>();
        vilains.add(new Vilain("loki", 10));
        vilains.add(new Vilain("Venim", 12));





    }
}