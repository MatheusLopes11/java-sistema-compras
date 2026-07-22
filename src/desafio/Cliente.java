package desafio;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    String nome;

    List<Compra> compras = new ArrayList<>();

    public Cliente (String nome){
        this.nome = nome;
    }

    public void adicionaCompra(Compra compra){
        compras.add(compra);
    }

    public Double calculaTotalCompras(){
        Double total = 0.0;

        for(Compra compra : compras){
            total += compra.calculaTotalCompra();
        }

        return total;
    }

    public String getNome(){
        return nome;
    }

}
