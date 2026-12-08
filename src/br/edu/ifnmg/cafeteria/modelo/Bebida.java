package br.edu.ifnmg.cafeteria.modelo;

/**
 * Subclasse especializada para bebidas da cafeteria.
 * Regra polimórfica: bebidas com volume acima de 500 ml recebem acréscimo de R$ 2,00 (copo grande).
 */
public class Bebida extends Produto {

    private static final long serialVersionUID = 1L;
    private static final double TAXA_COPO_GRANDE = 2.00;
    private static final int LIMITE_ML_GRANDE = 500;

    private int volumeMl;

    public Bebida(String codigo, String nome, double precoBase, int volumeMl) {
        super(codigo, nome, precoBase);
        this.volumeMl = volumeMl;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        this.volumeMl = volumeMl;
    }

    @Override
    public double calcularPrecoFinal() {
        if (volumeMl > LIMITE_ML_GRANDE) {
            return getPrecoBase() + TAXA_COPO_GRANDE;
        }
        return getPrecoBase();
    }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public String getDetalhe() {
        return volumeMl + " ml";
    }
}
