package shopping.core;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalTime;

public class Receipt {
    private LocalTime time;
    private double sum;

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public Receipt(LocalTime time, double sum){
        this.time = time;
        this.sum = sum;
    }


}
