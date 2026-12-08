package br.edu.ifnmg.cafeteria.modelo;

/**
 * Subclasse especializada para comidas da cafeteria.
 * Regra polimórfica: comidas recebem acréscimo de 10% referente a preparo e embalagem.
 */
public class Comida extends Produto {

    private static final long serialVersionUID = 1L;
    private static final double FATOR_PREPARO = 1.10;

    private int pesoGramas;

    public Comida(String codigo, String nome, double precoBase, int pesoGramas) {
        super(codigo, nome, precoBase);
        this.pesoGramas = pesoGramas;
    }

    public int getPesoGramas() {
        return pesoGramas;
    }

    public void setPesoGramas(int pesoGramas) {
        this.pesoGramas = pesoGramas;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() * FATOR_PREPARO;
    }

    @Override
    public String getTipo() {
        return "Comida";
    }

    @Override
    public String getDetalhe() {
        return pesoGramas + " g";
    }
}
