public class BrokerA implements StockObserver {
    private String name;

    public BrokerA(String name) {
        this.name = name;
    }

    @Override
    public void update(String stockSymbol, double newPrice) {
        System.out.println(name + " received update: " + stockSymbol + " is now $" + newPrice);
    }
}

