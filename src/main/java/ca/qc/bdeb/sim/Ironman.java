package ca.qc.bdeb.sim;

public class Ironman extends SuperHeroVolant{
    /**
     * Constructeur ...
     *

     * @param forceAtaque
     * @param phraseMoqueuse
     */
    public Ironman(int forceAtaque, String phraseMoqueuse) {
        super("Ironman", "jaune", forceAtaque, phraseMoqueuse);
    }

    @Override
    public void effetSpecial() {
        if (estEnVol)
            atterir();
        else
            envoler();
        moquer();
    }
}
