import java.util.ArrayList;
import java.util.List;

public class StockMarket {
    private List<StockObserver> observers = new ArrayList<>();
    private double stockPrice;
    private String stockSymbol;

    public void addObserver(StockObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(StockObserver observer) {
        observers.remove(observer);
    }

    public void setStockPrice(String stockSymbol, double newPrice) {
        this.stockSymbol = stockSymbol;
        this.stockPrice = newPrice;
        notifyObservers();
    }

    private void notifyObservers() {
        for (StockObserver observer : observers) {
            observer.update(stockSymbol, stockPrice);
        }
    }
}

