package practice;

import java.util.ArrayList;
import java.util.List;

/**
 * Mini-projeto de prática para destravar os níveis do LinkedIn Connected Apps.
 *
 * Aqui há, de propósito:
 *   - um BUG lógico (para você usar o Debugger / nível 4)
 *   - código duplicado e mal nomeado (para Refatorar / nível 3-5)
 *   - TODOs (para navegar com "Go to / Find in Files" / nível 2)
 *
 * Faça as ações na ordem do guia LEVEL_UP.md.
 */
public class OrderProcessor {

    public static void main(String[] args) {
        System.out.println("Hello World");
        List<Order> orders = new ArrayList<>();
        orders.add(new Order("Teclado", 150.0, 2));
        orders.add(new Order("Mouse", 80.0, 3));
        orders.add(new Order("Monitor", 1200.0, 1));

        OrderProcessor p = new OrderProcessor();

        // BREAKPOINT sugerido: coloque um breakpoint na linha abaixo (Ctrl+F8 no keymap VSCode)
        double total = p.calcDiscountedTotal(orders);

        System.out.println("Total com desconto: " + total);
    }

    // TODO[nivel-3]: renomear este método "calcDiscountedTotal" para "calculateDiscountedTotal" (rename: F2)
    // TODO[nivel-3]: extrair o cálculo do desconto para um método próprio (extract method)
    double calcDiscountedTotal(List<Order> orders) {
        double total = 0; // TODO[nivel-3]: renomear "t" -> "total" (rename: F2)
        for (Order o : orders) {
            final double price = o.getPrice();
            double sub = price * o.getQuantity();

            // BUG[nivel-4]: o desconto deveria ser 10% (sub * 0.10), mas está somando em vez de subtrair.
            // Use o debugger para inspecionar "sub" e "discount" e corrigir.
            final double discount = computeDiscount(sub);
            total = total + sub + discount; // <-- deveria ser:  t += sub - discount;
        }
        return total;
    }

    private static double computeDiscount(double sub) {
        double discount = sub * 0.10;
        return discount;
    }
}
