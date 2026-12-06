package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "source_currency")
    private Currency sourceCurrency;

    @ManyToOne(optional = false)
    @JoinColumn(name = "target_currency")
    private Currency targetCurrency;

    private double sourceAmount;
    private double targetAmount;

    public Transaction() {
    }

    public Transaction(Currency sourceCurrency,
                       Currency targetCurrency,
                       double sourceAmount,
                       double targetAmount) {

        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
        this.sourceAmount = sourceAmount;
        this.targetAmount = targetAmount;
    }

    public int getId() {
        return id;
    }

    public Currency getSourceCurrency() {
        return sourceCurrency;
    }

    public Currency getTargetCurrency() {
        return targetCurrency;
    }

    public double getSourceAmount() {
        return sourceAmount;
    }

    public double getTargetAmount() {
        return targetAmount;
    }
}