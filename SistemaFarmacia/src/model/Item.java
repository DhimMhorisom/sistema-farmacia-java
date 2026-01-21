package model;

public class Item {
    private int codigo;
    private String nome;
    private int quantidade;
    private String tipoEmbalagem;

    public Item(String nome, int quantidade, String tipoEmbalagem) {
        this.setNome(nome);
        this.setQuantidade(quantidade);
        this.setTipoEmbalagem(tipoEmbalagem);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipoEmbalagem() {
        return tipoEmbalagem;
    }

    public void setTipoEmbalagem(String tipoEmbalagem) {
        this.tipoEmbalagem = tipoEmbalagem;
    }
}
