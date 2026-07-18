package ru.netology.stats;

public class StatsService {

    public int sumOfSales(int[] sales) {
        int total = 0;
        for (int sale : sales) {
            total += sale;

        }
        return total;
    }

    public double averageMonthlySales(int[] sales) {
        return (double) sumOfSales(sales) / sales.length;

    }

    public int lastMonthWithMaximalSale(int[] sales) {
        int max = sales[0];
        int index = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= max) {
                max = sales[i];
                index = i;
            }
        }
        return index + 1;
    }

    public int lastMonthWithMinimalSale(int[] sales) {
        int min = sales[0];
        int index = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= min) {
                min = sales[i];
                index = i;
            }
        }
        return index + 1;
    }

    public int salesAreBelowAverage(int[] sales) {
        double average = (double) sumOfSales(sales) / sales.length;
        int count = 0;
        for (int sale : sales) {
            if (sale < average) {
                count++;
            }
        }
        return count;
    }

    public int salesAreAboveAverage(int[] sales) {
        double average = (double) sumOfSales(sales) / sales.length;
        int count = 0;
        for (int sale : sales) {
            if (sale > average) {
                count++;
            }
        }
        return count;
    }
}



