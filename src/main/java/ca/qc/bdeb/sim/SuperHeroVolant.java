package ca.qc.bdeb.sim;

/**
 * SuperHeroVolant bla bla
 */
public abstract class SuperHeroVolant extends Superhero {

    protected boolean estEnVol;

    /**
     * Constructeur ...
     *
     * @param non
     * @param couleur
     * @param forceAtaque
     * @param phraseMoqueuse
     */
    public SuperHeroVolant(String non, String couleur, int forceAtaque, String phraseMoqueuse) {
        super(non, couleur, forceAtaque, phraseMoqueuse);
        this.estEnVol = false;
    }


    /**
     * Méthode s'envoler met le boolean estEnVol à true ...
     */
    public void envoler() {
        if (!estEnVol) {
            System.out.println(this.non + "s' envole ");
            estEnVol = true;
        }


    }


    public void atterir() {
        if (estEnVol) {
            System.out.println(this.non + "atterit!! ");
            estEnVol = false;
        }


    }


}
