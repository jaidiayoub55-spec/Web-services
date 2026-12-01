package ws;

import java.util.Date;

public class BancAccount {
    private int accountId;
    private double balance;
    private Date CreatedAt;

    public BancAccount() {
    }
    public BancAccount(int accountId, double balance, Date createdAt) {
        this.accountId = accountId;
        this.balance = balance;
        CreatedAt = createdAt;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCreatedAt(Date createdAt) {
        CreatedAt = createdAt;
    }

    public double getBalance() {
        return balance;
    }

    public Date getCreatedAt() {
        return CreatedAt;
    }
}
