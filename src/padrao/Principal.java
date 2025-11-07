package padrao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import padrao.order.Order;
import padrao.strategies.PayByCreditCard;
import padrao.strategies.PayByPayPal;
import padrao.strategies.PayStrategy;


public class Principal {

    private static Map<Integer, Integer> priceOnProducts = new HashMap<>();
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static Order order = new Order();
    private static PayStrategy strategy;

    static {
        priceOnProducts.put(1, 2200);
        priceOnProducts.put(2, 1850);
        priceOnProducts.put(3, 1100);
        priceOnProducts.put(4, 890);
    }
    
    public static void main(String[] args) throws IOException {
       while (!order.isClosed()) {
            int cost;

            String continueChoice;
            do {
                System.out.print("Por favor, selecione um produto:" + "\n" +
                        "1 - Placa-mãe" + "\n" +
                        "2 - CPU" + "\n" +
                        "3 - HDD" + "\n" +
                        "4 - Memória" + "\n");
                int choice = Integer.parseInt(reader.readLine());
                cost = priceOnProducts.get(choice);
                System.out.print("Quantidade: ");
                int count = Integer.parseInt(reader.readLine());
                order.setTotalCost(cost * count);
                System.out.print("Deseja continuar selecionando produtos? Y/N: ");
                continueChoice = reader.readLine();
            } while (continueChoice.equalsIgnoreCase("Y"));

            if (strategy == null) {
                System.out.println("Por favor, selecione um método de pagamento:" + "\n" +
                        "1 - PalPay" + "\n" +
                        "2 - Cartão de Crédito");
                String paymentMethod = reader.readLine();

                // Client creates different strategies based on input from user,
                // application configuration, etc.
                if (paymentMethod.equals("1")) {
                    strategy = new PayByPayPal();
                } else {
                    strategy = (PayStrategy) new PayByCreditCard();
                }
            }

            // Order object delegates gathering payment data to strategy object,
            // since only strategies know what data they need to process a
            // payment.
            order.processOrder(strategy);

            System.out.print("Pagar " + order.getTotalCost() + " unidades ou continuar comprando? P/C: ");
            String proceed = reader.readLine();
            if (proceed.equalsIgnoreCase("P")) {
                // Finally, strategy handles the payment.
                if (strategy.pay(order.getTotalCost())) {
                    System.out.println("Pagamento feito com sucesso!");
                } else {
                    System.out.println("FALHA! Por favor, verifique seus dados.");
                }
                order.setClosed();
            }
        }
    }
}