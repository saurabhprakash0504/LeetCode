package com.karat;
//import org.junit.Assert;

import java.util.ArrayList;
import java.util.Objects;

/*
We are developing a stock trading data management software that tracks the prices of different stocks over time and provides useful statistics.

The program includes three classes: `Stock`, `PriceRecord`, and `StockCollection`.

Classes:
* The `Stock` class represents data about a specific stock.
* The `PriceRecord` class holds information about a single price record for a stock.
* The `StockCollection` class manages a collection of price records for a particular stock and provides methods to retrieve useful statistics about the stock's prices.
To begin with, we present you with two tasks:
1-1) Read through and understand the code below. Please take as much time as necessary, and feel free to run the code.
1-2) The test for StockCollection is not passing due to a bug in the code. Make the necessary changes to StockCollection to fix the bug.

 */



/**
 * Simple stock price-record example with basic checks.
 *
 * <p>Requires JUnit 4 on the project classpath.</p>
 */
class Stock {
    /** Symbol of the stock. */
    String symbol;

    /** Display name of the stock. */
    String name;

    Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Stock stock = (Stock) other;
        return Objects.equals(symbol, stock.symbol)
                && Objects.equals(name, stock.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol, name);
    }
}

/** A single dated price record for a stock. */
class PriceRecord {
    Stock stock;
    int price;

    /** Date in {@code YYYY-MM-DD} format. */
    String date;

    PriceRecord(Stock stock, int price, String date) {
        this.stock = stock;
        this.price = price;
        this.date = date;
    }
}

/** A collection of price records for one stock. */
class StockCollection {
    ArrayList<PriceRecord> priceRecords = new ArrayList<>();
    Stock stock;

    StockCollection(Stock stock) {
        this.stock = stock;
    }

    /** Adds a record belonging to this collection's stock. */
    void addPriceRecord(PriceRecord priceRecord) {
        if (!priceRecord.stock.equals(this.stock)) {
            throw new IllegalArgumentException(
                    "PriceRecord's Stock is not the same as the StockCollection's"
            );
        }
        priceRecords.add(priceRecord);
    }

    /** Returns the number of records in this collection. */
    int getNumPriceRecords() {
        return priceRecords.size();
    }

    /** Returns the maximum price, or {@code -1} when no records exist. */
    int getMaxPrice() {
        return priceRecords.stream()
                .mapToInt(record -> record.price)
                .max()
                .orElse(-1);
    }

    /** Returns the minimum price, or {@code -1} when no records exist. */
    int getMinPrice() {
        return priceRecords.stream()
                .mapToInt(record -> record.price)
                .min()
                .orElse(-1);
    }

    /** Returns the average price, or {@code -1.0} when no records exist. */
    double getAvgPrice() {
        if (priceRecords.isEmpty()) {
            return -1.0;
        }
        double total = priceRecords.stream()
                .mapToInt(record -> record.price)
                .sum();
        return total / priceRecords.size();
    }

    /**
     * Returns the largest absolute price change between consecutive dates as
     * {@code [change, startDate, endDate]}, or {@code null} with fewer than two
     * records. The change keeps its positive or negative direction.
     */
    Object[] getBiggestChange() {
        if (priceRecords.size() < 2) {
            return null;
        }

        // ISO dates sort chronologically when compared as strings.
        ArrayList<PriceRecord> sorted = new ArrayList<>(priceRecords);
        sorted.sort((first, second) -> first.date.compareTo(second.date));

        int biggestChange = 0;
        String startDate = "";
        String endDate = "";

        for (int i = 0; i < sorted.size() - 1; i++) {
            int change = sorted.get(i + 1).price - sorted.get(i).price;
            if (i == 0 || Math.abs(change) > Math.abs(biggestChange)) {
                biggestChange = change;
                startDate = sorted.get(i).date;
                endDate = sorted.get(i + 1).date;
            }
        }

        return new Object[]{biggestChange, startDate, endDate};
    }
}

/** Entry point and JUnit-based example checks. */
public class Solution2 {
    public static void main(String[] args) {
        testPriceRecord();
        testStockCollection();
        testGetBiggestChange();
    }

    public static void testPriceRecord() {
        System.out.println("Running testPriceRecord");
        Stock testStock = new Stock("AAPL", "Apple Inc.");
        PriceRecord testPriceRecord = new PriceRecord(testStock, 100, "2023-07-01");

       /* Assert.assertEquals(testStock, testPriceRecord.stock);
        Assert.assertEquals(100, testPriceRecord.price);
        Assert.assertEquals("2023-07-01", testPriceRecord.date);*/
    }

    private static StockCollection makeStockCollection(
            Stock stock,
            Object[][] priceData
    ) {
        StockCollection stockCollection = new StockCollection(stock);
        for (Object[] priceRecordData : priceData) {
            PriceRecord priceRecord = new PriceRecord(
                    stock,
                    (int) priceRecordData[0],
                    (String) priceRecordData[1]
            );
            stockCollection.addPriceRecord(priceRecord);
        }
        return stockCollection;
    }

    public static void testStockCollection() {
        System.out.println("Running testStockCollection");
        Stock testStock = new Stock("AAPL", "Apple Inc.");
        StockCollection stockCollection = new StockCollection(testStock);

    /*    Assert.assertEquals(0, stockCollection.getNumPriceRecords());
        Assert.assertEquals(-1, stockCollection.getMaxPrice());
        Assert.assertEquals(-1, stockCollection.getMinPrice());
        Assert.assertEquals(-1.0, stockCollection.getAvgPrice(), 0.001);*/

        Object[][] priceData = {
                {110, "2023-06-29"},
                {112, "2023-07-01"},
                {90, "2023-06-28"},
                {105, "2023-07-06"}
        };
        stockCollection = makeStockCollection(testStock, priceData);

/*        Assert.assertEquals(priceData.length, stockCollection.getNumPriceRecords());
        Assert.assertEquals(112, stockCollection.getMaxPrice());
        Assert.assertEquals(90, stockCollection.getMinPrice());
        Assert.assertEquals(104.25, stockCollection.getAvgPrice(), 0.1);*/
    }

    public static void testGetBiggestChange() {
        System.out.println("Running testGetBiggestChange");
        Stock testStock = new Stock("AAPL", "Apple Inc.");
        StockCollection stockCollection = new StockCollection(testStock);
      //  Assert.assertNull(stockCollection.getBiggestChange());

        Object[][] priceData = {
                {110, "2023-06-29"},
                {112, "2023-07-01"},
                {90, "2023-06-25"},
                {105, "2023-07-06"}
        };
        stockCollection = makeStockCollection(testStock, priceData);
      /*  Assert.assertArrayEquals(
                new Object[]{20, "2023-06-25", "2023-06-29"},
                stockCollection.getBiggestChange()
        );*/

        Object[][] priceData2 = {
                {200, "2000-01-04"},
                {210, "1999-12-30"},
                {190, "2000-01-03"},
                {180, "2000-01-01"}
        };
        stockCollection = makeStockCollection(testStock, priceData2);
 /*       Assert.assertArrayEquals(
                new Object[]{-30, "1999-12-30", "2000-01-01"},
                stockCollection.getBiggestChange()
        );*/
    }
}

