package ca.qc.bdeb.sim;

public class Hulk extends Superhero{
    public Hulk(int forceAtaque) {
        super("Hulk", "vert", forceAtaque, "HULK FACHÉ ... ");
    }

    @Override
    public void effetSpecial() {
        moquer();
        System.out.println("SMESH!!!!!!!!");
    }
}
