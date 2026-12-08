
package devisate.devisateconstrucoes;

public class Equipamento {

    private int id;
    private String nome;
    private String descricao;
    private String categoria;
    private String marca;
    private String modelo;
    private String imagem;
    private int disponivel;
    private int total;
    private double preco;
    private double precoPromocional;

    public Equipamento(int id, String nome, String descricao,
                       String categoria, String marca,
                       String modelo, String imagem,
                       int disponivel, int total,
                       double preco, double precoPromocional) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.marca = marca;
        this.modelo = modelo;
        this.imagem = imagem;
        this.disponivel = disponivel;
        this.total = total;
        this.preco = preco;
        this.precoPromocional = precoPromocional;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getImagem() {
        return imagem;
    }

    public int getDisponivel() {
        return disponivel;
    }

    public int getTotal() {
        return total;
    }

    public double getPreco() {
        return preco;
    }

    public double getPrecoPromocional() {
        return precoPromocional;
    }
}
