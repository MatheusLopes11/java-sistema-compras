package desafio;

public class Item {

    final private Integer quantidadeProdutos;
    final private Produto produto;

    public Item(Integer quantidadeProdutos, Produto produto){
        this.quantidadeProdutos = quantidadeProdutos;
        this.produto = produto;
    }

    public Integer getQuantidadeProdutos(){
        return quantidadeProdutos;
    }

    public Double getPrecoProduto(){
        return produto.getPreco();
    }

    public String getNomeProduto(){
        return produto.getNome();
    }
}
