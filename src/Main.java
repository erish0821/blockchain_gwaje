import blockchain.Block;
import blockchain.Transaction;
import java.util.ArrayList;

/**
 * Blockchain Main Program
 * Complete blockchain system with mining and transaction validation
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║     Java Blockchain Implementation Project        ║");
        System.out.println("║     Based on YouTube Lecture Series               ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // Mining difficulty (4 = "0000..." at the start of hash)
        int DIFFICULTY = 4;

        // Blockchain storage
        ArrayList<Block> blockchain = new ArrayList<>();

        System.out.println("\n===== PHASE 1: Create Genesis Block =====");
        // Block 1: Genesis Block (no previous hash, no transactions)
        Block block1 = new Block(1, "");
        block1.mine(DIFFICULTY);
        blockchain.add(block1);
        block1.showInfo();

        System.out.println("\n===== PHASE 2: Create Block 2 =====");
        // Block 2: Contains 2 transactions
        Block block2 = new Block(2, block1.getBlockHash());
        block2.addTransaction(new Transaction("NaDongbin", "ParkHaneul", 1.5));
        block2.addTransaction(new Transaction("LeeTaeil", "ParkHaneul", 0.7));
        block2.mine(DIFFICULTY);
        blockchain.add(block2);
        block2.showInfo();

        System.out.println("\n===== PHASE 3: Create Block 3 =====");
        // Block 3: Contains 2 transactions
        Block block3 = new Block(3, block2.getBlockHash());
        block3.addTransaction(new Transaction("KangJonggu", "LeeSan", 8.2));
        block3.addTransaction(new Transaction("Account", "NaDongbin", 0.4));
        block3.mine(DIFFICULTY);
        blockchain.add(block3);
        block3.showInfo();

        System.out.println("\n===== PHASE 4: Create Block 4 =====");
        // Block 4: Contains 1 transaction
        Block block4 = new Block(4, block3.getBlockHash());
        block4.addTransaction(new Transaction("LeeSangwook", "KangJonggu", 0.1));
        block4.mine(DIFFICULTY);
        blockchain.add(block4);
        block4.showInfo();

        System.out.println("\n\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           BLOCKCHAIN VALIDATION TEST               ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Validate blockchain integrity
        System.out.println("\n[Validating blockchain integrity...]");
        boolean isValid = validateBlockchain(blockchain, DIFFICULTY);
        if (isValid) {
            System.out.println("✓ Blockchain is VALID! All blocks are properly linked.");
        } else {
            System.out.println("✗ Blockchain is INVALID! Tampering detected!");
        }

        System.out.println("\n\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           HACKING SIMULATION TEST                  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        // Simulate hacking: Try to modify transaction in block 3
        System.out.println("\n[HACKER] Attempting to modify Block 3 transaction...");
        System.out.println("[HACKER] Changing NaDongbin's coins from 0.4 to 9.9");

        // Modify transaction
        block3.getTransactionList().get(1).setAmount(9.9);

        System.out.println("\n[Security System] Re-validating blockchain...");
        isValid = validateBlockchain(blockchain, DIFFICULTY);

        if (!isValid) {
            System.out.println("✓ HACK DETECTED! Blockchain validation FAILED!");
            System.out.println("✓ Security system working correctly!");
        }

        // Show tampered block details
        System.out.println("\n[Tampered Block Details]");
        block3.showInfo();

        System.out.println("\n\n╔════════════════════════════════════════════════════╗");
        System.out.println("║              BLOCKCHAIN SUMMARY                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("Total Blocks: " + blockchain.size());
        System.out.println("Mining Difficulty: " + DIFFICULTY + " leading zeros");
        System.out.println("Hash Algorithm: SHA-256");
        System.out.println("\nKey Insights:");
        System.out.println("1. Each block contains its own hash and previous block's hash");
        System.out.println("2. Any data modification breaks the hash chain");
        System.out.println("3. Blockchain provides structural integrity through hashing");
        System.out.println("4. Mining (PoW) makes blockchain modification computationally expensive");
        System.out.println("\n[Program Complete]");
    }

    /**
     * Validate entire blockchain integrity
     */
    private static boolean validateBlockchain(ArrayList<Block> blockchain, int difficulty) {
        for (int i = 0; i < blockchain.size(); i++) {
            Block currentBlock = blockchain.get(i);
            String currentHash = currentBlock.getBlockHash();

            // Check 1: Hash meets difficulty
            if (!util.CryptoUtil.hashMeetsDifficulty(currentHash, difficulty)) {
                System.out.println("✗ Block " + currentBlock.getBlockId() + " hash does NOT meet difficulty!");
                return false;
            }

            // Check 2: Previous hash matches (skip for genesis block)
            if (i > 0) {
                Block previousBlock = blockchain.get(i - 1);
                String expectedPrevHash = previousBlock.getBlockHash();
                String actualPrevHash = currentBlock.getPreviousBlockHash();

                if (!expectedPrevHash.equals(actualPrevHash)) {
                    System.out.println("✗ Block " + currentBlock.getBlockId() + " previous hash MISMATCH!");
                    System.out.println("  Expected: " + expectedPrevHash.substring(0, 10) + "...");
                    System.out.println("  Actual:   " + actualPrevHash.substring(0, 10) + "...");
                    return false;
                }
            }

            System.out.println("✓ Block " + currentBlock.getBlockId() + " validated");
        }

        return true;
    }
}
