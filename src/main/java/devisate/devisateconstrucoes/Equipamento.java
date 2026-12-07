package devisate.devisateconstrucoes;

public class Equipamento {

    private int id;
    private String nome;
    private String descricao;
    private String categoria;
    private String marca;
    private String modelo;
    private String codigo;
    private int disponivel;
    private double preco;

    public Equipamento(int id, String nome, String descricao,
                       String categoria, String marca,
                       String modelo, String codigo,int disponivel, double preco) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.marca = marca;
        this.modelo = modelo;
        this.codigo = codigo;
        this.disponivel = disponivel;
        this.preco = preco;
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

    public String getCodigo() {
        return codigo;
    }
    public int getDisponivel() {
        return disponivel;
    }
    public double getPreco() {
        return preco;
    }
}