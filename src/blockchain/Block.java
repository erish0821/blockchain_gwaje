package blockchain;

import util.CryptoUtil;
import java.util.ArrayList;

/**
 * Block Class
 * 101112 Lecture - Blockchain block implementation
 */
public class Block {
    private int blockId;                              // Block ID
    private int nonce;                                // Nonce (mining answer)
    private String previousBlockHash;                 // Previous block hash
    private ArrayList<Transaction> transactionList;   // Transaction list

    /**
     * Constructor
     */
    public Block(int blockId, String previousBlockHash) {
        this.blockId = blockId;
        this.nonce = 0;
        this.previousBlockHash = previousBlockHash;
        this.transactionList = new ArrayList<>();
    }

    // Getter methods
    public int getBlockId() {
        return blockId;
    }

    public int getNonce() {
        return nonce;
    }

    public String getPreviousBlockHash() {
        return previousBlockHash;
    }

    public ArrayList<Transaction> getTransactionList() {
        return transactionList;
    }

    /**
     * Add transaction to this block
     */
    public void addTransaction(Transaction transaction) {
        this.transactionList.add(transaction);
    }

    /**
     * Calculate block hash
     * Includes: blockId, nonce, previousBlockHash, all transaction data
     */
    public String getBlockHash() {
        // Combine all transaction information
        String transactionData = "";
        for (Transaction tx : transactionList) {
            transactionData += tx.getInformation();
        }

        // Create hash input: blockId + nonce + previousHash + transactions
        String input = blockId + nonce + previousBlockHash + transactionData;
        return CryptoUtil.getHash(input);
    }

    /**
     * Mining: Find nonce that satisfies difficulty
     * difficulty: Number of leading zeros required (e.g., 4 means "0000...")
     */
    public void mine(int difficulty) {
        System.out.println("\n[Mining Block " + blockId + "]");
        System.out.println("Difficulty: " + difficulty + " leading zeros");
        System.out.println("Transactions: " + transactionList.size());

        long startTime = System.currentTimeMillis();

        // Increment nonce until hash meets difficulty
        while (true) {
            String hash = getBlockHash();

            if (CryptoUtil.hashMeetsDifficulty(hash, difficulty)) {
                long endTime = System.currentTimeMillis();
                System.out.println("Mining SUCCESS!");
                System.out.println("Nonce: " + nonce);
                System.out.println("Hash: " + hash);
                System.out.println("Time: " + (endTime - startTime) + "ms");
                break;
            }

            nonce++;

            // Progress indicator every 100,000 attempts
            if (nonce % 100000 == 0) {
                System.out.print(".");
            }
        }
    }

    /**
     * Display block information
     */
    public void showInfo() {
        System.out.println("\n========================================");
        System.out.println("Block ID: " + blockId);
        System.out.println("Nonce: " + nonce);
        System.out.println("Previous Hash: " + (previousBlockHash.equals("") ? "GENESIS" : previousBlockHash.substring(0, 10) + "..."));
        System.out.println("Current Hash: " + getBlockHash().substring(0, 10) + "...");
        System.out.println("Transaction Count: " + transactionList.size());

        if (transactionList.size() > 0) {
            System.out.println("\n[Transactions]");
            for (int i = 0; i < transactionList.size(); i++) {
                System.out.println("  " + (i+1) + ". " + transactionList.get(i).getInformation());
            }
        }
        System.out.println("========================================");
    }
}
