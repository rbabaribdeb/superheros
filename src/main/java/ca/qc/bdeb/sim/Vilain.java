package ca.qc.bdeb.sim;

/**
 *
 * Vilain qu'un super hero peut attaquer ...
 */
public class Vilain {
    private String nom;
    private int forceDeDefence;

    public Vilain(String nom, int age) {
        this.nom = nom;
        this.forceDeDefence = age;
    }

    public String getNom() {
        return nom;
    }

    public int getForceDeDefence() {
        return forceDeDefence;
    }

}
