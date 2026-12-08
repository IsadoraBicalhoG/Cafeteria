package br.edu.ifnmg.cafeteria.modelo;

import java.io.Serializable;

/**
 * Classe base abstrata para todos os produtos do cardápio da cafeteria.
 * Implementa Serializable para permitir a persistência em arquivo binário (.dat).
 */
public abstract class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String codigo;
    private String nome;
    private double precoBase;

    public Produto(String codigo, String nome, double precoBase) {
        this.codigo = codigo != null ? codigo.trim() : "";
        this.nome = nome != null ? nome.trim() : "";
        this.precoBase = precoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome != null ? nome.trim() : "";
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    /**
     * Calcula o preço final de venda aplicando a regra específica de cada subclasse (polimorfismo).
     */
    public abstract double calcularPrecoFinal();

    /**
     * Retorna o tipo legível do produto (ex.: "Bebida" ou "Comida").
     */
    public abstract String getTipo();

    /**
     * Retorna o detalhe específico do produto formatado para exibição na JTable.
     */
    public abstract String getDetalhe();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s - %s) - Base: R$ %.2f | Final: R$ %.2f",
                codigo, nome, getTipo(), getDetalhe(), precoBase, calcularPrecoFinal());
    }
}
