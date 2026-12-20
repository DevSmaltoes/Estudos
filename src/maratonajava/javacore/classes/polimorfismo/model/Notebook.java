package maratonajava.javacore.classes.polimorfismo.model;

public class Notebook extends Computador{
    private static final double IMPOSTO = 0.5;
    private int VidaUtil;

    public Notebook(String nome, double valor, int VidaUtil) {
        super(nome, valor);
        this.VidaUtil = VidaUtil;
    }

    @Override
    public double Imposto() {
        return this.valor * IMPOSTO;
    }

    public int getVidaUtil() {
        return VidaUtil;
    }

    public void setVidaUtil(int vidaUtil) {
        VidaUtil = vidaUtil;
    }
}
