
package devisate.devisateconstrucoes;

public class Cliente {

    private int id;
    private String nome;
    private String email;
    private String perfil;
    private boolean ativo;
    private String documento;
    private String telefone;
    private String cidade;
    private String estado;
    private long totalAtivos;
    private long totalGerentes;

    public Cliente(int id, String nome, String email,
                   String perfil, boolean ativo,
                   String documento, String telefone,
                   String cidade, String estado,
                   long totalAtivos, long totalGerentes) {

        this.id = id;
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
        this.ativo = ativo;
        this.documento = documento;
        this.telefone = telefone;
        this.cidade = cidade;
        this.estado = estado;
        this.totalAtivos = totalAtivos;
        this.totalGerentes = totalGerentes;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPerfil() {
        return perfil;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String getDocumento() {
        return documento;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public long getTotalAtivos() {
        return totalAtivos;
    }

    public long getTotalGerentes() {
        return totalGerentes;
    }
}
