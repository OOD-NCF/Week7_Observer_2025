public class BrokerB implements StockObserver {
    private String name;

    public BrokerB(String name) {
        this.name = name;
    }

    @Override
    public void update(String stockSymbol, double newPrice) {
        System.out.println(name + " says: The price of " + stockSymbol + " changed to $" + newPrice);
    }
}
