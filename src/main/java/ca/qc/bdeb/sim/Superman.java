package ca.qc.bdeb.sim;

public class Superman extends SuperHeroVolant{


    /**
     * Constructeur ...
     *
     * @param forceAtaque
     */
    public Superman(int forceAtaque) {
        super("SuperMan",
                "Bleu",
                forceAtaque,
                "Mon père court plus vite que le tiens!"
        );
    }


    @Override
    public void effetSpecial() {
        System.out.println("Yeux aux lasers");
    }
}
