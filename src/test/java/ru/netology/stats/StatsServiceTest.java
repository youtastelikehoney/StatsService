package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    public int[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldCalculateSumOfSales() {
        StatsService service = new StatsService();
        int expected = 180;
        int actual = service.sumOfSales(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAverageMonthlySales() {
        StatsService service = new StatsService();
        double expected = 15.0;
        double actual = service.averageMonthlySales(sales);
        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void shouldFindLastMonthWithMaximalSale() {
        StatsService service = new StatsService();
        int expected = 8;
        int actual = service.lastMonthWithMaximalSale(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMonthWithMinimalSale() {
        StatsService service = new StatsService();
        int expected = 9;
        int actual = service.lastMonthWithMinimalSale(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindSalesThatBelowAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.salesAreBelowAverage(sales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindSalesThatAboveAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.salesAreAboveAverage(sales);
        Assertions.assertEquals(expected, actual);
    }

}
