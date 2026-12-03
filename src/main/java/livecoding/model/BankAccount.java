package livecoding.model;

import java.util.List;
import java.util.Objects;

public class BankAccount {
    private String holder;
    private String currency;
    private List<String> transactions;

    public BankAccount(String holder, String currency, List<String> transactions) {
        this.holder = holder;
        this.currency = currency;
        this.transactions = transactions;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<String> transactions) {
        this.transactions = transactions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(holder, that.holder) && Objects.equals(currency, that.currency) && Objects.equals(transactions, that.transactions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(holder, currency, transactions);
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "holder='" + holder + '\'' +
                ", currency='" + currency + '\'' +
                ", transactions=" + transactions +
                '}';
    }
}