package shopping.core;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDateTime;

public class Receipt {
    private LocalDateTime time;
    private double sum;

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public Receipt(LocalDateTime time, double sum){
        this.time = time;
        this.sum = sum;
    }


}
