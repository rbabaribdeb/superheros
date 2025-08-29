package ca.qc.bdeb.sim;

import javax.crypto.spec.PSource;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // pas uathorisé
        // Superhero s1 = new Superhero();

        Superman s1 = new Superman(25);

        Ironman i0 = new Ironman(12,"lol lol ");
        Superhero i1 = new Ironman(15,"....");
        SuperHeroVolant i2 = new Ironman(18,"...."); i2 = new Ironman(15,"....");


       i0.envoler();
      //  i1.envoler(); erreur

        System.out.println();
    }
}