package desafio;

import java.util.ArrayList;
import java.util.List;

public class Compra {

    List<Item> compra = new ArrayList<>();

    public void adicionaItem(Item item) {
        this.compra.add(item);
    }

    public Double calculaTotalCompra(){
        Double totalCompra = 0.0;

        for(Item item : compra) {
            totalCompra += item.getQuantidadeProdutos() * item.getPrecoProduto();
        }

        return totalCompra;
    }

    public List<String> mostrarItens() {
        List<String> itens = new ArrayList<>();

        for (Item item : compra) {
            itens.add(item.getNomeProduto());
        }

        return itens;
    }

}

