public class Main {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();

        StockObserver brokerA = new BrokerA("Broker A");
        StockObserver brokerB = new BrokerB("Broker B");

        market.addObserver(brokerA);
        market.addObserver(brokerB);

        market.setStockPrice("AAPL", 175.50);
        market.setStockPrice("GOOGL", 2865.00);

        market.removeObserver(brokerA);

        market.setStockPrice("MSFT", 305.75);
    }
}
