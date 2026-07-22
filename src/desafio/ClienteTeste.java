package desafio;

public class ClienteTeste {

    public static void main (String main[]) {

        Produto p1 = new Produto("Mouse", 100.00);
        Produto p2 = new Produto("Teclado", 200.00);
        Produto p3 = new Produto("Monitor", 500.00);
        Produto p4 = new Produto("Gabinete", 250.00);

        Item i1 = new Item(1, p1);
        Item i2 = new Item(1, p2);
        Item i3 = new Item(1, p3);
        Item i4 = new Item(1, p4);

        Compra c1 = new Compra();
        Compra c2 = new Compra();

        c1.adicionaItem(i1);
        c1.adicionaItem(i2);
        c1.adicionaItem(i3);
        c1.adicionaItem(i4);

        c2.adicionaItem(i1);
        c2.adicionaItem(i2);
        c2.adicionaItem(i3);
        c2.adicionaItem(i4);

        Cliente cl1 = new Cliente ("Jeniffer");

        cl1.adicionaCompra(c1);
        cl1.adicionaCompra(c2);

        System.out.println(cl1.calculaTotalCompras());
    }
}
