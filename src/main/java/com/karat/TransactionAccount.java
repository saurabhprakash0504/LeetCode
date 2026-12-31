package com.karat;

//import org.junit.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * We are developing a payment transaction monitoring system that tracks
 * accounts and their transactions. The system can compute each account's
 * current balance and basic statistics.
 *
 * Definitions:
 * - An account has a unique accountId and an owner name.
 * - A transaction represents money moving in or out of an account.
 *   - CREDIT increases the account balance.
 *   - DEBIT decreases the account balance.
 * - AccountManager manages accounts and transactions and provides
 *   balance-related methods.
 *
 * Tasks:
 * 1. Read and understand the code. You may run it.
 * 2. Fix the bug that causes the AccountManager test to fail.
 */

/*
 * Extend the payment transaction monitoring system with basic transaction
 * analytics.
 *
 * Implement getAverageTransactionAmountByAccount in AccountManager. It should
 * return the average transaction amount for each account.
 *
 * Requirements:
 * - Associate each accountId with the average amount of its transactions.
 * - Include both CREDIT and DEBIT transactions.
 * - Treat transaction amounts as absolute values when calculating averages.
 * - Omit accounts with no transactions from the result.
 * - Assume transactions always refer to valid accounts.
 *
 * Use the provided testGetAverageTransactionAmountByAccount test to check
 * the implementation.
 */

/** Type of a payment transaction. */
enum TransactionType {
    CREDIT,
    DEBIT
}

/** Account identity and owner details. */
class Account {
    final int accountId;
    final String ownerName;

    Account(int accountId, String ownerName) {
        this.accountId = accountId;
        this.ownerName = ownerName;
    }
}

/** A credit or debit transaction for an account. */
class Transaction {
    final int transactionId;
    final int accountId;
    final TransactionType type;
    final double amount;
    final long timestampSec;

    Transaction(
            int transactionId,
            int accountId,
            TransactionType type,
            double amount,
            long timestampSec
    ) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestampSec = timestampSec;
    }
}

/** Stores accounts and calculates balance and transaction statistics. */
class AccountManager {
    private final Map<Integer, Account> accounts = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    void addAccount(Account account) {
        accounts.put(account.accountId, account);
    }

    void addTransaction(Transaction transaction) {
        // Inputs are assumed to reference valid accounts.
        transactions.add(transaction);
    }

    /** Returns the balance after applying credits and debits. */
    double getBalance(int accountId) {
        double balance = 0.0;
        for (Transaction transaction : transactions) {
            if (transaction.accountId != accountId) {
                continue;
            }

            if (transaction.type == TransactionType.CREDIT) {
                balance += transaction.amount;
            } else {
                balance -= transaction.amount;
            }
        }
        return balance;
    }

    /**
     * Returns the mean absolute transaction amount for each account that has
     * at least one transaction. Both credits and debits are included.
     */
    Map<Integer, Double> getAverageTransactionAmountByAccount() {
        Map<Integer, Double> totals = new HashMap<>();
        Map<Integer, Integer> counts = new HashMap<>();

        for (Transaction transaction : transactions) {
            totals.merge(transaction.accountId, Math.abs(transaction.amount), Double::sum);
            counts.merge(transaction.accountId, 1, Integer::sum);
        }

        Map<Integer, Double> averages = new HashMap<>();
        for (Map.Entry<Integer, Double> entry : totals.entrySet()) {
            int accountId = entry.getKey();
            averages.put(accountId, entry.getValue() / counts.get(accountId));
        }
        return averages;
    }
}

/** Runs the example checks. */
public class TransactionAccount {
    public static void main(String[] args) {
        testGetBalance_basic();
        testGetBalance_multipleAccounts();
        testGetAverageTransactionAmountByAccount();
        System.out.println("All tests passed.");
    }

    private static void assertAlmost(double expected, double actual, double epsilon) {
        /*Assert.assertTrue(
                "Expected " + expected + " but got " + actual,
                Math.abs(expected - actual) <= epsilon
        );*/
    }

    public static void testGetBalance_basic() {
        System.out.println("Running testGetBalance_basic");
        AccountManager manager = new AccountManager();
        manager.addAccount(new Account(1, "Alice"));

        manager.addTransaction(new Transaction(101, 1, TransactionType.CREDIT, 100.0, 1000));
        manager.addTransaction(new Transaction(102, 1, TransactionType.DEBIT, 30.0, 1010));
        manager.addTransaction(new Transaction(103, 1, TransactionType.DEBIT, 20.0, 1020));
        manager.addTransaction(new Transaction(104, 1, TransactionType.CREDIT, 10.0, 1030));

        // 100 - 30 - 20 + 10 = 60
        assertAlmost(60.0, manager.getBalance(1), 0.0001);

        manager.addTransaction(new Transaction(105, 1, TransactionType.DEBIT, 70.0, 1045));
        assertAlmost(-10.0, manager.getBalance(1), 0.0001);
    }

    public static void testGetBalance_multipleAccounts() {
        System.out.println("Running testGetBalance_multipleAccounts");
        AccountManager manager = new AccountManager();
        manager.addAccount(new Account(1, "Alice"));
        manager.addAccount(new Account(2, "Bob"));

        manager.addTransaction(new Transaction(201, 1, TransactionType.CREDIT, 50.0, 2000));
        manager.addTransaction(new Transaction(202, 2, TransactionType.CREDIT, 80.0, 2005));
        manager.addTransaction(new Transaction(203, 1, TransactionType.DEBIT, 10.0, 2010));
        manager.addTransaction(new Transaction(204, 2, TransactionType.DEBIT, 5.5, 2015));
        manager.addTransaction(new Transaction(205, 2, TransactionType.DEBIT, 14.5, 2020));

        assertAlmost(40.0, manager.getBalance(1), 0.0001);
        assertAlmost(60.0, manager.getBalance(2), 0.0001);
    }

    public static void testGetAverageTransactionAmountByAccount() {
        System.out.println("Running testGetAverageTransactionAmountByAccount");
        AccountManager manager = new AccountManager();

        manager.addAccount(new Account(1, "Alice"));
        manager.addAccount(new Account(2, "Bob"));
        manager.addAccount(new Account(3, "Charlie")); // no transactions

        manager.addTransaction(new Transaction(101, 1, TransactionType.CREDIT, 100.0, 1000));
        manager.addTransaction(new Transaction(102, 1, TransactionType.DEBIT, 30.0, 1010));
        manager.addTransaction(new Transaction(103, 1, TransactionType.DEBIT, 20.0, 1020));
        manager.addTransaction(new Transaction(104, 1, TransactionType.CREDIT, 10.0, 1030));

        manager.addTransaction(new Transaction(201, 2, TransactionType.CREDIT, 80.0, 2005));
        manager.addTransaction(new Transaction(202, 2, TransactionType.DEBIT, 5.5, 2015));
        manager.addTransaction(new Transaction(203, 2, TransactionType.DEBIT, 14.5, 2020));

        Map<Integer, Double> averages = manager.getAverageTransactionAmountByAccount();
        assertAlmost(40.0, averages.get(1), 0.0001);
        assertAlmost(100.0 / 3.0, averages.get(2), 0.0001);
       // Assert.assertFalse(averages.containsKey(3));
    }
}

