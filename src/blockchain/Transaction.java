package blockchain;

/**
 * Transaction Class
 * 13 Lecture - Coin transaction information
 */
public class Transaction {
    private String sender;      // Sender
    private String receiver;    // Receiver
    private double amount;      // Coin amount

    /**
     * Constructor
     */
    public Transaction(String sender, String receiver, double amount) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }

    // Getter methods
    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public double getAmount() {
        return amount;
    }

    // Setter methods
    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    /**
     * Get transaction information as string
     */
    public String getInformation() {
        return sender + " -> " + receiver + ": " + amount + " coins";
    }
}
