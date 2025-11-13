import java.io.*;
class Transaction {
    private String senderName;
    private String senderCountry;
    private String senderAccNo;
    private String senderIfsc;
    private double senderBalance;
    private double amount;
    private String transType;
    private String receiverName;
    private String receiverCountry;
    private String receiverAccNo;
    private String receiverIfsc;

    public Transaction(String senderName, String senderCountry, String senderAccNo,
                       String senderIfsc, double senderBalance, double amount,
                       String transType, String receiverName, String receiverCountry,
                       String receiverAccNo, String receiverIfsc) {
        this.senderName = senderName;
        this.senderCountry = senderCountry;
        this.senderAccNo = senderAccNo;
        this.senderIfsc = senderIfsc;
        this.senderBalance = senderBalance;
        this.amount = amount;
        this.transType = transType;
        this.receiverName = receiverName;
        this.receiverCountry = receiverCountry;
        this.receiverAccNo = receiverAccNo;
        this.receiverIfsc = receiverIfsc;
    }

    @Override
    public String toString() {
        return senderName + "," + senderCountry + "," + senderAccNo + "," + senderIfsc + "," +
                senderBalance + "," + amount + "," + transType + "," +
                receiverName + "," + receiverCountry + "," + receiverAccNo + "," + receiverIfsc;
    }
}

public class Demo {
    public static void main(String[] args) {
        String fileName = "Untitled 2.txt";

        Transaction t1 = new Transaction(
                "Ajay", "India", "424243443", "HDFC00002131", 
                230000, 200000, "NEFT", "James", "India", "5455535354", "HDFC00002301"
        );
        Transaction t2 = new Transaction(
                "Ajay", "India", "424243443", "HDFC00002131", 
                230000, 200000, "NEFT", "Roy", "India", "54555353556", "HDFC00002302"
        );
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(t1.toString());
            writer.newLine();
            writer.write(t2.toString());
            writer.newLine();
            System.out.println("Data successfully added to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
