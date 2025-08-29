package ca.qc.bdeb.sim;
/**
 * Class abstraite : pour empecher ls création d'objets
 */
public abstract class Superhero {
    // Parametres
    /**
     * nom du super héro
     */
    protected String non;
    protected String couleur; /** couleur du super héro */
    protected int forceAtaque;
    protected String phraseMoqueuse;

    // Constructeurs

    /**
     * Constructeur
     * @param non nom du superhero
     * @param couleur du couleur superhero
     * @param forceAtaque forceAtaque du superhero
     * @param phraseMoqueuse phraseMoqueuse du superhero
     */
    public Superhero(String non, String couleur, int forceAtaque, String phraseMoqueuse) {
        this.non = non;
        this.couleur = couleur;
        this.forceAtaque = forceAtaque;
        this.phraseMoqueuse = phraseMoqueuse;
    }

    /**
     * Constructur de copie ...
     * @param superhero
     */
    public Superhero(Superhero superhero)
    {
        this.non = superhero.non;
        this.couleur = superhero.couleur;
        this.forceAtaque = superhero.forceAtaque;
        this.phraseMoqueuse = superhero.phraseMoqueuse;
    }

    // Méthodes ...
    public void moquer()
    {
        System.out.println(phraseMoqueuse);
    }

    public abstract void effetSpecial();

}
