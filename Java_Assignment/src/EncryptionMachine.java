import java.util.Scanner;

public class EncryptionMachine {

    // Class constants
    public static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    public static final int SHIFT = 3;

    /**
     * Encrypts a single letter using Caesar cipher.
     * @param letter The plaintext letter to encrypt.
     * @return The encrypted ciphertext letter.
     */
    public static char encryptLetter(char letter) {
        int index = ALPHABET.indexOf(letter);
        int newIndex = (index + SHIFT) % ALPHABET.length();
        return ALPHABET.charAt(newIndex);
    }

    /**
     * Encrypts an entire word using Caesar cipher.
     * @param word The plaintext word to encrypt.
     * @return The encrypted ciphertext word.
     */
    public static String encryptWord(String word) {
        StringBuilder encrypted = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            encrypted.append(encryptLetter(word.charAt(i)));
        }
        return encrypted.toString();
    }

    /**
     * Prints the introduction message for the program.
     */
    public static void printIntro() {
        System.out.println("Welcome to the CSCI717 Encryption Machine Construction");
        System.out.println("The program lets you encrypt a message");
        System.out.println("with a key for your recipient to decrypt!");
    }

    /**
     * Runs the encryption program by handling user input and output.
     * @param input Scanner object for reading user input.
     */
    public static void runProgram(Scanner input) {
        printIntro();

        // Encrypt key
        System.out.print("Enter key:\n");
        String key = input.next();
        String encryptedKey = encryptWord(key);
        System.out.println("\"" + key + "\" has been encrypted to: " + encryptedKey);
        System.out.println();

        // Encrypt message
        System.out.println("How many words is your message?:");
        int wordCount = input.nextInt();

        for (int i = 0; i < wordCount; i++) {
            System.out.println("Next word: ");
            String word = input.next();
            String encryptedWord = encryptWord(word);
            System.out.println("\"" + word + "\" has been encrypted to: " + encryptedWord);
            System.out.println();
        }

        System.out.println("Message fully encrypted. Happy secret messaging!");
    }

    /**
     * Main method - program entry point.
     * Summarizes the program flow without printing or logic.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        runProgram(input);
        input.close();
    }
}