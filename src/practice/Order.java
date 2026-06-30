package practice;

/**
 * Classe de dados simples. Use "Go to Declaration" (F12) a partir de OrderProcessor
 * para pular até aqui — isso exercita a navegação de código (nível 2).
 */
public class Order {

    private final String name;
    private final double price;
    private final int quantity;

    public Order(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // TODO[nivel-2]: use "Find in Files" (Ctrl+Shift+F) para achar todas as referências de getQuantity()
}
